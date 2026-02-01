package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;

import java.sql.*;
import java.util.HashMap;

/**
 * La classe <code>LecteurSQL</code> presente un lecteur capable de lire une base de donneés
 * et d'en charger les donnees dans le monde.
 */
public class LecteurSQL {

    /**
     * La connexion entre le monde et la base SQL.
     */
    private Connection connection;

    /**
     * Construit le lecteur en l'initialisant.
     * 
     * @throws SQLException
     * @throws ClassNotFoundException
     */
    public LecteurSQL() throws SQLException, ClassNotFoundException {
        this.connection = null;
    }

    /**
     * Lis le monde de la base SQL et l'instancie.
     * 
     * @return Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws MondeException Si il y a une erreur lie a la creation du monde.
     */
    public Monde lecteurMonde() throws SQLException, MondeException {
        
        PreparedStatement pst = connection.prepareStatement("SELECT * FROM Monde");
        ResultSet laTable = pst.executeQuery();
        Monde monde = null;

        if (laTable.next()) {
            monde = new Monde(laTable.getString("nom"));
        } if (laTable.next()) {
            throw new MondeException("Il ne peut y avoir qu'un seul monde dans les donnees");
        }

        pst.close();

        return monde;
    }

    /**
     * Lis les pieds de biche à partir de la base SQL et les ajoute au monde.
     * 
     * @param monde Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws EntiteDejaDansUnAutreMondeException Si le pied de biche existe deja dans un autre monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est deja utilise dans ce monde.
     * @throws MondeException
     */
    public void lecteurPiedDeBiche(Monde monde) throws SQLException, EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException, MondeException {

        PreparedStatement pst = connection.prepareStatement("SELECT nom FROM PiedDeBiche");
        ResultSet laTable = pst.executeQuery();
        
        String nom = "";
        PiedDeBiche piedDeBiche = null;

        try {
            while (laTable.next()) {
                nom = laTable.getString("nom");
                piedDeBiche = new PiedDeBiche(nom, monde);
            }
        } catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            throw new NomDEntiteDejaUtiliseDansLeMondeException("Ce nom appartient déjà à une autre entite", e);
        } finally {
            pst.close();
        }
    }

    /**
     * Lis les piece et y ajoute les pieds de biche contenus à partir de la base SQL et les ajoute au monde.
     * 
     * @param monde Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws EntiteDejaDansUnAutreMondeException Si la piece existe deja dans un autre monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est deja utilise dans ce monde.
     */
    public void lecteurPiece(Monde monde) throws SQLException, EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException {

        PreparedStatement pst = connection.prepareStatement("SELECT nom FROM Piece WHERE nomMonde=?");
        pst.setString(1, monde.getNom());
        ResultSet laTable = pst.executeQuery();
        
        String nom = "";
        Piece piece = null;

        PreparedStatement pstObjets = null;

        try {
            while (laTable.next()) {
                nom = laTable.getString("nom");
                piece = new Piece(nom, monde);

                pstObjets = connection.prepareStatement("SELECT nomPiedDeBiche FROM Piece, Contient WHERE nomMonde=? AND nom=nomPiece");
                pstObjets.setString(1, monde.getNom());
                ResultSet laTableObjets = pstObjets.executeQuery();

                while (laTableObjets.next()) {
                    nom = laTableObjets.getString("nomPiedDeBiche");
                    piece.deposer((PiedDeBiche)monde.getEntite(nom));
                }

                pstObjets.close();
            }
        } catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            throw new NomDEntiteDejaUtiliseDansLeMondeException("Ce nom appartient déjà à une autre entite", e);
        } finally {
            pst.close();
        }
    }

    /**
     * Lis les porte en les ajoute aux pieces à partir de la base SQL.
     * 
     * @param monde Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws EntiteDejaDansUnAutreMondeException Si la piece existe deja dans un autre monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est deja utilise dans ce monde.
     */
    public void lecteurPorte(Monde monde) throws SQLException, EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException {

        PreparedStatement pst = connection.prepareStatement("SELECT DISTINCT P1.nomPorte, P1.nomPiece AS pieceA, P2.nomPiece AS pieceB FROM Porte, PossedePortePiece P1, PossedePortePiece P2 WHERE nomMonde=? AND nom=P1.nomPorte AND P1.nomPorte = P2.nomPorte AND P1.nomPiece > P2.nomPiece;");
        pst.setString(1, monde.getNom());
        ResultSet laTable = pst.executeQuery();

        String nom = "";
        Porte porte = null;
        Piece pieceA, pieceB = null;

        try {
            while (laTable.next()) {
                nom = laTable.getString("nomPorte");
                pieceA = (Piece)monde.getEntite(laTable.getString("pieceA"));
                pieceB = (Piece)monde.getEntite(laTable.getString("pieceB"));
                porte = new Porte(nom, monde, pieceA, pieceB);
            }
        } catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            throw new NomDEntiteDejaUtiliseDansLeMondeException("Ce nom appartient déjà à une autre entite", e);
        } finally {
            pst.close();
        }
    }

    /**
     * Lis le joueur humain, l'ajoute au monde ainsi qu'a la piece ou il se trouve,
     * et lui donne les pieds de biches lui appartenant à partir de la base SQL.
     * 
     * @param monde Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws MondeException
     * @throws EntiteDejaDansUnAutreMondeException Si la piece existe deja dans un autre monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est deja utilise dans ce monde.
     * @throws ObjetAbsentDeLaPieceException
     * @throws ObjetNonDeplacableException
     */
    public void lecteurJoueurHumain(Monde monde) throws SQLException, MondeException, EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException, ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {

        PreparedStatement pst = connection.prepareStatement("SELECT nom, ptsDeVie, ptsDeForce, nomPiece FROM JoueurHumain WHERE nomMonde=?");        
        pst.setString(1, monde.getNom());
        ResultSet laTable = pst.executeQuery();

        String nom = "";
        int ptsDeVie, ptsDeForce = 0;
        Piece piece = null;
        JoueurHumain joueurHumain = null;

        try {
            if (laTable.next()) {
                nom = laTable.getString("nom");
                ptsDeVie = laTable.getInt("ptsDeVie");
                ptsDeForce = laTable.getInt("ptsDeForce");
                piece = (Piece)monde.getEntite(laTable.getString("nomPiece"));
                joueurHumain = joueurHumain.getInstance(nom, monde, ptsDeVie, ptsDeForce, piece);
                } if (laTable.next()) {
                    throw new MondeException("Il ne peut y avoir qu'un seul joueur humain dans les donnees");
                }
        } catch (NomDEntiteDejaUtiliseDansLeMondeException e) {
            throw new NomDEntiteDejaUtiliseDansLeMondeException("Ce nom appartient déjà à une autre entite", e);
        } finally {
            pst.close();
        }

        pst = connection.prepareStatement("SELECT nomPiedDeBiche FROM JoueurHumain, PossedeJoueurHumainPiedDeBiche WHERE nomMonde=? AND nom=nomJoueurHumain");
        pst.setString(1, monde.getNom());
        laTable = pst.executeQuery();

        PiedDeBiche piedDeBiche = null; 

        try {
            while (laTable.next()) {
                nom = laTable.getString("nomPiedDeBiche");
                piedDeBiche = (PiedDeBiche)monde.getEntite(nom);
                piece.deposer(piedDeBiche);
                joueurHumain.prendre(piedDeBiche);
            }
        } finally {
            pst.close();
        }
    }

    /**
     * Lis l'ensemble des donnees de la base SQL, creer le monde et y ajoute en les creant toutes
     * ses entites.
     * Appele toutes les fonctions precedentes.
     * 
     * @return Le monde.
     * 
     * @throws SQLException Si il y a une erreur liée à la connexion avec la base SQL.
     * @throws ClassNotFoundException
     * @throws MondeException
     * @throws EntiteDejaDansUnAutreMondeException Si la piece existe deja dans un autre monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est deja utilise dans ce monde.
     * @throws ObjetAbsentDeLaPieceException
     * @throws ObjetNonDeplacableException
     */
    public Monde lecteurTables() throws SQLException, ClassNotFoundException, MondeException, NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException, ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        
        Monde monde = null;
        
        try {
            this.connection = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt11", "grtt11", "grtt11");
            monde = lecteurMonde();
            if (!(monde == null)) {
                lecteurPiedDeBiche(monde);
                lecteurPiece(monde);
                lecteurPorte(monde);
                lecteurJoueurHumain(monde);
            }
        } catch (SQLException e) {
            throw new SQLException(e);
        } finally {
            if (this.connection != null) {
                this.connection.close();
            }
        }
        return monde;
    }
}
