from datetime import datetime, time
from zoneinfo import ZoneInfo

from odoo import api, fields, models
from odoo.exceptions import AccessError, ValidationError


class TolotolopetResumenWizard(models.TransientModel):
    _name = "tolotolopet.resumen.wizard"
    _description = "Asistente de informe resumen de incidencias TolotoloPet"

    fecha_desde = fields.Date(
        string="Desde",
        required=True,
        default=fields.Date.context_today,
    )
    fecha_hasta = fields.Date(
        string="Hasta",
        required=True,
        default=fields.Date.context_today,
    )

    @api.constrains("fecha_desde", "fecha_hasta")
    def _check_fechas(self):
        for rec in self:
            if rec.fecha_desde and rec.fecha_hasta and rec.fecha_hasta < rec.fecha_desde:
                raise ValidationError("La fecha 'Hasta' no puede ser anterior a 'Desde'.")

    def _get_rango_utc(self):
        self.ensure_one()
        tz_name = self.env.user.tz or "UTC"
        tz = ZoneInfo(tz_name)
        dt_desde_local = datetime.combine(self.fecha_desde, time.min, tzinfo=tz)
        dt_hasta_local = datetime.combine(self.fecha_hasta, time.max, tzinfo=tz)
        dt_desde_utc = dt_desde_local.astimezone(ZoneInfo("UTC")).replace(tzinfo=None)
        dt_hasta_utc = dt_hasta_local.astimezone(ZoneInfo("UTC")).replace(tzinfo=None)
        return dt_desde_utc, dt_hasta_utc

    def _get_datos_resumen(self):
        self.ensure_one()
        dt_desde_utc, dt_hasta_utc = self._get_rango_utc()
        incidencias = self.env["tolotolopet.incidencia"].search(
            [
                ("fecha_reporte", ">=", dt_desde_utc),
                ("fecha_reporte", "<=", dt_hasta_utc),
            ],
            order="fecha_reporte asc, id asc",
        )

        estados = {
            "nueva": 0,
            "en_progreso": 0,
            "bloqueada": 0,
            "resuelta": 0,
            "cancelada": 0,
        }
        actuaciones_total = 0
        tiempo_total = 0.0
        tiempos_gestion_cerradas = []

        for inc in incidencias:
            if inc.state in estados:
                estados[inc.state] += 1
            actuaciones_total += len(inc.actuacion_ids)
            tiempo_total += inc.horas_dedicadas
            if inc.fecha_cierre and inc.fecha_reporte and inc.fecha_cierre >= inc.fecha_reporte:
                delta = inc.fecha_cierre - inc.fecha_reporte
                tiempos_gestion_cerradas.append(delta.total_seconds() / 3600.0)

        media_por_actuacion = (
            round(tiempo_total / actuaciones_total, 2) if actuaciones_total else 0.0
        )
        media_apertura_cierre = (
            round(sum(tiempos_gestion_cerradas) / len(tiempos_gestion_cerradas), 2)
            if tiempos_gestion_cerradas
            else 0.0
        )

        return {
            "incidencias": incidencias,
            "total_incidencias": len(incidencias),
            "estados": estados,
            "total_actuaciones": actuaciones_total,
            "tiempo_total": round(tiempo_total, 2),
            "media_por_actuacion": media_por_actuacion,
            "num_cerradas": len(tiempos_gestion_cerradas),
            "media_apertura_cierre": media_apertura_cierre,
        }

    def action_imprimir_resumen(self):
        self.ensure_one()
        if not self.env.user.has_group("base.group_system"):
            raise AccessError("Solo el administrador de Ajustes puede generar este informe.")
        return self.env.ref("tolotolopet.action_report_tolotolopet_resumen").report_action(self)