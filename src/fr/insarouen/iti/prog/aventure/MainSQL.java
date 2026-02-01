package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.LecteurSQL;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;

import java.sql.*;

public class MainSQL {

    private static LecteurSQL lecteurSQL = null;

    public static void main(String[] args) throws SQLException, ClassNotFoundException, NomDEntiteDejaUtiliseDansLeMondeException, MondeException, ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
        Monde data = null;
        try {
            lecteurSQL = new LecteurSQL();
            data = lecteurSQL.lecteurTables();
        } catch (ClassNotFoundException e2) {
            throw new ClassNotFoundException("Erreur ClassNotFoundException", e2);
        }
    }
}