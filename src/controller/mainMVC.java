package controller;

import java.sql.SQLException;

import model.model;
import view.View_Accueil;
import view.View_ajouttype;

public class mainMVC {
    private static model m;

    public static model getM() {
        return m;
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        // TODO Auto-generated method stub
        System.out.println("lancement de mon programme");
        m = new model();
        // Je lance ma view Accueil
        new View_Accueil();
    }

}
