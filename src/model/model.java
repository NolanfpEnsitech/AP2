package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class model {
    private ArrayList<LIVRE> ListLivre;
    private ArrayList<AUTEUR> ListAuteur;
    private ArrayList<ADHERENT> ListAdherent;
    private String BDD ="ap2";
    private String url="jdbc:mysql://localhost:3306/"+BDD;
    private String user="root";
    private String passwd="";
    private Connection con;

    public ArrayList<LIVRE> getListLivre() {
        return ListLivre;
    }
    public void setListLivre(ArrayList<LIVRE> listLivre) {
        ListLivre = listLivre;
    }
    public ArrayList<AUTEUR> getListAuteur() {
        return ListAuteur;
    }
    public void setListAuteur(ArrayList<AUTEUR> listAuteur) {
        ListAuteur = listAuteur;
    }
    public ArrayList<ADHERENT> getListAdherent() {
        return ListAdherent;
    }
    public void setListAdherent(ArrayList<ADHERENT> listAdherent) {
        ListAdherent = listAdherent;
    }

    public model() throws SQLException, ClassNotFoundException {
        ListLivre = new ArrayList<LIVRE>();
        ListAuteur = new ArrayList<AUTEUR>();
        ListAdherent = new ArrayList<ADHERENT>();
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(url, user, passwd);
        System.out.println("connection OK");
    }

    // le GET ALL charge la BDD dans les 3 listes : livre adhérent auteur
    public void getall() throws SQLException, ClassNotFoundException {

        // CHARGEMENT DE LA BDD DANS MES ARRAYLIST
        ListAdherent.clear();
        ListLivre.clear();
        ListAuteur.clear();

        ResultSet resultat;
        Statement stmt;
        stmt = con.createStatement();

        //*************************************************
        // chargement de la liste des AUTEUR
        //*************************************************
        resultat = stmt.executeQuery("SELECT * from AUTEUR");
        while(resultat.next()) {
            AUTEUR a = new AUTEUR(resultat.getString(1), resultat.getString(2), resultat.getString(3),  resultat.getString(4),  resultat.getString(5));
            ListAuteur.add(a);
        }

        //*************************************************
        // chargement de la liste des ADHERENT
        //*************************************************
        resultat = stmt.executeQuery("SELECT * from ADHERENT");
        while(resultat.next()) {
            ADHERENT ad = new ADHERENT(resultat.getString(1), resultat.getString(2), resultat.getString(3),  resultat.getString(4),  new ArrayList<LIVRE>());
            ListAdherent.add(ad);
        }

        //*************************************************
        // chargement de la liste de LIVRE
        //*************************************************
        resultat = stmt.executeQuery("SELECT * from LIVRE");
        while (resultat.next()) {
            LIVRE l = new LIVRE(resultat.getString(1), resultat.getString(2), resultat.getFloat(3), null, null);

            // Auteur = colonne 4
            if (resultat.getString(4) != null) {
                AUTEUR a = findauteur(resultat.getString(4));
                l.setAuteur(a);
            }

            // Emprunteur = colonne 5
            if (resultat.getString(5) != null) {
                ADHERENT ad = findadherent(resultat.getString(5));
                l.setEmprunteur(ad);

                if (ad != null) {
                    ad.getListLivre().add(l);
                }
            }

            ListLivre.add(l);
        }


    }

    // méthode qui retourne un AUTEUR en fonction de son numéro
    public AUTEUR findauteur(String num) {
        for (AUTEUR a : ListAuteur) {
            if(a.getNum().equals(num)) {
                return a;
            }
        }
        return null;
    }

    // méthode qui retourne un ADHERENT en fonction de son numéro
    public ADHERENT findadherent(String num) {
        for (ADHERENT ad : ListAdherent) {
            if(ad.getNum().equals(num)) {
                return ad;
            }
        }
        return null;
    }

    public void ajouterLivre(String ISBN, String titre, float prix, String auteurNum, String emprunteurNum) throws SQLException {
        Statement stmt = con.createStatement();

        String sql;

        // Si aucun emprunteur (livre dispo)
        if (emprunteurNum == null || emprunteurNum.isEmpty()) {
            sql = "INSERT INTO LIVRE VALUES ('" + ISBN + "', '" + titre + "', " + prix + ", '" + auteurNum + "', NULL)";
        } else {
            // Livre déjà emprunté par un adhérent
            sql = "INSERT INTO LIVRE VALUES ('" + ISBN + "', '" + titre + "', " + prix + ", '" + auteurNum + "', '" + emprunteurNum + "')";
        }

        stmt.executeUpdate(sql);
        System.out.println("✅ Livre ajouté dans la BDD : " + titre);
    }



    public Connection getCon() {
        return con;
    }
}
