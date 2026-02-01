package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.io.Serializable;

/**
 * La classe abstraite ElementStructurel représente un élément structurel d'un monde.
 * Un élément structurel est une entité qui fait partie de l'environnement et ne peut pas être déplacé.
 */
public abstract class ElementStructurel extends Entite implements Serializable{

    /**
     * Constructeur de la classe ElementStructurel.
     *
     * @param nom   Le nom de l'élément structurel.
     * @param monde Le monde auquel appartient l'élément structurel.
     */
    public ElementStructurel(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    /**
     * Retourne une représentation textuelle de l'élément structurel.
     *
     * @return Une chaîne de caractères représentant l'élément structurel.
     */
    public String toString() {
        return super.toString();
    }
}
