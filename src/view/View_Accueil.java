package view;

import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.mainMVC;

public class View_Accueil {

    private JFrame frame;

    public View_Accueil() throws SQLException, ClassNotFoundException {
        mainMVC.getM().getall();
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Accueil - Bibliothèque");
        frame.setSize(450, 400);
        frame.setLocationRelativeTo(null); // centre la fenêtre à l’écran
        frame.getContentPane().setLayout(null);

        JLabel lblNewLabel = new JLabel("Nombre de livres :");
        lblNewLabel.setBounds(150, 30, 150, 14);
        frame.getContentPane().add(lblNewLabel);

        JLabel lblNewLabel2 = new JLabel("Nombre d'adherents :");
        lblNewLabel.setBounds(150, 50, 150, 14);
        frame.getContentPane().add(lblNewLabel);


        JLabel lblNewLabel_1 = new JLabel(String.valueOf(mainMVC.getM().getListLivre().size()));
        lblNewLabel_1.setBounds(300, 30, 100, 14);
        frame.getContentPane().add(lblNewLabel_1);

        int centerX = (frame.getWidth() - 120) / 2; // position horizontale centrée

        // --- Bouton Catalogue
        JButton btnCatalogue = new JButton("Catalogue");
        btnCatalogue.setBounds(centerX, 150, 120, 25);
        frame.getContentPane().add(btnCatalogue);
        btnCatalogue.addActionListener(e -> {
            try {
                new View_Catalogue();
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        // --- Bouton Mon Compte
        JButton btnCompte = new JButton("Mon Compte");
        btnCompte.setBounds(centerX, 185, 120, 25);
        frame.getContentPane().add(btnCompte);
        btnCompte.addActionListener(e -> {
            try {
                new View_Compte();
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        // --- Bouton Emprunter
        JButton btnEmprunter = new JButton("Emprunter");
        btnEmprunter.setBounds(centerX, 220, 120, 25);
        frame.getContentPane().add(btnEmprunter);
        btnEmprunter.addActionListener(e -> {
            try {
                new View_Emprunter();
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        // --- Bouton Retourner
        JButton btnRetourner = new JButton("Retourner");
        btnRetourner.setBounds(centerX, 255, 120, 25);
        frame.getContentPane().add(btnRetourner);
        btnRetourner.addActionListener(e -> {
            try {
                new View_Retourner();
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        // --- Bouton inscrire
        JButton btnisncrire = new JButton("Inscription");
        btnisncrire.setBounds(centerX, 280, 120, 25);
        frame.getContentPane().add(btnisncrire);
        btnisncrire.addActionListener(e -> {
            try {
                new View_mdpbiblio();
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        // --- Bouton ajout type
        JButton btnajouttype = new JButton("TYPE");
        btnajouttype.setBounds(centerX, 320, 120, 25);
        frame.getContentPane().add(btnajouttype);
        btnajouttype.addActionListener(e -> {
            try {
                new View_ajouttype();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        });

    }
}
