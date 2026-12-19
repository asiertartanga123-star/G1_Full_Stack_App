/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

/**
 *
 * @author Eneko.Plaza
 */
@Entity
@Table(name="veterinario")
public class Veterinario extends Empleado {

    private String especialidad;

    @OneToMany(mappedBy = "veterinario")
    private List<Cita> citas;

    public Veterinario(String especialidad, int id, String nombre, String apellido, String correo, String usuario, String contrasena, String telefono, String direccion, String fecha_nac) {
        super(id, nombre, apellido, correo, usuario, contrasena, telefono, direccion, fecha_nac);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    public void setCitas(List<Cita> citas) {
        this.citas = citas;
    }

    @Override
    public String toString() {
        return "Veterinario{" + "especialidad=" + especialidad + '}';
    }
    
    
    
    
    
}
