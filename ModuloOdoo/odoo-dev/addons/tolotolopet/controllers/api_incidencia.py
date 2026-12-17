import json

from odoo import fields, http
from odoo.http import request


class TolotolopetIncidenciaController(http.Controller):

    @http.route(
        "/tolotolopet/api/incidencia",
        type="http",
        auth="none",
        methods=["POST"],
        csrf=False,
    )
    def crear_incidencia_automatica(self, **kwargs):
        try:
            raw_data = request.httprequest.get_data(as_text=True)
            payload = json.loads(raw_data) if raw_data else {}
        except Exception:
            return request.make_json_response(
                {"ok": False, "error": "JSON inválido"},
                status=400,
            )

        # Token sencillo de cabecera para evitar llamadas anónimas sin clave
        api_token = request.httprequest.headers.get("X-TolotoloPet-Token")
        expected_token = (
            request.env["ir.config_parameter"]
            .sudo()
            .get_param("tolotolopet.api_token", default="tolotolo_dev_token")
        )
        if api_token != expected_token:
            return request.make_json_response(
                {"ok": False, "error": "No autorizado"},
                status=401,
            )

        origen = payload.get("origen", "ticket_cliente")  # "fallo_app" | "ticket_cliente"
        titulo = (payload.get("titulo") or "").strip()
        if not titulo:
            titulo = (
                "Fallo automático en aplicación"
                if origen == "fallo_app"
                else "Ticket de soporte desde aplicación"
            )

        tipo = payload.get("tipo")
        if not tipo:
            tipo = "bug" if origen == "fallo_app" else "otro"

        prioridad = str(payload.get("prioridad") or ("2" if origen == "fallo_app" else "1"))
        if prioridad not in ("0", "1", "2", "3"):
            prioridad = "1"

        codigo_app = (payload.get("codigo_app") or "").strip().upper()
        clinica = (payload.get("clinica_nombre") or "").strip()
        mascota = (payload.get("mascota_ref") or "").strip()
        descripcion = (payload.get("descripcion") or "").strip()
        pasos = (payload.get("pasos_reproducir") or "").strip()
        es_critica = bool(payload.get("es_critica", origen == "fallo_app"))

        vals = {
            "name": titulo,
            "codigo_app": codigo_app or False,
            "clinica_nombre": clinica or False,
            "mascota_ref": mascota or False,
            "tipo": tipo,
            "prioridad": prioridad,
            "state": "nueva",
            "es_critica": es_critica,
            "descripcion": descripcion or f"Generada automáticamente ({origen}).",
            "pasos_reproducir": pasos or False,
            "fecha_reporte": fields.Datetime.now(),
        }

        incidencia = request.env["tolotolopet.incidencia"].sudo().create(vals)

        return request.make_json_response(
            {
                "ok": True,
                "id": incidencia.id,
                "codigo_app": incidencia.codigo_app,
                "state": incidencia.state,
            },
            status=201,
        )