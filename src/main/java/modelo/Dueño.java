/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author eneko
 */
@Entity
@Table(name="dueno")
public class Dueño {
    
    @Id
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String usuario;
    private String contrasena;
    private String correo;
    
    @Column(name="fecha_alta")
    private LocalDate fehcaAlta;
    
    @Column(name="fecha_Baja")
    private LocalDate fechaBaja; 
    
    @OneToMany(mappedBy="dueno", cascade= CascadeType.ALL)
    private List<Mascota> mascotas;
    
    @ManyToMany
    @JoinTable(
            name = "compra",
            joinColumns = @JoinColumn(name="dni"),
            inverseJoinColumns = @JoinColumn(name="id_producto")
    )
    private List<Producto> productos;

    public Dueño() {
    }

    public Dueño(String dni, String nombre, String apellidos, String telefono, String usuario, String contrasena, String correo, LocalDate fehcaAlta, LocalDate fechaBaja, List<Mascota> mascotas, List<Producto> productos) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.correo = correo;
        this.fehcaAlta = fehcaAlta;
        this.fechaBaja = fechaBaja;
        this.mascotas = mascotas;
        this.productos = productos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFehcaAlta() {
        return fehcaAlta;
    }

    public void setFehcaAlta(LocalDate fehcaAlta) {
        this.fehcaAlta = fehcaAlta;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }

    public void setMascotas(List<Mascota> mascotas) {
        this.mascotas = mascotas;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    @Override
    public String toString() {
        return "Due\u00f1o{" + "dni=" + dni + ", nombre=" + nombre + ", apellidos=" + apellidos + ", telefono=" + telefono + ", usuario=" + usuario + ", contrasena=" + contrasena + ", correo=" + correo + ", fehcaAlta=" + fehcaAlta + ", fechaBaja=" + fechaBaja + ", mascotas=" + mascotas + ", productos=" + productos + '}';
    }
    
    
    
       
}
