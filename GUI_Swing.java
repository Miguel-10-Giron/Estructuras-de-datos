import java.awt.*;
import javax.swing.*;

public class GUI_Swing {
    public static void main(String[] args) {
        System.out.println("=== Interfaz Gráfica ===");

        JFrame ventana = new JFrame("Ventana con Botón");
        ventana.setSize(300, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new FlowLayout());

        JButton boton = new JButton("Presionar");
        ventana.add(boton);

        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "¡Botón presionado!");
        });

        ventana.setVisible(true);
    }
}