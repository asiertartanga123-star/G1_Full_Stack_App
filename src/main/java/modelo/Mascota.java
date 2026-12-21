/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author eneko
 */
@Entity
@Table(name="mascota")
public class Mascota {
    @Id
    private String chip;
    private String nombre;
    private String especie;
    private String raza;
    
    @Column(name="fehca_nac")
    private LocalDate fechaNac;
    
    @Column(name="fecha_alta")
    private LocalDate fehca_alta;
    
    private String estado;
    
    @ManyToOne
    @JoinColumn(name="dni", nullable = false)
    private Dueño dueno;
    
    @OneToMany(mappedBy = "mascota")
    private List<Cita> citas;

    public Mascota() {
    }

    public Mascota(String chip, String nombre, String especie, String raza, LocalDate fechaNac, LocalDate fehca_alta, String estado, Dueño dueno, List<Cita> citas) {
        this.chip = chip;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.fechaNac = fechaNac;
        this.fehca_alta = fehca_alta;
        this.estado = estado;
        this.dueno = dueno;
        this.citas = citas;
    }

    public String getChip() {
        return chip;
    }

    public void setChip(String chip) {
        this.chip = chip;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public LocalDate getFehca_alta() {
        return fehca_alta;
    }

    public void setFehca_alta(LocalDate fehca_alta) {
        this.fehca_alta = fehca_alta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Dueño getDueno() {
        return dueno;
    }

    public void setDueno(Dueño dueno) {
        this.dueno = dueno;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    public void setCitas(List<Cita> citas) {
        this.citas = citas;
    }

    @Override
    public String toString() {
        return "Mascota{" + "chip=" + chip + ", nombre=" + nombre + ", especie=" + especie + ", raza=" + raza + ", fechaNac=" + fechaNac + ", fehca_alta=" + fehca_alta + ", estado=" + estado + ", dueno=" + dueno + ", citas=" + citas + '}';
    }
    
    
}
