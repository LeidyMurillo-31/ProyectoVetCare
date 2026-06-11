package com.huellitas.vetcare.controller;

import com.huellitas.vetcare.model.Cita;
import com.huellitas.vetcare.model.Cliente;
import com.huellitas.vetcare.model.HistorialClinico;
import com.huellitas.vetcare.model.Mascota;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class VetCareManager {
    private final ArrayList<Cliente> clientes;
    private final ArrayList<Mascota> mascotas;
    private final ArrayList<Cita> citas;
    private final ArrayList<HistorialClinico> historiales;

    private final HashMap<String, Cliente> clientesPorCedula;
    private final HashMap<String, Mascota> mascotasPorId;

    private final Path carpetaDatos;

    public VetCareManager(){
        this("data");
    }

    public VetCareManager(String rutaCarpetaDatos){
        this.clientes = new ArrayList<>();
        this.mascotas = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.historiales = new ArrayList<>();
        this.clientesPorCedula = new HashMap<>();
        this.mascotasPorId = new HashMap<>();
        this.carpetaDatos = Paths.get(rutaCarpetaDatos);
    }

    public void registrarCliente(Cliente cliente){
        if (cliente == null || !cliente.tieneDatosMinimos()){
            throw new IllegalArgumentException("El cliente no tiene los datos minimos requeridos.");
        }

        String cedula = cliente.getCedula().trim();
        if (clientesPorCedula.containsKey(cedula)){
            throw new IllegalArgumentException("Ya existe un cliente con la cedula " + cedula + ".");
        }

        cliente.setCedula(cedula);
        cliente.setNombreCompleto(cliente.getNombreCompleto().trim());
        cliente.setTelefono(cliente.getTelefono().trim());
        cliente.setCorreo(cliente.getCorreo() == null ? "" : cliente.getCorreo().trim());
        cliente.setDireccion(cliente.getDireccion() == null ? "" : cliente.getDireccion().trim());

        clientes.add(cliente);
        clientesPorCedula.put(cedula, cliente);
    }

    public void registrarMascota(Mascota mascota){
        if (mascota == null || !mascota.tieneDatosMinimos()){
            throw new IllegalArgumentException("Las mascota no tiene los datos minimos requeridos.");
        }

        String idMascota = mascota.getIdMascota().trim();
        String cedulaCliente = mascota.getCedulaCliente().trim();

        if (!clientesPorCedula.containsKey(cedulaCliente)){
            throw new IllegalArgumentException("No existe un cliente registrado con la cedula " + cedulaCliente + ".");
        }

        if (mascotasPorId.containsKey(idMascota)){
            throw new IllegalArgumentException("Ya existe una mascota con el ID " + idMascota + ".");
        }

        mascota.setIdMascota(idMascota);
        mascota.setNombre(mascota.getNombre().trim());
        mascota.setEspecie(mascota.getEspecie().trim());
        mascota.setRaza(mascota.getRaza() == null ? "" : mascota.getRaza().trim());
        mascota.setSexo(mascota.getSexo() == null ? "" : mascota.getSexo().trim());
        mascota.setCedulaCliente(cedulaCliente);

        mascotas.add(mascota);
        mascotasPorId.put(idMascota, mascota);
    }

    public void agendarCita(Cita cita){
        if (cita == null || !cita.tieneDatosMinimos()){
            throw new IllegalArgumentException("La cita no tiene los datos minimos queridos.");
        }
        if (!mascotasPorId.containsKey(cita.getIdMascota().trim())){
            throw new IllegalArgumentException("No existe la mascota indicada para la cita.");
        }
        if (!clientesPorCedula.containsKey(cita.getCedulaCliente().trim())){
            throw new IllegalArgumentException("No existe el cliente indicado para la cita.");
        }

        boolean existeConflicto = citas.stream().anyMatch(c -> c.getIdMascota().equalsIgnoreCase(cita.getIdMascota().trim())
                                                                                    && c.getFecha().equals(cita.getFecha())
                                                                                    && c.getHora().equals(cita.getHora()));

        if (existeConflicto){
            throw new IllegalArgumentException("Ya viste una cita para esa mascota en la misma fecha y hora.");
        }

        cita.setIdCita(cita.getIdCita().trim());
        cita.setIdMascota(cita.getIdMascota().trim());
        cita.setCedulaCliente(cita.getCedulaCliente().trim());
        cita.setMotivo(cita.getMotivo().trim());
        cita.setVeterinario(cita.getVeterinario() == null ? "" : cita.getVeterinario().trim());

        citas.add(cita);
    }

    public void agregarHistorial(HistorialClinico historial){
        if (historial == null || !historial.tieneDatosMinimos()){
            throw new IllegalArgumentException("El historial clinico no tiene los datos minimos requeridos.");
        }
        if (!mascotasPorId.containsKey(historial.getIdMascota().trim())){
            throw new IllegalArgumentException("No existe la mascota indicada para el historial clinico.");
        }

        historial.setIdHistorial(historial.getIdHistorial().trim());
        historial.setIdMascota(historial.getIdMascota().trim());
        historial.setDiagnostico(historial.getDiagnostico().trim());
        historial.setTratamiento(historial.getTratamiento() == null ? "" : historial.getTratamiento().trim());
        historial.setObservaciones(historial.getObservaciones() == null ? "" : historial.getObservaciones().trim());

        historiales.add(historial);
    }

    public Cliente buscarClientePorCedula(String cedula){
        if (cedula == null){
            return null;
        }

        return clientesPorCedula.get(cedula.trim());
    }

    public Mascota buscarMascoraPorId(String idMascota){
        if (idMascota == null){
            return null;
        }
        return mascotasPorId.get(idMascota.trim());
    }

    public ArrayList<Cliente> getClientes(){
        return new ArrayList<>(clientes);
    }

    public ArrayList<Mascota> geMascotas(){
        return new ArrayList<>(mascotas);
    }

    public ArrayList<Cita> geCitas(){
        return new ArrayList<>(citas);
    }

    public ArrayList<HistorialClinico> geHistoriales(){
        return new ArrayList<>(historiales);
    }

    public ArrayList<Mascota> getMascotasDeClientes(String cedulaCliente){
        ArrayList<Mascota> resultado = mascotas.stream().filter(m -> m.getCedulaCliente().equalsIgnoreCase(cedulaCliente)).collect(Collectors.toCollection(ArrayList::new));
        resultado.sort(Comparator.comparing(Mascota::getNombre));
        return resultado;
    }

    public ArrayList<Cita> getCitasPorMascota(String idMascota){
        ArrayList<Cita> resultado = citas.stream().filter(c -> c.getIdMascota().equalsIgnoreCase(idMascota)).collect(Collectors.toCollection(ArrayList::new));
        resultado.sort(Comparator.comparing(Cita::getFecha).thenComparing(Cita::getHora));
        return resultado;
    }

    public ArrayList<HistorialClinico> geHistorialPorMascota(String idMascota){
        ArrayList<HistorialClinico> resultado = historiales.stream().filter(h -> h.getIdMascota().equalsIgnoreCase(idMascota)).collect(Collectors.toCollection(ArrayList::new));

        resultado.sort(Comparator.comparing(HistorialClinico::getFecha));
        return resultado;
    }

    public void guardarTodo() throws IOException{
        Files.createDirectories(carpetaDatos);
        guardarClientes();
        guardarMascotas();
        guardarCitas();
        guardarHistoriales();
    }

    public void cargarTodo() throws IOException{
        Files.createDirectories(carpetaDatos);
        limpiarDatos();
        cargarClientes();
        cargarMascotas();
        cargarCitas();
        cargarHistoriales();
    }

    private void limpiarDatos(){
        clientes.clear();
        mascotas.clear();
        citas.clear();
        historiales.clear();
        clientesPorCedula.clear();
        mascotasPorId.clear();
    }

    private void guardarClientes()throws IOException{
        Path archivo = carpetaDatos.resolve("clientes.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)){
            for (Cliente cliente : clientes){
                writer.write(unirCampos(
                    cliente.getCedula(),
                    cliente.getNombreCompleto(),
                    cliente.getTelefono(),
                    cliente.getCorreo(),
                    cliente.getDireccion()
                ));
                writer.newLine();
            }
        }
    }

    private void guardarMascotas() throws IOException{
        Path archivo = carpetaDatos.resolve("mascotas.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)){
            for (Mascota mascota : mascotas){
                writer.write(unirCampos(
                    mascota.getIdMascota(),
                    mascota.getNombre(),
                    mascota.getEspecie(),
                    mascota.getRaza(),
                    String.valueOf(mascota.getEdad()),
                    String.valueOf(mascota.getPesoKg()),
                    mascota.getSexo(),
                    mascota.getCedulaCliente()
                ));
                writer.newLine();
            }
        }
    }

    private void guardarCitas() throws IOException{
        Path archivo = carpetaDatos.resolve("citas.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)){
            for (Cita cita : citas){
                writer.write(unirCampos(
                    cita.getIdCita(),
                    cita.getIdMascota(),
                    cita.getFecha().toString(),
                    cita.getHora().toString(),
                    cita.getMotivo(),
                    cita.getEstado(),
                    cita.getVeterinario()
                ));
                writer.newLine();
            }
        }
    }

    private void guardarHistoriales() throws IOException{
        Path archivo = carpetaDatos.resolve("historiales.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)){
            for (HistorialClinico historial : historiales){
                writer.write(unirCampos(
                    historial.getIdHistorial(),
                    historial.getIdMascota(),
                    historial.getFecha().toString(),
                    historial.getDiagnostico(),
                    historial.getTratamiento(),
                    historial.getObservaciones(),
                    String.valueOf(historial.getPesoKg())
                 ));
                 writer.newLine();
            }
        }
    }

    private void cargarClientes() throws IOException{
        Path archivo = carpetaDatos.resolve("Clientes.txt");
        if (!Files.exists(archivo)){
            return;
        }

        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)){
            if (linea.isBlank()){
                continue;
            }
            String[] campos = separarCampos(linea, 5);
            Cliente cliente = new Cliente(campos[0], campos[1], campos[2], campos[3], campos[4]);
            registrarCliente(cliente);
        }
    }

    private void cargarMascotas() throws IOException{
        Path archivo = carpetaDatos.resolve("mascotas.txt");
        if (!Files.exists(archivo)){
            return;
        }

        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)){
            if(linea.isBlank()){
                continue;
            }

            String[] campos = separarCampos(linea, 8);
            Mascota mascota = new Mascota(
                campos[0],
                campos[1],
                campos[2],
                campos[3],
                Integer.parseInt(campos[4]),
                Double.parseDouble(campos[5]),
                campos[6],
                campos[7]);
                registrarMascota(mascota);
        }
    }

    private void cargarCitas() throws IOException{
        Path archivo = carpetaDatos.resolve("citas.txt");
        if (!Files.exists(archivo)){
            return;
        }

        for (String  linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)){
            if (linea.isBlank()){
                continue;
            }

            String[] campos = separarCampos(linea, 8);
            Cita cita = new Cita(
                campos[0],
                campos[1],
                campos[2],
                LocalDate.parse(campos[3]),
                LocalTime.parse(campos[4]),
                campos[5],
                campos[6],
                campos[7]);
            agendarCita(cita);
        }
    }

    private void cargarHistoriales() throws IOException{
        Path archivo = carpetaDatos.resolve("historiales.txt");
        if (!Files.exists(archivo)){
            return;
        }

        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)){
            if (linea.isBlank()){
                continue;
            }
            String[] campos = separarCampos(linea, 7);
            HistorialClinico historial = new HistorialClinico(
                campos[0],
                campos[1],
                LocalDate.parse(campos[2]),
                campos[3],
                campos[4],
                campos[5],
                Double.parseDouble(campos[6]));
                agregarHistorial(historial);

        }
    }

    private String unirCampos(String... campos){
        return Arrays.stream(campos).map(this::escapar).collect(Collectors.joining("\t"));
    }

    private String[] separarCampos(String linea, int cantidadEsperada) throws IOException{
        String[] campos = linea.split("\\t", -1);
        if (campos.length != cantidadEsperada){
            throw new IOException("Linea con formato invalido: " + linea);
        }
        String[] resultado = new String[cantidadEsperada];
        for (int i = 0; i < campos.length; i++){
            resultado[i] = desescapar(campos[i]);
        }
        return resultado;
    }

    private String escapar(String valor){
        if (valor ==null){
            return "";
        }

        return valor.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "");
    }

    private String desescapar(String valor){
        StringBuilder resultado = new StringBuilder();
        boolean escapeActivo = false;

        for (int i = 0; i < valor.length(); i++){
            char caracter = valor.charAt(i);
            if (escapeActivo){
                switch (caracter){
                    case 't' -> resultado.append('\t');
                    case 'n' -> resultado.append('\n');
                    case '\\' -> resultado.append('\\');
                    default -> {
                        resultado.append('\\');
                        resultado.append(caracter);
                    }
                }
                escapeActivo = false;
            } else if (caracter == '\\'){
                escapeActivo = true;
            } else {
                resultado.append(caracter);
            }
            
        }

        if (escapeActivo){
            resultado.append('\\');
        }

        return resultado.toString();
    }
}