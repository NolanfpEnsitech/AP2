package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import controller.mainMVC;
import model.LIVRE;

public class View_Retourner {

    private JFrame frame;
    private JTextField txtISBN;

    public View_Retourner() throws SQLException, ClassNotFoundException {
        mainMVC.getM().getall();
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Retourner un livre");
        frame.setBounds(100, 100, 400, 200);
        frame.getContentPane().setLayout(null);

        JLabel lblTitre = new JLabel("Entrer l'ISBN du livre à retourner :");
        lblTitre.setBounds(30, 30, 300, 20);
        frame.getContentPane().add(lblTitre);

        txtISBN = new JTextField();
        txtISBN.setBounds(30, 60, 200, 25);
        frame.getContentPane().add(txtISBN);

        JButton btnRetourner = new JButton("Retourner");
        btnRetourner.setBounds(250, 60, 100, 25);
        frame.getContentPane().add(btnRetourner);

        JLabel lblResult = new JLabel("");
        lblResult.setBounds(30, 100, 350, 25);
        frame.getContentPane().add(lblResult);

        btnRetourner.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String isbn = txtISBN.getText().trim();
                boolean trouve = false;

                try {
                    for (LIVRE l : mainMVC.getM().getListLivre()) {
                        if (l.getISBN().equalsIgnoreCase(isbn)) {
                            trouve = true;
                            if (l.getEmprunteur() != null) {
                                String sql = "UPDATE LIVRE SET emprunteur_num = NULL WHERE ISBN = '" + isbn + "'";
                                mainMVC.getM().getCon().createStatement().executeUpdate(sql);

                                l.setEmprunteur(null);
                                lblResult.setText("Livre retourné avec succès.");
                            } else {
                                lblResult.setText("Ce livre n'était pas emprunté.");
                            }
                            break;
                        }
                    }

                    if (!trouve) {
                        lblResult.setText("ISBN introuvable.");
                    }

                } catch (Exception ex) {
                    lblResult.setText("Erreur lors du retour.");
                    ex.printStackTrace();
                }
            }
        });
    }
}
