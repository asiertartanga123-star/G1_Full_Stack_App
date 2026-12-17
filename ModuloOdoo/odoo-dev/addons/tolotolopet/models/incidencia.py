from odoo import api, fields, models


class TolotolopetIncidencia(models.Model):
    _name = "tolotolopet.incidencia"
    _description = "Incidencia de la aplicación TolotoloPet"
    _order = "prioridad desc, id desc"

    name = fields.Char(string="Título de la incidencia", required=True)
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

    horas_dedicadas = fields.Float(
        string="Tiempo dedicado",
        digits=(6, 2),
        default=0.0,
        help="Tiempo total acumulado en esta incidencia (formato horas, ej. 1.5 = 01:30).",
    )
    cronometro_activo = fields.Boolean(string="Cronómetro activo", default=False)
    ultimo_inicio_crono = fields.Datetime(string="Inicio del tramo actual")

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
    asignado_a_id = fields.Many2one("res.users", string="Técnico asignado")

    @api.depends("state", "prioridad")
    def _compute_color(self):
        """Asigna un color de tarjeta Kanban automático según estado y prioridad."""
        for rec in self:
            if rec.state == "resuelta":
                rec.color = 10  # Verde
            elif rec.state == "cancelada":
                rec.color = 0   # Gris/Blanco
            elif rec.state == "bloqueada" or rec.prioridad == "3":
                rec.color = 1   # Rojo
            elif rec.prioridad == "2":
                rec.color = 2   # Naranja
            elif rec.state == "en_progreso":
                rec.color = 4   # Azul claro
            else:
                rec.color = 3   # Amarillo

    @api.depends("fecha_reporte", "fecha_resolucion")
    def _compute_tiempo_resolucion(self):
        for rec in self:
            if rec.fecha_reporte and rec.fecha_resolucion:
                delta = rec.fecha_resolucion - rec.fecha_reporte
                rec.tiempo_resolucion_horas = round(delta.total_seconds() / 3600.0, 2)
            else:
                rec.tiempo_resolucion_horas = 0.0

    def _acumular_tramo_crono(self):
        """Suma al total de horas dedicadas el tiempo transcurrido desde ultimo_inicio_crono."""
        now = fields.Datetime.now()
        for rec in self:
            if rec.cronometro_activo and rec.ultimo_inicio_crono:
                delta = now - rec.ultimo_inicio_crono
                horas = round(delta.total_seconds() / 3600.0, 4)
                if horas > 0:
                    rec.horas_dedicadas = round(rec.horas_dedicadas + horas, 2)
            rec.cronometro_activo = False
            rec.ultimo_inicio_crono = False

    def action_iniciar_crono(self):
        now = fields.Datetime.now()
        for rec in self:
            if not rec.cronometro_activo:
                rec.cronometro_activo = True
                rec.ultimo_inicio_crono = now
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
            record._acumular_tramo_crono()
            record.state = "bloqueada"

    def action_resolver(self):
        now = fields.Datetime.now()
        for record in self:
            record._acumular_tramo_crono()
            record.state = "resuelta"
            if not record.fecha_resolucion:
                record.fecha_resolucion = now

    def action_reabrir(self):
        for record in self:
            record.state = "nueva"
            record.fecha_resolucion = False

    def action_cancelar(self):
        for record in self:
            record._acumular_tramo_crono()
            record.state = "cancelada"