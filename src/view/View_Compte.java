package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.List;
import java.sql.SQLException;

import controller.mainMVC;
import model.ADHERENT;
import model.LIVRE;

public class View_Compte {

    private JFrame frame;

    public View_Compte() throws SQLException, ClassNotFoundException {
        mainMVC.getM().getall(); // recharge la base à jour
        initialize();
        frame.setVisible(true);
    }


    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Mon Compte - Adhérent");
        frame.setBounds(100, 100, 500, 350);
        frame.getContentPane().setLayout(null);

        JLabel lblTitre = new JLabel("Informations de l'adhérent :");
        lblTitre.setBounds(30, 20, 300, 20);
        frame.getContentPane().add(lblTitre);

        JLabel lblNom = new JLabel("Nom : ");
        lblNom.setBounds(30, 60, 300, 20);
        frame.getContentPane().add(lblNom);

        JLabel lblPrenom = new JLabel("Prénom : ");
        lblPrenom.setBounds(30, 80, 300, 20);
        frame.getContentPane().add(lblPrenom);

        JLabel lblEmail = new JLabel("Email : ");
        lblEmail.setBounds(30, 100, 300, 20);
        frame.getContentPane().add(lblEmail);

        JLabel lblLivres = new JLabel("Livres empruntés :");
        lblLivres.setBounds(30, 130, 300, 20);
        frame.getContentPane().add(lblLivres);

        List listLivres = new List();
        listLivres.setBounds(30, 160, 420, 120);
        frame.getContentPane().add(listLivres);

        // --- Exemple : on prend le premier adhérent (à remplacer plus tard par l'utilisateur connecté)
        if (!mainMVC.getM().getListAdherent().isEmpty()) {
            ADHERENT ad = mainMVC.getM().getListAdherent().get(0);

            lblNom.setText("Nom : " + ad.getNom());
            lblPrenom.setText("Prénom : " + ad.getPrenom());
            lblEmail.setText("Email : " + ad.getEmail());

            // Liste des livres empruntés
            if (ad.getListLivre() != null && !ad.getListLivre().isEmpty()) {
                for (LIVRE l : ad.getListLivre()) {
                    listLivres.add(l.getISBN() + " - " + l.getTitre());
                }
            } else {
                listLivres.add("Aucun livre emprunté");
            }
        } else {
            lblNom.setText("Aucun adhérent trouvé dans la base");
        }
    }
}
