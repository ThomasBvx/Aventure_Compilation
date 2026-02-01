package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import java.io.Serializable;

/**
 * La classe PiedDeBiche représente un objet pouvant être utilisé dans un monde.
 * Cet objet est toujours déplaçable.
 */
public class PiedDeBiche extends Objet implements Serializable{

    /**
     * Constructeur de la classe PiedDeBiche.
     *
     * @param nom   Le nom du pied-de-biche.
     * @param monde Le monde auquel appartient le pied-de-biche.
     */
    public PiedDeBiche(String nom, Monde monde) throws MondeException{
        super(nom, monde);
    }

    /**
     * Indique que le pied-de-biche est toujours déplaçable.
     *
     * @return true, car un pied-de-biche peut être déplacé.
     */
    public boolean estDeplacable() {
        return true;
    }

    /**
     * Retourne une représentation textuelle du pied-de-biche.
     *
     * @return Une chaîne de caractères représentant le pied-de-biche.
     */
    public String toString() {
        return super.toString();
    }
}
