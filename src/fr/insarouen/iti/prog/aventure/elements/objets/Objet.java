package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;


/**
 * La classe abstraite Objet représente un objet dans un monde.
 * Un objet est une entité qui peut ou non être déplacé.
 */
public abstract class Objet extends Entite {

    /**
     * Constructeur de la classe Objet.
     *
     * @param nom   Le nom de l'objet.
     * @param monde Le monde auquel appartient l'objet.
     */
    public Objet(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    /**
     * Détermine si l'objet peut être déplacé.
     *
     * @return true si l'objet est déplaçable, false sinon.
     */
    public abstract boolean estDeplacable();

    /**
     * Retourne une représentation textuelle de l'objet.
     *
     * @return Une chaîne de caractères représentant l'objet.
     */
    public String toString() {
        return super.toString();
    }
}
