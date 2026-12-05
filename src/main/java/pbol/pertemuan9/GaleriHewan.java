package pbol.pertemuan9;

import javax.swing.*;
import java.awt.*;

public class GaleriHewan extends JFrame {
    public GaleriHewan() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Look and Feel sistem gagal dipakai: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> new GaleriHewan().setVisible(true));
    }
}