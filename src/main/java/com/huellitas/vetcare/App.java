package com.huellitas.vetcare;

import com.huellitas.vetcare.controller.VetCareManager;
import com.huellitas.vetcare.view.MainFrame;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            VetCareManager gestor = new VetCareManager("data");
            MainFrame vista = new MainFrame(gestor);
            vista.setVisible(true);
        });
    }
}