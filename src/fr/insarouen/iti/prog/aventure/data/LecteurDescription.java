package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPieceEtPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantMort;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;


import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.spaceopera.ITISpaceOperaFactory;
import fr.insarouen.iti.prog.aventure.ITIAventureFactory;
import fr.insarouen.iti.prog.aventure.Factory;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;


import java.io.Reader;
import java.io.IOException;
import java.util.Scanner;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * La classe <code>LecteurDescription</code> permet de lire un monde et ses conditions de fin
 * à partir d'un flux texte structuré ligne par ligne.
 * Chaque ligne doit décrire une entité ou une condition selon un format prédéfini.
 */
public class LecteurDescription implements Lecteur {

    /**
     * Le monde construit à partir de la description lue.
     */
    private Monde monde;

    /**
     * La liste des conditions de fin extraites de la description.
     */
    private List<ConditionDeFin> conditions;

    private Factory factory;
    /**
     * Construit un lecteur à partir d'un flux texte.
     * Ce constructeur lit et analyse chaque ligne pour instancier le monde et les conditions de fin.
     *
     * @param reader Le flux texte contenant la description.
     * @throws IOException En cas d'erreur de lecture.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si une entité est dupliquée.
     * @throws EntiteDejaDansUnAutreMondeException Si une entité est affectée à un autre monde.
     */
    public LecteurDescription(Reader reader) throws IOException,MondeException ,NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException, ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        this.conditions = new ArrayList<>();
        this.factory = new ITIAventureFactory(); // dans le cas ou on a le meme type de fichier qu'avant
        Scanner scanner = new Scanner(reader);
        while (scanner.hasNextLine()) {
            Scanner ligneScanner = new Scanner(scanner.nextLine());
            String premierMot = ligneScanner.next();
            switch(premierMot){
                case "ITIAventure":
                    this.factory = new ITIAventureFactory();
                    break;
                case "ITISpaceOpera":
                    this.factory = new ITISpaceOperaFactory();
                    break;
                case "Monde":
                    creerMonde(ligneScanner.next());
                    break;
                
                case "Piece":
                    creerPiece(ligneScanner.next());
                    break;

                case "PorteSerrure":
                    creerPorteSerrure(ligneScanner.next(), ligneScanner.next(), ligneScanner.next());
                    break;

                case "Porte":
                    creerPorte(ligneScanner.next(), ligneScanner.next(), ligneScanner.next());
                    break;

                case "Cle":
                    creerCle(ligneScanner.next(), ligneScanner.next());
                    break;

                case "JoueurHumain":
                    creerJoueurHumain(ligneScanner.next(), ligneScanner.next(), ligneScanner.next(), ligneScanner.next());
                    break;

                case "ConditionDeFinVivantDansPiece":
                    creerConditionVivantDansPiece(ligneScanner.next(), ligneScanner.next(), ligneScanner.next());
                    break;

                case "ConditionDeFinVivantDansPieceEtPossedeObjets":
                    creerConditionVivantDansPieceEtPossedeObjets(ligneScanner);
                    break;

                case "ConditionDeFinVivantMort":
                    creerConditionVivantMort(ligneScanner.next(), ligneScanner.next());
                    break;

                case "ConditionDeFinVivantPossedeObjets":
                    creerConditionVivantPossedeObjets(ligneScanner);
                    break;
                case "PiedDeBiche":
                    creerPiedDebiche(ligneScanner);
                    break;

                case "Deposer":
                    String secondMot = ligneScanner.next();
                    switch (secondMot) {
                        case "Piece":
                            deposer_pdb_piece(ligneScanner);
                            break;
                        case "Joueur":
                            deposer_pdb_joueur(ligneScanner);
                            break;
                    }
            }
            
        }
    }

    /**
     * Renvoie le monde construit depuis la description.
     *
     * @return Le monde instancié.
     */
    public Monde getMonde() {
        return this.monde;
    }

    /**
     * Renvoie la liste des conditions de fin définies dans la description.
     *
     * @return La collection des conditions de fin.
     */
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }

    /**
     * Crée un nouveau monde.
     *
     * @param nom Le nom du monde.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé.
     */
    private void creerMonde(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this.monde = this.factory.creer_monde(nom);
        //this.monde = new Monde(nom);
    }

    /**
     * Crée une pièce dans le monde.
     *
     * @param nom Le nom de la pièce.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé.
     * @throws EntiteDejaDansUnAutreMondeException Si la pièce est déjà liée à un autre monde.
     */
    private void creerPiece(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        Piece nvPiece = this.factory.creer_piece(nom, this.monde);
        //Piece nvPiece = new Piece(nom, this.monde);
    }

    /**
     * Crée une porte avec serrure entre deux pièces.
     *
     * @param nom Le nom de la porte.
     * @param pieceAStr Le nom de la première pièce.
     * @param pieceBStr Le nom de la seconde pièce.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé.
     * @throws EntiteDejaDansUnAutreMondeException Si une pièce est dans un autre monde.
     */
    private void creerPorteSerrure(String nom, String pieceAStr, String pieceBStr) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        Piece pieceA = (Piece)this.monde.getEntite(pieceAStr);
        Piece pieceB = (Piece)this.monde.getEntite(pieceBStr);
        
        Serrure nvSerrure = this.factory.creer_serrure(this.monde);
        Porte nvPorteSerrure = this.factory.creer_porte(nom, this.monde, nvSerrure,pieceA, pieceB);
        //Serrure nvSerrure = new Serrure(this.monde);
        //Porte nvPorteSerrure = new Porte(nom, this.monde, nvSerrure, pieceA, pieceB);
    }

    /**
     * Crée une porte simple entre deux pièces.
     *
     * @param nom Le nom de la porte.
     * @param pieceAStr La première pièce.
     * @param pieceBStr La seconde pièce.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé.
     * @throws EntiteDejaDansUnAutreMondeException Si une pièce est déjà liée à un autre monde.
     */
    private void creerPorte(String nom, String pieceAStr, String pieceBStr) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        Piece pieceA = (Piece)this.monde.getEntite(pieceAStr);
        Piece pieceB = (Piece)this.monde.getEntite(pieceBStr);

        Porte nvPorte = this.factory.creer_porte(nom, this.monde, pieceA, pieceB);
        //Porte nvPorte = new Porte(nom, this.monde, pieceA, pieceB);
    }

    /**
     * Crée une clé et la dépose dans une pièce.
     *
     * @param porteAssocieeStr Le nom de la porte associée à la clé.
     * @param pieceDeLaCleStr Le nom de la pièce où déposer la clé.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si une entité est dupliquée.
     */
    private void creerCle(String porteAssocieeStr, String pieceDeLaCleStr) throws NomDEntiteDejaUtiliseDansLeMondeException{
        Piece pieceDeLaCle = (Piece)this.monde.getEntite(pieceDeLaCleStr);
        Porte porteAssociee = (Porte)this.monde.getEntite(porteAssocieeStr);
        Cle laCle = porteAssociee.getSerrure().creerCle();
        pieceDeLaCle.deposer(laCle);
    }

    /**
     * Crée un joueur humain dans une pièce donnée avec des points de vie et de force.
     *
     * @param nom Le nom du joueur.
     * @param pvStr Points de vie.
     * @param pfStr Points de force.
     * @param pieceStr La pièce de départ du joueur.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé.
     * @throws EntiteDejaDansUnAutreMondeException Si la pièce appartient à un autre monde.
     */
    private void creerJoueurHumain(String nom, String pvStr, String pfStr, String pieceStr) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        Piece pieceDuJoueur = (Piece)this.monde.getEntite(pieceStr);
        Objet[] objs = {};
        JoueurHumain.setNullJoueurHumain();
        JoueurHumain joueur = JoueurHumain.getInstance(nom, this.monde, Integer.parseInt(pvStr), Integer.parseInt(pfStr), pieceDuJoueur, objs);
    }

    /**
     * Renvoie l'objet <code>EtatDuJeu</code> correspondant à une chaîne.
     *
     * @param etatStr La chaîne représentant l'état.
     * @return L'état correspondant.
     */
    private EtatDuJeu getEtat(String etatStr){
        switch(etatStr){
            case "ECHEC":
                return EtatDuJeu.ECHEC;
            case "SUCCES":
                return EtatDuJeu.SUCCES;
            case "ENCOURS":
                return EtatDuJeu.ENCOURS;
            default:
                return null;
        }
    }

    /**
     * Crée une condition de fin de type "vivant dans une pièce".
     *
     * @param etatStr État du jeu si la condition est remplie.
     * @param vivantStr Nom du vivant.
     * @param pieceStr Nom de la pièce.
     */
    private void creerConditionVivantDansPiece(String etatStr, String vivantStr, String pieceStr){
        EtatDuJeu etat = this.getEtat(etatStr);
        Vivant vivant = (Vivant)this.monde.getEntite(vivantStr);
        Piece piece = (Piece)this.monde.getEntite(pieceStr);
        this.conditions.add(new ConditionDeFinVivantDansPiece(etat, vivant, piece));
    }

    /**
     * Crée une condition de fin de type "vivant dans une pièce et possède des objets".
     *
     * @param ligneScanner Le scanner contenant le reste de la ligne.
     */
    private void creerConditionVivantDansPieceEtPossedeObjets(Scanner ligneScanner){
        EtatDuJeu etat = this.getEtat(ligneScanner.next());
        Vivant vivant = (Vivant)this.monde.getEntite(ligneScanner.next());          
        Piece piece = (Piece)this.monde.getEntite(ligneScanner.next());
        List<Objet> lObj = new ArrayList<>();
        do{
            lObj.add((Objet)this.monde.getEntite(ligneScanner.next()));
        } while(ligneScanner.hasNext());
        Objet[] tabObj = lObj.toArray(new Objet[lObj.size()]);
        this.conditions.add(new ConditionDeFinVivantDansPieceEtPossedeObjets(etat, vivant, piece, tabObj));
    }

    /**
     * Crée une condition de fin de type "vivant est mort".
     *
     * @param etatStr État du jeu si la condition est remplie.
     * @param vivantStr Nom du vivant.
     */
    private void creerConditionVivantMort(String etatStr, String vivantStr){
        EtatDuJeu etat = this.getEtat(etatStr);
        Vivant vivant = (Vivant)this.monde.getEntite(vivantStr);
        this.conditions.add(new ConditionDeFinVivantMort(etat, vivant));
    }

    /**
     * Crée une condition de fin de type "vivant possède des objets".
     *
     * @param ligneScanner Le scanner contenant le reste de la ligne.
     */
    private void creerConditionVivantPossedeObjets(Scanner ligneScanner){
        EtatDuJeu etat = this.getEtat(ligneScanner.next());
        Vivant vivant = (Vivant)this.monde.getEntite(ligneScanner.next());          
        List<Objet> lObj = new ArrayList<>();
        do{
            lObj.add((Objet)this.monde.getEntite(ligneScanner.next()));
        } while(ligneScanner.hasNext());
        Objet[] tabObj = lObj.toArray(new Objet[lObj.size()]);
        this.conditions.add(new ConditionDeFinVivantPossedeObjets(etat, vivant, tabObj));
    }

    private void creerPiedDebiche(Scanner ligneScanner) throws MondeException{
        String nom = ligneScanner.next();
        new PiedDeBiche(nom, this.monde);
    }

    private void deposer_pdb_piece(Scanner ligScanner) throws ObjetNonDeplacableException{
        Piece piece = (Piece)this.monde.getEntite(ligScanner.next());
        PiedDeBiche pdb = (PiedDeBiche)this.monde.getEntite(ligScanner.next());
        piece.deposer(pdb);
    }

    private void deposer_pdb_joueur(Scanner ligScanner) throws ObjetAbsentDeLaPieceException , ObjetNonDeplacableException{
        JoueurHumain jHumain = (JoueurHumain)this.monde.getEntite(ligScanner.next());
        Piece p = jHumain.getPiece();
        PiedDeBiche pdb = (PiedDeBiche)this.monde.getEntite(ligScanner.next());
        p.deposer(pdb);
        jHumain.prendre(pdb);
    }
}
