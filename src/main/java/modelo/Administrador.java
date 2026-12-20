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
@Table(name="administrador")
public class Administrador extends Empleado{
    
    private String af2;
    
    public Administrador(int id, String nombre, String apellidos, String correo, String usuario, String contrasena, String telefono, String direccion, String fecha_nac, String af2) {
        super(id, nombre, apellidos, correo, usuario, contrasena, telefono, direccion, fecha_nac);
        this.af2 = af2;
    }

    public Administrador() {
    }
    
    


    public String getAf2() {
        return af2;
    }

    public void setAf2(String af2) {
        this.af2 = af2;
    }

    @Override
    public String toString() {
        return "Administrador{" + "af2=" + af2 + '}';
    }
    
    
}
