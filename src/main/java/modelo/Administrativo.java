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
@Table(name="recepcionista")
public class Administrativo extends Empleado {
    
    
    private String permisosFactura;
    
    public Administrativo(int id, String nombre, String apellido, String correo, String usuario, String contrasena, String telefono, String direccion, String fecha_nac, String permisosFactura) {
        super(id, nombre, apellido, correo, usuario, contrasena, telefono, direccion, fecha_nac);
        
        this.permisosFactura = permisosFactura;
    }

    public Administrativo() {
    }

    

    public String getPermisosFactura() {
        return permisosFactura;
    }

    public void setPermisosFactura(String permisosFactura) {
        this.permisosFactura = permisosFactura;
    }

    @Override
    public String toString() {
        return "Administrativo{" + "permisosFactura=" + permisosFactura + '}';
    }
    
    
}
