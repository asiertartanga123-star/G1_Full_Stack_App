from odoo import api, fields, models
from odoo.exceptions import ValidationError


class TolotolopetIncidencia(models.Model):
    _name = "tolotolopet.incidencia"
    _inherit = ["mail.thread", "mail.activity.mixin"]
    _description = "Incidencia de la aplicación TolotoloPet"
    _order = "prioridad desc, id desc"

    name = fields.Char(string="Título de la incidencia", required=True, tracking=True)
    codigo_app = fields.Char(
        string="Código / Pantalla App",
        help="Ej: ERR-404, Pantalla Citas, Login...",
    )
    clinica_nombre = fields.Char(string="Clínica / Usuario afectado")
    mascota_ref = fields.Char(string="Ref. Paciente / Mascota")

    tipo = fields.Selection(
        [
            ("bug", "🐞 Error de código / Crash"),
            ("citas", "📅 Fallo en Citas / Agenda"),
            ("historial", "🩺 Historial Clínico / Datos"),
            ("ui", "🎨 Diseño / Usabilidad"),
            ("otro", "📌 Otro"),
        ],
        string="Categoría",
        default="bug",
        required=True,
    )

    prioridad = fields.Selection(
        [
            ("0", "Baja"),
            ("1", "Normal"),
            ("2", "Alta"),
            ("3", "Urgente / Crítica"),
        ],
        string="Prioridad",
        default="1",
        required=True,
        tracking=True,
    )

    state = fields.Selection(
        [
            ("nueva", "Nueva"),
            ("en_progreso", "En progreso"),
            ("bloqueada", "Bloqueada / Espera"),
            ("resuelta", "Resuelta"),
            ("cancelada", "Cancelada"),
        ],
        string="Estado",
        default="nueva",
        required=True,
        tracking=True,
    )

    color = fields.Integer(string="Color Kanban", compute="_compute_color", store=True)
    es_critica = fields.Boolean(string="¿Bloquea la clínica?", default=False)

    descripcion = fields.Text(string="Descripción detallada")
    pasos_reproducir = fields.Text(string="Pasos para reproducir el error")
    notas_resolucion = fields.Text(string="Solución aplicada")

    fecha_reporte = fields.Datetime(
        string="Fecha de reporte",
        default=fields.Datetime.now,
        readonly=True,
    )
    fecha_resolucion = fields.Datetime(string="Fecha de resolución", readonly=True)
    fecha_cierre = fields.Datetime(string="Fecha de cierre", readonly=True)

    horas_dedicadas = fields.Float(
        string="Tiempo dedicado",
        digits=(6, 2),
        compute="_compute_horas_dedicadas",
        store=True,
        help="Tiempo total calculado a partir de las actuaciones registradas.",
    )
    cronometro_activo = fields.Boolean(string="Cronómetro activo", default=False)
    ultimo_inicio_crono = fields.Datetime(string="Inicio del tramo actual")
    inicio_crono_uid = fields.Many2one("res.users", string="Iniciado por", readonly=True)

    tiempo_resolucion_horas = fields.Float(
        string="Horas hasta resolver",
        compute="_compute_tiempo_resolucion",
        store=True,
    )

    reportado_por_id = fields.Many2one(
        "res.users",
        string="Reportado por",
        default=lambda self: self.env.user,
    )
    asignado_a_id = fields.Many2one("res.users", string="Técnico asignado", tracking=True)

    etiqueta_ids = fields.Many2many(
        comodel_name="tolotolopet.etiqueta",
        relation="tolotolopet_incidencia_etiqueta_rel",
        column1="incidencia_id",
        column2="etiqueta_id",
        string="Etiquetas",
    )
    actuacion_ids = fields.One2many(
        comodel_name="tolotolopet.actuacion",
        inverse_name="incidencia_id",
        string="Actuaciones",
    )

    @api.depends("actuacion_ids.duracion_horas")
    def _compute_horas_dedicadas(self):
        for rec in self:
            rec.horas_dedicadas = round(sum(rec.actuacion_ids.mapped("duracion_horas")), 2)

    @api.constrains("fecha_reporte", "fecha_resolucion", "fecha_cierre")
    def _check_valores_incidencia(self):
        for rec in self:
            if rec.fecha_reporte and rec.fecha_resolucion and rec.fecha_resolucion < rec.fecha_reporte:
                raise ValidationError(
                    "La fecha de resolución no puede ser anterior a la fecha de reporte."
                )
            if rec.fecha_reporte and rec.fecha_cierre and rec.fecha_cierre < rec.fecha_reporte:
                raise ValidationError(
                    "La fecha de cierre no puede ser anterior a la fecha de reporte."
                )

    @api.model_create_multi
    def create(self, vals_list):
        now = fields.Datetime.now()
        prepared_vals_list = []
        for vals in vals_list:
            item = dict(vals)
            if item.get("codigo_app"):
                item["codigo_app"] = item["codigo_app"].strip().upper()
            if item.get("state") == "resuelta" and not item.get("fecha_resolucion"):
                item["fecha_resolucion"] = now
            if item.get("state") in ("resuelta", "cancelada") and not item.get("fecha_cierre"):
                item["fecha_cierre"] = now
            prepared_vals_list.append(item)
        return super().create(prepared_vals_list)

    def write(self, vals):
        vals = dict(vals)
        now = fields.Datetime.now()
        if vals.get("codigo_app"):
            vals["codigo_app"] = vals["codigo_app"].strip().upper()

        if vals.get("state") in ("bloqueada", "resuelta", "cancelada") and not self.env.context.get(
            "saltar_cierre_crono"
        ):
            self._acumular_tramo_crono()

        if vals.get("state") == "resuelta":
            if not vals.get("fecha_resolucion"):
                vals["fecha_resolucion"] = now
            if not vals.get("fecha_cierre"):
                vals["fecha_cierre"] = now
        elif vals.get("state") == "cancelada":
            if not vals.get("fecha_cierre"):
                vals["fecha_cierre"] = now
        elif vals.get("state") in ("nueva", "en_progreso", "bloqueada"):
            if "fecha_resolucion" not in vals:
                vals["fecha_resolucion"] = False
            if "fecha_cierre" not in vals:
                vals["fecha_cierre"] = False

        return super().write(vals)

    @api.depends("state", "prioridad")
    def _compute_color(self):
        for rec in self:
            if rec.state == "resuelta":
                rec.color = 10
            elif rec.state == "cancelada":
                rec.color = 0
            elif rec.state == "bloqueada" or rec.prioridad == "3":
                rec.color = 1
            elif rec.prioridad == "2":
                rec.color = 2
            elif rec.state == "en_progreso":
                rec.color = 4
            else:
                rec.color = 3

    @api.depends("fecha_reporte", "fecha_resolucion")
    def _compute_tiempo_resolucion(self):
        for rec in self:
            if rec.fecha_reporte and rec.fecha_resolucion and rec.fecha_resolucion >= rec.fecha_reporte:
                delta = rec.fecha_resolucion - rec.fecha_reporte
                rec.tiempo_resolucion_horas = round(delta.total_seconds() / 3600.0, 2)
            else:
                rec.tiempo_resolucion_horas = 0.0

    def _acumular_tramo_crono(self):
        now = fields.Datetime.now()
        actuacion_model = self.env["tolotolopet.actuacion"]
        for rec in self:
            if rec.cronometro_activo and rec.ultimo_inicio_crono:
                delta = now - rec.ultimo_inicio_crono
                horas = round(delta.total_seconds() / 3600.0, 2)
                if horas > 0:
                    actuacion_model.create(
                        {
                            "incidencia_id": rec.id,
                            "name": "Tramo de cronómetro",
                            "fecha": now,
                            "duracion_horas": horas,
                            "tecnico_id": rec.inicio_crono_uid.id or self.env.user.id,
                        }
                    )
            rec.cronometro_activo = False
            rec.ultimo_inicio_crono = False
            rec.inicio_crono_uid = False

    def action_iniciar_crono(self):
        now = fields.Datetime.now()
        for rec in self:
            if not rec.cronometro_activo:
                rec.cronometro_activo = True
                rec.ultimo_inicio_crono = now
                rec.inicio_crono_uid = self.env.user.id
            if rec.state in ("nueva", "bloqueada"):
                rec.state = "en_progreso"

    def action_pausar_crono(self):
        for rec in self:
            rec._acumular_tramo_crono()

    def action_iniciar(self):
        for record in self:
            record.state = "en_progreso"

    def action_bloquear(self):
        for record in self:
            record.with_context(saltar_cierre_crono=True)._acumular_tramo_crono()
            record.state = "bloqueada"

    def action_resolver(self):
        now = fields.Datetime.now()
        for record in self:
            record.with_context(saltar_cierre_crono=True)._acumular_tramo_crono()
            record.write(
                {
                    "state": "resuelta",
                    "fecha_resolucion": record.fecha_resolucion or now,
                    "fecha_cierre": record.fecha_cierre or now,
                }
            )

    def action_reabrir(self):
        for record in self:
            record.write(
                {
                    "state": "nueva",
                    "fecha_resolucion": False,
                    "fecha_cierre": False,
                }
            )

    def action_cancelar(self):
        now = fields.Datetime.now()
        for record in self:
            record.with_context(saltar_cierre_crono=True)._acumular_tramo_crono()
            record.write(
                {
                    "state": "cancelada",
                    "fecha_cierre": record.fecha_cierre or now,
                }
            )