package com.huellitas.vetcare.model;

import java.time.LocalDate;
import java.util.Objects;

public class HistorialClinico{
    private String idHistorial;
    private String idMascota;
    private LocalDate fecha;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private double pesoKg;

    public HistorialClinico(){
    }

    public HistorialClinico(String idHistorial, String idMascota, LocalDate fecha, String diagnostico, String tratamiento, String observaciones, double pesoKg){
        this.idHistorial = idHistorial;
        this.idMascota = idMascota;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.observaciones = observaciones;
        this.pesoKg = pesoKg;
    }

    public boolean tieneDatosMinimos(){
        return idHistorial != null && !idHistorial.isBlank()
                && idMascota != null && !idMascota.isBlank()
                && fecha != null
                && diagnostico != null && !diagnostico.isBlank();
    }

    public String getIdHistorial(){
        return idHistorial;
    }

    public void setIdHistorial(String idHistorial){
        this.idHistorial = idHistorial;
    }

    public String getIdMascota(){
        return idMascota;
    }

    public void setIdMascota(String idMascota){
        this.idMascota = idMascota;
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public String getDiagnostico(){
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico){
        this.diagnostico = diagnostico;
    }

    public String getTratamiento(){
        return tratamiento;
    }

    public void setTratamiento(String tratamiento){
        this.tratamiento = tratamiento;
    }

    public String getObservaciones(){
        return observaciones;
    }

    public void setObservaciones(String observaciones){
        this.observaciones = observaciones;
    }

    public double getPesoKg(){
        return pesoKg;
    }

    public void setPesoKg(double pesoKg){
        this.pesoKg = pesoKg;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (!(obj instanceof HistorialClinico other)){
            return false;
        }

        return Objects.equals(idHistorial, other.idHistorial);
    }

    @Override
    public int hashCode(){
        return Objects.hash(idHistorial);
    }

    @Override
    public String toString(){
        return "Historia " + idHistorial + " - " + fecha;
    }

}