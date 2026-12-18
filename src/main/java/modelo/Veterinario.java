/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 *
 * @author Eneko.Plaza
 */
@Entity
@Table(name="veterinario")
public class Veterinario extends Empleado {

    String especialidad;
    
    public Veterinario(int id, String nombre, String apellido, String correo, String usuario, String contrasena, String telefono, String direccion, String fecha_nac, String especialidad) {
        super(id, nombre, apellido, correo, usuario, contrasena, telefono, direccion, fecha_nac);
        
        this.especialidad = especialidad;
    }

    public Veterinario() {
    }
    

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Veterinario{" + "especialidad=" + especialidad + '}';
    }
    
    
    
}
