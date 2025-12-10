package main;

import main.java.deybi.payco.controller.ComputadoraController;
import main.java.deybi.payco.view.MainView;

public class ProjectApplication {
    public static void main(String[] args) {
        ComputadoraController controller = new ComputadoraController();
        java.awt.EventQueue.invokeLater(() -> {
            new MainView(controller).setVisible(true);
        });
    }
}
