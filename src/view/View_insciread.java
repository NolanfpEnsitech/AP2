package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

import controller.mainMVC;

public class View_insciread {

    private JFrame frame;
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtEmail;
    private JTextField txtNumCarte;
    private JTextField txtNum;

    public View_insciread() {
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Inscription adhérent");
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblNom = new JLabel("Nom :");
        lblNom.setBounds(30, 30, 100, 20);
        frame.getContentPane().add(lblNom);

        txtNom = new JTextField();
        txtNom.setBounds(150, 30, 200, 25);
        frame.getContentPane().add(txtNom);

        JLabel lblPrenom = new JLabel("Prénom :");
        lblPrenom.setBounds(30, 70, 100, 20);
        frame.getContentPane().add(lblPrenom);

        txtPrenom = new JTextField();
        txtPrenom.setBounds(150, 70, 200, 25);
        frame.getContentPane().add(txtPrenom);

        JLabel lblEmail = new JLabel("Email :");
        lblEmail.setBounds(30, 110, 100, 20);
        frame.getContentPane().add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150, 110, 200, 25);
        frame.getContentPane().add(txtEmail);

        JLabel lblNumCarte = new JLabel("Numéro de carte :");
        lblNumCarte.setBounds(30, 150, 120, 20);
        frame.getContentPane().add(lblNumCarte);

        txtNumCarte = new JTextField();
        txtNumCarte.setBounds(150, 150, 200, 25);
        frame.getContentPane().add(txtNumCarte);

        JButton btnValider = new JButton("Valider");
        btnValider.setBounds(150, 230, 100, 30);
        frame.getContentPane().add(btnValider);


        JLabel lblnum = new JLabel("num :");
        lblnum.setBounds(30, 190, 100, 20);
        frame.getContentPane().add(lblnum);

        txtNum = new JTextField();
        txtNum.setBounds(150, 190, 200, 25);
        frame.getContentPane().add(txtNum);


        // Action du bouton "Valider"
        btnValider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nom = txtNom.getText().trim();
                String prenom = txtPrenom.getText().trim();
                String email = txtEmail.getText().trim();
                String numCarte = txtNumCarte.getText().trim();
                String num = txtNum.getText().trim();

                try {
                    Connection conn = mainMVC.getM().getCon();

                    String sql = "INSERT INTO adherent (num, nom, prenom, email, numcarte) VALUES (?,?, ?, ?, ?)";


                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, nom);
                    ps.setString(2, prenom);
                    ps.setString(3, email);
                    ps.setString(4, numCarte);
                    ps.setString(5, nom);

                    int lignes = ps.executeUpdate();

                    if (lignes > 0) {
                        JOptionPane.showMessageDialog(frame, "Adhérent enregistré !");
                        frame.dispose(); // ferme la fenêtre après succès si tu veux
                    } else {
                        JOptionPane.showMessageDialog(frame, "Aucun enregistrement ajouté.");
                    }

                    ps.close();
                    // conn.close(); // à commenter si la connexion est gérée ailleurs

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Erreur : " + ex.getMessage());
                }
            }
        });
    }
}
