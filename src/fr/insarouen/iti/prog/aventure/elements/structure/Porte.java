package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.Activable;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.io.Serializable;

/**
 * La classe Porte représente les portes dans le monde.
 * Une porte permet de relier deux pieces.
 */
public class Porte extends ElementStructurel implements Activable, Serializable {
    
    /**
     * La première pièce à qui la porte appartient.
     */
    private Piece pieceA;

    /**
     * La deuxième pièce à qui la porte appartient.
     */
    private Piece pieceB;

    /**
     * L'état de la porte.
     */
    private Etat etat = Etat.FERME;

    /**
     * La serrure de la porte.
     */
    private Serrure serrure = null;

    /**
     * Constructeur de la classe Porte.
     * 
     * @param nom Le nom de la porte.
     * @param monde Le monde auquel appartient la porte.
     * @param pieceA La premiere piece de la porte.
     * @param pieceB La deuxieme piece de la porte.
     */
    public Porte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
        this.pieceA = pieceA;
        this.pieceB = pieceB;
        pieceA.addPorte(this);
        pieceB.addPorte(this);
    }

    /**
     * Constructeur de la classe Porte avec serrure.
     *
     * @param nom Le nom de la porte.
     * @param monde Le monde auquel appartient la porte.
     * @param serrure La serrure associée à la porte.
     * @param pieceA La première pièce reliée par la porte.
     * @param pieceB La deuxième pièce reliée par la porte.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Porte(String nom, Monde monde, Serrure serrure, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this(nom, monde, pieceA, pieceB);
        this.serrure = serrure;
        if (this.serrure.getEtat() == Etat.VERROUILLE){
            this.etat = Etat.VERROUILLE;
        }
    }

    /**
     * Renvoie la pièce située de l'autre côté de la porte par rapport à une pièce donnée.
     *
     * @param piece La pièce actuelle.
     * @return La pièce de l'autre côté de la porte, ou null si la pièce donnée n'est pas reliée par cette porte.
     */
    public Piece getPieceAutreCote(Piece piece) {
        if (piece.equals(this.pieceA)) {
            return this.pieceB;
        }
        if (piece.equals(this.pieceB)) {
            return this.pieceA;
            }
        return null;
    }

    /**
     * Renvoie la première pièce reliée par la porte.
     *
     * @return La pièce A.
     */
    public Piece getPieceA() {
        return this.pieceA;
    }

    /**
     * Renvoie la deuxième pièce reliée par la porte.
     *
     * @return La pièce B.
     */
    public Piece getPieceB() {
        return this.pieceB;
    }

    /**
     * Renvoie l'état actuel de la porte.
     *
     * @return L'état de la porte (OUVERT, FERME, VERROUILLE).
     */
    public Etat getEtat(){
        return this.etat;
    }

    /**
     * Renvoie la serrure associée à la porte.
     *
     * @return La serrure de la porte, ou {@code null} si la porte n'est pas verrouillable.
     */
    public Serrure getSerrure(){
        return this.serrure;
    }

    /**
     * Active la porte. Si elle est fermée, elle s'ouvre, et inversement.
     * 
     * @throws ActivationImpossibleException si la porte est verrouillée.
     */
    public void activer() throws ActivationImpossibleException{
        if(this.etat == Etat.VERROUILLE){
            throw new ActivationImpossibleException("La porte est verrouillée, on ne peut pas l'activer");
        }
        if (this.etat == Etat.FERME){
            this.etat = Etat.OUVERT;
        } else if (this.etat == Etat.OUVERT){
            this.etat = Etat.FERME;
        }
    }

    /**
     * Active la porte en utilisant un objet.
     * - Si l'objet est un pied-de-biche et que la porte est verrouillée, elle est forcée.
     * - Si l'objet est la clé de la serrure, l'état alterne entre verrouillé et ouvert.
     *
     * @param obj L'objet utilisé pour l'activation.
     * @throws ActivationImpossibleAvecObjetException si l'objet ne peut pas activer cette porte.
     */
    public void activerAvec(Objet obj) throws ActivationImpossibleAvecObjetException{
        if(this.serrure == null){
            throw new ActivationImpossibleAvecObjetException("Cette porte ne peut pas être activée avec un objet");
        }
        if((obj instanceof PiedDeBiche pdb) && (this.etat == Etat.VERROUILLE)){
            this.serrure = null;
            this.etat = Etat.OUVERT;
        } else if(obj == this.serrure.getCle() && obj != null){
            if(this.etat == Etat.FERME || this.etat == Etat.OUVERT){
                this.etat = Etat.VERROUILLE;
            } else if(this.etat == Etat.VERROUILLE){
                this.etat = Etat.OUVERT;
            }
        } else{
            throw new ActivationImpossibleAvecObjetException("Cette porte ne peut pas être activée avec cet objet");
        }
    }

    /**
     * Vérifie si la porte peut être activée avec un objet donné.
     * 
     * @param obj L'objet à tester.
     * @return {@code true} si l'objet peut activer cette porte, {@code false} sinon.
     */
    public boolean activableAvec(Objet obj){
        if(this.serrure == null){
            return false;
        } else{
            if((obj instanceof PiedDeBiche pdb) && (this.etat == Etat.VERROUILLE)){
                return true;
            } else if(obj == this.serrure.getCle()){
                return true;
            } else{
                return false;
            }
        }
    }

    /**
     * Retourne une représentation textuelle de la porte et ses informations.
     *
     * @return Une chaîne de caractères représentant la porte.
     */
    public String toString(){
        String res = String.format("\nnom : %s\nmonde : %s\npieceA : %s\npieceB : %s\netat : %s\n", this.getNom(), this.getMonde().getNom(), this.getPieceA().getNom(), this.getPieceB().getNom(), this.etat);
        if(this.serrure != null){
            res += String.format("serrure : %s\n", this.serrure.getNom());
        }
        return res;
    }
}