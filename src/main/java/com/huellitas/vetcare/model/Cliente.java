package com.huellitas.vetcare.model;

import java.util.Objects;

public class Cliente {
    private String cedula;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private String direccion;

    public Cliente(){
    }

    public Cliente(String cedula, String nombreCompleto, String telefono, String correo, String direccion){
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public boolean tieneDatosMinimos(){
        return cedula != null && !cedula.isBlank()
                && nombreCompleto !=null && !nombreCompleto.isBlank()
                && telefono !=null && !telefono.isBlank();
    }

    public String getCedula(){
        return cedula;
    }

    public void setCedula(String cedula){
        this.cedula = cedula;
    }

    public String getNombreCompleto(){
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto){
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono(){
        return telefono;
    }

    public void setTelefono(String telefono){
        this.telefono = telefono;
    }

    public String getCorreo(){
        return correo;
    }

    public void setCorreo(String correo){
        this.correo = correo;
    }

    public String getDireccion(){
        return direccion;
    }

    public void setDireccion(String direccion){
        this.direccion = direccion;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (!(obj instanceof Cliente other)){
            return false;
        }

        return Objects.equals(cedula, other.cedula);
    }

    @Override
    public int hashCode(){
        return Objects.hash(cedula);
    }

    @Override
    public String toString(){
        return nombreCompleto + " (" + cedula + ")";
    }
}
