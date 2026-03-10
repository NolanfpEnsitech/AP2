package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import controller.mainMVC;
import model.LIVRE;

public class View_mdpbiblio {

    private JFrame frame;
    private JTextField txtISBN;

    public View_mdpbiblio() throws SQLException, ClassNotFoundException {
        mainMVC.getM().getall();
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Retourner un livre");
        frame.setBounds(100, 100, 400, 200);
        frame.getContentPane().setLayout(null);

        JLabel lblTitre = new JLabel("Entrer Mot de passe : ");
        lblTitre.setBounds(30, 30, 300, 20);
        frame.getContentPane().add(lblTitre);

        txtISBN = new JTextField();
        txtISBN.setBounds(30, 60, 200, 25);
        frame.getContentPane().add(txtISBN);

        JButton btninscrire = new JButton("inscrire");
        btninscrire.setBounds(250, 60, 100, 25);
        frame.getContentPane().add(btninscrire);

        JLabel lblResult = new JLabel("");
        lblResult.setBounds(30, 100, 350, 25);
        frame.getContentPane().add(lblResult);

        btninscrire.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String mdp = txtISBN.getText().trim();

                String sql = "SELECT 1 FROM adherent WHERE mdpbiblio = ?"; //

                try {
                    Connection conn = mainMVC.getM().getCon();
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, mdp);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "Mot de passe correct !");
                        new View_insciread();
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(
                                null,
                                "Mot de passe incorrect !",
                                "Erreur",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }

                    rs.close();
                    ps.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
                }
            }
        });

    }
}
