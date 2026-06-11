package com.huellitas.vetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Cita{
    private String idCita;
    private String idMascota;
    private String cedulaCliente;
    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
    private String estado;
    private String veterinario;

    public Cita(){
        this.estado = "PENDIENTE";
    }

    public Cita(String idCita, String idMascota, String cedulaCliente, LocalDate fecha, LocalTime hora, String motivo, String estado, String veterinario){
        this.idCita = idCita;
        this.idMascota = idMascota;
        this.cedulaCliente = cedulaCliente;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        setEstado(estado);
        this.veterinario = veterinario;
    }

    public boolean tieneDatosMinimos(){
        return idCita != null && !idCita.isBlank()
                && idMascota != null && !idMascota.isBlank()
                && cedulaCliente != null && !cedulaCliente.isBlank()
                && fecha != null
                && hora != null
                && motivo != null && !motivo.isBlank();
    }

    public String getIdCita(){
        return idCita;
    }

    public void setIdCita(String idCita){
        this.idCita = idCita;
    }

    public String getIdMascota(){
        return idMascota;
    }

    public void setIdMascota(String idMascota){
        this.idMascota = idMascota;
    }

    public String getCedulaCliente(){
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente){
        this.cedulaCliente = cedulaCliente;
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public LocalTime getHora(){
        return hora;
    }

    public void setHora(LocalTime hora){
        this.hora = hora;
    }

    public String getMotivo(){
        return motivo;
    }

    public void setMotivo(String motivo){
        this.motivo = motivo;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        if (estado == null || estado.isBlank()){
            this.estado = "PENDIENTE";
        } else {
            this.estado = estado.trim().toUpperCase();
        }
    }

    public String getVeterinario(){
        return veterinario;
    }

    public void setVeterinario(String veterinario){
        this.veterinario = veterinario;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (!(obj instanceof Cita other)){
            return false;
        }
        return Objects.equals(idCita, other.idCita);
    }

    @Override
    public int hashCode(){
        return Objects.hash(idCita);
    }

    @Override
    public String toString(){
        return "Cita " + idCita + " - " + fecha + " " + hora;
    }
}
