package com.huellitas.vetcare.model;
import java.util.Objects;

public class Mascota {
    private String idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private double pesoKg;
    private String sexo;
    private String cedulaCliente;

    public Mascota(){

    }

    public Mascota(String idMascota, String nombre, String especie, String raza, int edad, double pesoKg, String sexo, String cedulaCliente){
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.pesoKg = pesoKg;
        this.sexo = sexo;
        this.cedulaCliente = cedulaCliente;
    }

    public boolean tieneDatosMinimos(){
        return idMascota != null && !idMascota.isBlank()
                && nombre != null && !nombre.isBlank()
                && especie != null && !especie.isBlank()
                && cedulaCliente != null && !cedulaCliente.isBlank()
                && edad >= 0
                && pesoKg > 0;
    }

    public String getIdMascota(){
        return idMascota;
    }

    public void setIdMascota(String idMascota){
        this.idMascota = idMascota;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getEspecie(){
        return especie;
    }
    
    public void setEspecie(String especie){
        this.especie = especie;
    }

    public String getRaza(){
        return raza;
    }

    public void setRaza(String raza){
        this.raza = raza;
    }

    public int getEdad(){
        return edad;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public double getPesoKg(){
        return pesoKg;
    }

    public void setPesoKg(double pesoKg){
        this.pesoKg = pesoKg;
    }

    public String getSexo(){
        return sexo;
    }

    public void setSexo(String sexo){
        this.sexo = sexo;
    }

    public String getCedulaCliente(){
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente){
        this.cedulaCliente = cedulaCliente;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (!(obj instanceof Mascota other)){
            return false;
        }
        return Objects.equals(idMascota, other.idMascota);
    }

    @Override
    public int hashCode(){
        return Objects.hash(idMascota);
    }

    @Override
    public String toString(){
        return nombre + " - " + especie + " (" + idMascota + ")";
    }

}
