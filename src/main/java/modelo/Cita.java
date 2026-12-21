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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author eneko
 */
@Entity
@Table(name="cita")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cita")
    private int idCita;
    
    @ManyToOne
    @JoinColumn(name="id_veterinario", nullable = false)
    private Veterinario veterinario;
    
    @ManyToOne
    @JoinColumn(name="id_servicio", nullable = false)
    private Servicio servicio;
    
    @ManyToOne
    @JoinColumn(name="chip", nullable = false)
    private Mascota mascota;
    
    
    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
    private String estado; 
    private String diagnostico;
    private String tratamiento;
    
    @Column(name="num_factura")
    private String num_factura;

    public Cita() {
    }

    public Cita(int idCita, Veterinario veterinario, Servicio servicio, Mascota mascota, LocalDate fecha, LocalTime hora, String motivo, String estado, String diagnostico, String tratamiento, String num_factura) {
        this.idCita = idCita;
        this.veterinario = veterinario;
        this.servicio = servicio;
        this.mascota = mascota;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.num_factura = num_factura;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getNum_factura() {
        return num_factura;
    }

    public void setNum_factura(String num_factura) {
        this.num_factura = num_factura;
    }

    @Override
    public String toString() {
        return "Cita{" + "idCita=" + idCita + ", veterinario=" + veterinario + ", servicio=" + servicio + ", mascota=" + mascota + ", fecha=" + fecha + ", hora=" + hora + ", motivo=" + motivo + ", estado=" + estado + ", diagnostico=" + diagnostico + ", tratamiento=" + tratamiento + ", num_factura=" + num_factura + '}';
    }
    
    
}
