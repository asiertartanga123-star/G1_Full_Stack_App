/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author eneko
 */
@Entity
@Table(name="producto")       
public class Producto {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id_producto")
    private int idProducto;
    
    private String nombre;
    private int stock;
    private double precio;
    
    @Column(name="fecha_caducidad")
    private LocalDate fechaCaducidad;
    
    @ManyToMany(mappedBy="productos")
    private List<Dueño> duenos;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, int stock, double precio, LocalDate fechaCaducidad, List<Dueño> duenos) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
        this.fechaCaducidad = fechaCaducidad;
        this.duenos = duenos;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public List<Dueño> getDuenos() {
        return duenos;
    }

    public void setDuenos(List<Dueño> duenos) {
        this.duenos = duenos;
    }

    @Override
    public String toString() {
        return "Producto{" + "idProducto=" + idProducto + ", nombre=" + nombre + ", stock=" + stock + ", precio=" + precio + ", fechaCaducidad=" + fechaCaducidad + ", duenos=" + duenos + '}';
    }
    
    
}
