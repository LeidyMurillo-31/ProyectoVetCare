package com.huellitas.vetcare.view;

import com.huellitas.vetcare.controller.VetCareManager;
import com.huellitas.vetcare.model.Cita;
import com.huellitas.vetcare.model.Cliente;
import com.huellitas.vetcare.model.Mascota;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public class MainFrame extends JFrame{
    private final VetCareManager gestor;

    private final JTextField txtCedulaCliente;
    private final JTextField txtNombreCliente;
    private final JTextField txtIdCita;
    private final JTextField txtIdMascotaCita;
    private final JTextField txtCedulaClienteCita;
    private final JTextField txtFechaCita;
    private final JTextField txtHoraCita;
    private final JTextField txtMotivoCita;
    private final JTextField txtVeterinario;
    private final JTextField txtTelefonoCliente;
    private final JTextField txtCorreoCliente;
    private final JTextField txtDireccionCliente;

    private final JTextField txtIdMascota;
    private final JTextField txtNombreMascota;
    private final JTextField txtEspecieMascota;
    private final JTextField txtRazaMascota;
    private final JTextField txtEdadMascota;
    private final JTextField txtPesoMascota;
    private final JTextField txtSexoMascota;
    private final JTextField txtCedulaDuenioMascota;

    private final JTextField txtIdHistorial;
    private final JTextField txtIdMascotaHistorial;
    private final JTextField txtDiagnosticoHistorial;
    private final JTextField txtTratamientoHistorial;
    private final JTextField txtObservacionesHistorial;
    private final JTextField txtPesoHistorial;

    private final DefaultTableModel modeloTablaMascotas;
    private final JTable tablaMascotas;
    private final DefaultTableModel modeloTablaCitas;
    private final JTable tablaCitas;

    public MainFrame(VetCareManager gestor){
        this.gestor = gestor;

        this.txtCedulaCliente = new JTextField();
        this.txtNombreCliente = new JTextField();
        this.txtIdCita = new JTextField();
        this.txtIdMascotaCita = new JTextField();
        this.txtCedulaClienteCita = new JTextField();
        this.txtFechaCita = new JTextField();
        this.txtHoraCita = new JTextField();
        this.txtMotivoCita = new JTextField();
        this.txtVeterinario = new JTextField();
        this.txtTelefonoCliente = new JTextField();
        this.txtCorreoCliente = new JTextField();
        this.txtDireccionCliente = new JTextField();

        this.txtIdMascota = new JTextField();
        this.txtNombreMascota = new JTextField();
        this.txtEspecieMascota = new JTextField();
        this.txtRazaMascota = new JTextField();
        this.txtEdadMascota = new JTextField();
        this.txtPesoMascota = new JTextField();
        this.txtSexoMascota = new JTextField();
        this.txtCedulaDuenioMascota = new JTextField();

        this.txtIdHistorial = new JTextField();
        this.txtIdMascotaHistorial = new JTextField();
        this.txtDiagnosticoHistorial = new JTextField();
        this.txtTratamientoHistorial = new JTextField();
        this.txtObservacionesHistorial = new JTextField();
        this.txtPesoHistorial = new JTextField();

         this.modeloTablaMascotas = new DefaultTableModel(
             new Object[]{"ID", "Nombre", "Especie", "Raza", "Edad", "Peso", "Dueño"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }};
        this.tablaMascotas = new JTable(modeloTablaMascotas);
        this.modeloTablaCitas = new DefaultTableModel(new Object[]{
        "ID",
        "Mascota",
        "Cliente",
        "Fecha",
        "Hora",
        "Motivo",
        "Veterinario",
        "Estado"}, 0
        ){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
        }
        };

        this.tablaCitas = new JTable(modeloTablaCitas);
        configurarVentana();
        construirLayout();
        cargarDatosIniciales();
        
    }

    private void configurarVentana(){
        setTitle("VetCare - Clinica Veterinaria Huellitas");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

    }

    private void construirLayout() {
        JPanel panelFormularios = new JPanel(new GridLayout(2, 2, 12, 12));
        panelFormularios.add(crearPanelCliente());
        panelFormularios.add(crearPanelMascota());
        panelFormularios.add(crearPanelCita());
        panelFormularios.add(crearPanelHistorial());

        JPanel panelTablasCentro = new JPanel(new GridLayout(2, 1, 10, 10));

        JPanel panelMascotas = new JPanel(new BorderLayout());
         panelMascotas.setBorder(BorderFactory.createTitledBorder("Mascotas registradas"));
        panelMascotas.add(new JScrollPane(tablaMascotas), BorderLayout.CENTER);
    
        JButton btnVerHistorial = new JButton("Ver Historial Clínico de la mascota seleccionada");
        btnVerHistorial.addActionListener(e -> mostrarHistorialMascotaSeleccionada());
        panelMascotas.add(btnVerHistorial, BorderLayout.SOUTH);

        JPanel panelCitas = new JPanel(new BorderLayout());
        panelCitas.setBorder(BorderFactory.createTitledBorder("Citas agendadas"));
        panelCitas.add(new JScrollPane(tablaCitas), BorderLayout.CENTER);

        panelTablasCentro.add(panelMascotas);
        panelTablasCentro.add(panelCitas);

        JPanel contenedorPrincipal = new JPanel(new BorderLayout(12, 12));
        contenedorPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contenedorPrincipal.add(panelFormularios, BorderLayout.NORTH);
        contenedorPrincipal.add(panelTablasCentro, BorderLayout.CENTER);

        JScrollPane scrollVentanaPrincipal = new JScrollPane(contenedorPrincipal);
        scrollVentanaPrincipal.getVerticalScrollBar().setUnitIncrement(16);

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar archivos");
        JButton btnRecargar = new JButton("Recargar archivos");

        btnGuardar.addActionListener(e -> guardarDatos());
        btnRecargar.addActionListener(e -> cargarDatosIniciales());

        panelAcciones.add(btnRecargar);
        panelAcciones.add(btnGuardar);

        add(scrollVentanaPrincipal, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH); 
    }

    private JPanel crearPanelCliente(){
        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Registro de cliente"));

        agregarCampo(panel, "Cedula:", txtCedulaCliente);
        agregarCampo(panel, "Nombre completo:", txtNombreCliente);
        agregarCampo(panel, "Telefono:", txtTelefonoCliente);
        agregarCampo(panel, "Correo:", txtCorreoCliente);
        agregarCampo(panel, "Direccion:", txtDireccionCliente);

        JButton btnRegistrarCliente = new JButton("Registrar cliente");
        btnRegistrarCliente.addActionListener(e -> registrarCliente());

        panel.add(new JLabel(""));
        panel.add(btnRegistrarCliente);

        return panel;
    }

    private JPanel crearPanelMascota(){
        JPanel panel = new JPanel(new GridLayout(9, 2, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Registro de mascota"));

        agregarCampo(panel, "ID mascota:", txtIdMascota);
        agregarCampo(panel, "Nombre:", txtNombreMascota);
        agregarCampo(panel, "Especie:", txtEspecieMascota);
        agregarCampo(panel, "Raza:", txtRazaMascota);
        agregarCampo(panel, "Edad:", txtEdadMascota);
        agregarCampo(panel, "Peso kg:", txtPesoMascota);
        agregarCampo(panel, "Sexo:", txtSexoMascota);
        agregarCampo(panel, "Cedula del duenio:", txtCedulaDuenioMascota);

        JButton btnRegistrarMascota = new JButton("Registrar mascota");
        btnRegistrarMascota.addActionListener(e -> registrarMascota());

        panel.add(new JLabel(""));
        panel.add(btnRegistrarMascota);

        return panel;
    }

    private JPanel crearPanelCita() {

    JPanel panel = new JPanel(new GridLayout(8, 2, 8, 8));

    panel.setBorder(
        BorderFactory.createTitledBorder("Agendar cita")
    );

    agregarCampo(panel, "ID cita:", txtIdCita);
    agregarCampo(panel, "ID mascota:", txtIdMascotaCita);
    agregarCampo(panel, "Cedula cliente:", txtCedulaClienteCita);
    agregarCampo(panel, "Fecha:", txtFechaCita);
    agregarCampo(panel, "Hora:", txtHoraCita);
    agregarCampo(panel, "Motivo:", txtMotivoCita);
    agregarCampo(panel, "Veterinario:", txtVeterinario);

    JButton btnAgendar =
            new JButton("Agendar cita");

    btnAgendar.addActionListener(
            e -> agendarCita()
    );

    panel.add(new JLabel(""));
    panel.add(btnAgendar);

    return panel;
    }

    private JPanel crearPanelHistorial() {
    JPanel panel = new JPanel(new GridLayout(7, 2, 8, 8));
    panel.setBorder(BorderFactory.createTitledBorder("Agregar entrada médica (Historial)"));

    agregarCampo(panel, "ID Historial (opcional):", txtIdHistorial);
    agregarCampo(panel, "ID Mascota:", txtIdMascotaHistorial);
    agregarCampo(panel, "Diagnostico:", txtDiagnosticoHistorial);
    agregarCampo(panel, "Tratamiento:", txtTratamientoHistorial);
    agregarCampo(panel, "Observaciones:", txtObservacionesHistorial);
    agregarCampo(panel, "Peso actual (Kg):", txtPesoHistorial);

    JButton btnAgregarHistorial = new JButton("Agregar al Historial");
    btnAgregarHistorial.addActionListener(e -> registrarHistorialClinico());

    panel.add(new JLabel(""));
    panel.add(btnAgregarHistorial);

    return panel;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo){
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    private void registrarCliente(){
        try {
            String cedula = texto(txtCedulaCliente);
            String nombre = texto(txtNombreCliente);
            String telefono = texto(txtTelefonoCliente);
            String correo = texto(txtCorreoCliente);
            String direccion = texto(txtDireccionCliente);

            if (cedula.isBlank() || nombre.isBlank() || telefono.isBlank()){
                throw new IllegalArgumentException("Cedula, nombre y telefono son obligatorios.");
            }

            Cliente cliente = new Cliente(cedula, nombre, telefono, correo, direccion);
            gestor.registrarCliente(cliente);

            JOptionPane.showMessageDialog(this, "Cliente registrado correctametne.");
            limpiarCamposCliente();
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validaciones", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void registrarMascota(){
        try {
            String idMascota = texto(txtIdMascota);
            if (idMascota.isBlank()){
                idMascota = "M-" + System.currentTimeMillis();
            }
            
            String nombre = texto(txtNombreMascota);
            String especie = texto(txtEspecieMascota);
            String raza = texto(txtRazaMascota);
            int edad = Integer.parseInt(texto(txtEdadMascota));
            double peso = Double.parseDouble(texto(txtPesoMascota).replace(",", "."));
            String sexo = texto(txtSexoMascota);
            String cedulaDuenio = texto(txtCedulaDuenioMascota);

            if (nombre.isBlank() || especie.isBlank() || cedulaDuenio.isBlank()){
                throw new IllegalArgumentException("Nombre, especie y cedula del duenio son obligatorios.");
            }

            if (edad < 0) {
                throw new IllegalArgumentException("La edad no puede ser negativa.");
            }

            if (peso <= 0) {
                throw new IllegalArgumentException("El peso debe ser mayor a cero.");
            }

            Mascota mascota = new Mascota(idMascota, nombre, especie, raza, edad, peso, sexo, cedulaDuenio);
            gestor.registrarMascota(mascota);

            refrescarTablaMascotas();
            JOptionPane.showMessageDialog(this, "Mascota registrada correctamente.");
            limpiarCamposMascota();
        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Edad y peso deben ser valores numericos validos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validaciones", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void agendarCita() {
        try {
        String idCita = texto(txtIdCita);
            if(idCita.isBlank()){
            idCita = "C-" + System.currentTimeMillis();}
        Cita cita = new Cita(
                idCita,
                texto(txtIdMascotaCita),
                texto(txtCedulaClienteCita),
                LocalDate.parse(texto(txtFechaCita)),
                LocalTime.parse(texto(txtHoraCita)),
                texto(txtMotivoCita),
                "PENDIENTE",
                texto(txtVeterinario));
        gestor.agendarCita(cita);
        refrescarTablaCitas();
        JOptionPane.showMessageDialog(
                this,
                "Cita registrada correctamente.");
        limpiarCamposCita();
        } catch (Exception ex){
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);}
    }

    private void guardarDatos(){
        try {
            gestor.guardarTodo();
            JOptionPane.showMessageDialog(this, "Datos guardados corractemente en archivos .txt.");
        } catch (IOException ex){
            JOptionPane.showMessageDialog(this, "No fue posible guardar los archivos: " + ex.getMessage(), "Error de guardado", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatosIniciales(){
        try {
            gestor.cargarTodo();
            refrescarTablaMascotas();
            refrescarTablaCitas();
        } catch (IOException ex){
            JOptionPane.showMessageDialog(this, "No fue posible cargar los archivos: " + ex.getMessage(), "Error de lectura", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refrescarTablaMascotas(){
        modeloTablaMascotas.setRowCount(0);
        for (Mascota mascota : gestor.geMascotas()){
            modeloTablaMascotas.addRow(new Object[]{
                mascota.getIdMascota(),
                mascota.getNombre(),
                mascota.getEspecie(),
                mascota.getRaza(),
                mascota.getEdad(),
                mascota.getPesoKg(),
                mascota.getCedulaCliente(),
            });
        }
    }

    private void refrescarTablaCitas(){
    modeloTablaCitas.setRowCount(0);
    for(Cita cita : gestor.geCitas()){
        modeloTablaCitas.addRow(
            new Object[]{
                cita.getIdCita(),
                cita.getIdMascota(),
                cita.getCedulaCliente(),
                cita.getFecha(),
                cita.getHora(),
                cita.getMotivo(),
                cita.getVeterinario(),
                cita.getEstado()
            });}
    }

    private String texto(JTextField campo){
        return campo.getText().trim();
    }

    private void limpiarCamposCliente(){
        txtCedulaCliente.setText("");
        txtNombreCliente.setText("");
        txtTelefonoCliente.setText("");
        txtCorreoCliente.setText("");
        txtDireccionCliente.setText("");
    }

    private void limpiarCamposMascota(){
        txtIdMascota.setText("");
        txtNombreMascota.setText("");
        txtEspecieMascota.setText("");
        txtRazaMascota.setText("");
        txtEdadMascota.setText("");
        txtPesoMascota.setText("");
        txtSexoMascota.setText("");
        txtCedulaDuenioMascota.setText("");
    }

    private void limpiarCamposCita(){

    txtIdCita.setText("");
    txtIdMascotaCita.setText("");
    txtCedulaClienteCita.setText("");
    txtFechaCita.setText("");
    txtHoraCita.setText("");
    txtMotivoCita.setText("");
    txtVeterinario.setText("");
    }

    private void mostrarHistorialMascotaSeleccionada(){
        int filaSeleccionada = tablaMascotas.getSelectedRow();
        if (filaSeleccionada == -1){
            JOptionPane.showMessageDialog(this, "Por favor selecciona uan mascota de la tabla para su historial.",
            "Mascota no seleccionada",
            JOptionPane.WARNING_MESSAGE);
        return;
        }
        String idMascota = tablaMascotas.getValueAt(filaSeleccionada, 0).toString();
        String nombreMascota = tablaMascotas.getValueAt(filaSeleccionada, 1).toString();

        java.util.ArrayList<com.huellitas.vetcare.model.HistorialClinico> listaHistorial = gestor.geHistorialPorMascota(idMascota);

        if(listaHistorial.isEmpty()){
            JOptionPane.showMessageDialog(this, "La mascota " + nombreMascota + "(ID: " + idMascota + ") no registra historiales clinicos aun.",
            "Historial vacio",
            JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("=== HISTORIAL CLINICO DE: ").append(nombreMascota.toUpperCase()).append("==\n\n");

        for (com.huellitas.vetcare.model.HistorialClinico h : listaHistorial){
            reporte.append("Fecha: ").append(h.getFecha()).append("\n");
            reporte.append("ID Historial: ").append(h.getIdHistorial()).append("\n");
            reporte.append("Peso: ").append(h.getPesoKg()).append("\n");
            reporte.append("Diagnostico: ").append(h.getDiagnostico()).append("\n");
            reporte.append("Tratamiento: ").append(h.getTratamiento()).append("\n");
            reporte.append("Observaciones: ").append(h.getObservaciones()).append("\n");
            reporte.append("----------------------------------------------------------------------------------------\n");
        }

        javax.swing.JTextArea areaTexto = new javax.swing.JTextArea(20, 50);
        areaTexto.setText(reporte.toString());
        areaTexto.setEditable(false);

        JOptionPane.showMessageDialog(this,
            new JScrollPane(areaTexto),
            "Histocial clinico - " + nombreMascota,
            JOptionPane.PLAIN_MESSAGE);
    }

    private void registrarHistorialClinico() {
    try {
        String idHistorial = texto(txtIdHistorial);
        if (idHistorial.isBlank()) {
            idHistorial = "H-" + System.currentTimeMillis();}

        String idMascota = texto(txtIdMascotaHistorial);
        String diagnostico = texto(txtDiagnosticoHistorial);
        String tratamiento = texto(txtTratamientoHistorial);
        String observaciones = texto(txtObservacionesHistorial);
        
        if (idMascota.isBlank() || diagnostico.isBlank()) {
            throw new IllegalArgumentException("El ID de la mascota y el Diagnóstico son obligatorios.");}

        double peso = Double.parseDouble(texto(txtPesoHistorial).replace(",", "."));
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser un valor mayor a cero.");}

        com.huellitas.vetcare.model.HistorialClinico historial = new com.huellitas.vetcare.model.HistorialClinico(
            idHistorial,
            idMascota,
            LocalDate.now(),
            diagnostico,
            tratamiento,
            observaciones,
            peso);

        gestor.agregarHistorial(historial);

        JOptionPane.showMessageDialog(this, "Entrada clínica agregada con éxito al historial.");
        limpiarCamposHistorial();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El peso debe ser un valor numérico válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validaciones", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarCamposHistorial() {
        txtIdHistorial.setText("");
        txtIdMascotaHistorial.setText("");
        txtDiagnosticoHistorial.setText("");
        txtTratamientoHistorial.setText("");
        txtObservacionesHistorial.setText("");
        txtPesoHistorial.setText("");
    }

}