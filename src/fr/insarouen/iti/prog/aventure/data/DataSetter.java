// chemin vers le module JDBC /usr/share/java/postgresql-jdbc4.jar
package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import java.io.IOException;

import java.sql.*;

public class DataSetter {

    private Connection connection;

    public DataSetter() throws SQLException, ClassNotFoundException {
        this.connection =DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt11", "grtt11", "grtt11");
    }

    private void Supprimer() throws IOException,SQLException {
        PreparedStatement pst = this.connection.prepareStatement ("TRUNCATE TABLE Monde,PiedDeBiche CASCADE");
        pst.executeUpdate ();
    }

    public void enregistrer(Monde m) throws IOException {
        try{
        this.connection = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt11", "grtt11", "grtt11");
        Supprimer();
        String nomMonde = m.getNom();
        PreparedStatement pst = this.connection.prepareStatement ("insert into Monde values(?)");
        pst.setString(1 , nomMonde);
        pst.executeUpdate ();
        for (Entite ent : m.getEntites()){

            if (ent instanceof Piece){
                pst = this.connection.prepareStatement ("insert into Piece values(?,?)");
                pst.setString(1 , ((Piece)ent).getNom());
                pst.setString(2 , nomMonde);
                pst.executeUpdate ();
            }

            if (ent instanceof Porte){
                pst = this.connection.prepareStatement ("insert into Porte values(?,?,?)");
                pst.setString(1 , ((Porte)ent).getNom());
                pst.setString(2 , ((Porte)ent).getEtat().toString());
                pst.setString(3 , nomMonde);
                pst.executeUpdate ();
                

            }
            if (ent instanceof PiedDeBiche){
                pst = this.connection.prepareStatement ("insert into PiedDeBiche values(?,?)");
                pst.setString(1 , ((PiedDeBiche)ent).getNom());
                pst.setBoolean(2 , ((PiedDeBiche)ent).estDeplacable());
                pst.executeUpdate ();
            }

        }
        for (Entite ent : m.getEntites()){
            if (ent instanceof Porte){
                pst = this.connection.prepareStatement ("insert into PossedePortePiece values(?,?)");
                pst.setString(1 , ((Porte)ent).getNom());
                pst.setString(2 , ((Porte)ent).getPieceA().getNom());
                pst.executeUpdate ();

                pst = this.connection.prepareStatement ("insert into PossedePortePiece values(?,?)");
                pst.setString(1 , ((Porte)ent).getNom());
                pst.setString(2 , ((Porte)ent).getPieceB().getNom());
                pst.executeUpdate ();

            }
            if (ent instanceof Piece) {
                for(Objet obj : ((Piece)ent).getObjets()){
                    if (obj instanceof PiedDeBiche){
                        pst = this.connection.prepareStatement ("insert into Contient values(?,?)");
                        pst.setString(1 , ((PiedDeBiche)obj).getNom());
                        pst.setString(2 , ((Piece)ent).getNom());
                        pst.executeUpdate ();
                    }
                }
            }
            if (ent instanceof JoueurHumain) {

                pst = this.connection.prepareStatement ("insert into JoueurHumain values(?,?,?,?,?)");
                pst.setString(1 , ((JoueurHumain)ent).getNom());
                pst.setInt(2 , ((JoueurHumain)ent).getPointVie());
                pst.setInt(3 , ((JoueurHumain)ent).getPointForce());
                pst.setString(4 , nomMonde);
                pst.setString(5 , ((JoueurHumain)ent).getPiece().getNom());
                pst.executeUpdate ();

                for(Objet obj : ((JoueurHumain)ent).getObjets()){
                    if (obj instanceof PiedDeBiche){
                    pst = this.connection.prepareStatement ("insert into possedeJoueurHumainPiedDeBiche values(?,?)");
                    pst.setString(1 , ((JoueurHumain)ent).getNom());
                    pst.setString(2 , ((PiedDeBiche)obj).getNom());
                    pst.executeUpdate ();   
                    }
                }

            }


        }

        }

        catch ( SQLException exp){
            exp.printStackTrace();
        }
        finally{
            try {
                this.connection.close();
            }
            catch ( SQLException exp){
                exp.printStackTrace();
            }
        }
    }

}