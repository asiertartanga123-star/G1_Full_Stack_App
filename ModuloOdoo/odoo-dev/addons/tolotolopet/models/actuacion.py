from odoo import api, fields, models
from odoo.exceptions import ValidationError


class TolotolovetEtiqueta(models.Model):
    _name = "tolotolovet.etiqueta"
    _description = "Etiqueta de Incidencia TolotoloPet"
    _order = "name"

    name = fields.Char(string="Etiqueta", required=True)
    color = fields.Integer(string="Color", default=0)

    _name_uniq = models.Constraint(
        "UNIQUE(name)",
        "Ya existe una etiqueta con ese nombre.",
    )


class TolotolovetActuacion(models.Model):
    _name = "tolotolovet.actuacion"
    _description = "Actuación de Incidencia TolotoloPet"
    _order = "fecha desc, id desc"

    incidencia_id = fields.Many2one(
        comodel_name="tolotolovet.incidencia",
        string="Incidencia",
        required=True,
        ondelete="cascade",
    )
    name = fields.Char(string="Actuación", required=True)
    descripcion = fields.Text(string="Detalle")
    fecha = fields.Datetime(
        string="Fecha",
        required=True,
        default=fields.Datetime.now,
    )
    duracion_horas = fields.Float(
        string="Duración (horas)",
        required=True,
        default=0.5,
    )
    tecnico_id = fields.Many2one(
        comodel_name="res.users",
        string="Técnico",
        default=lambda self: self.env.user,
    )

    @api.constrains("duracion_horas")
    def _check_duracion_positiva(self):
        for record in self:
            if record.duracion_horas <= 0:
                raise ValidationError("La duración de la actuación debe ser mayor que 0 horas.")