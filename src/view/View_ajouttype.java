package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.List;
import java.sql.SQLException;

import controller.mainMVC;
import model.LIVRE;

public class View_ajouttype {

    private JFrame frame;

    public View_ajouttype() throws SQLException, ClassNotFoundException {
        // On recharge les données si besoin
        mainMVC.getM().getall();
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Catalogue des livres");
        frame.setBounds(100, 100, 500, 350);

        frame.getContentPane().setLayout(null);

        JLabel lblTitre = new JLabel("Catalogue des livres :");
        lblTitre.setBounds(30, 20, 200, 20);
        frame.getContentPane().add(lblTitre);
        List listLivres = new List();
        listLivres.setBounds(30, 60, 420, 220);
        frame.getContentPane().add(listLivres);

        // On ajoute les livres de la base dans la liste
        for (LIVRE l : mainMVC.getM().getListLivre()) {
            String auteurNom = (l.getAuteur() != null)?l.getAuteur().getNom() + " " + l.getAuteur().getPrenom(): "Auteur inconnu";
            listLivres.add(l.getISBN() + " | " + l.getTitre() + " | " + auteurNom + " | " + l.getPrix() + "€");
        }
    }
}
