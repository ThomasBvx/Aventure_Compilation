package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.io.Serializable;

/**
 * La classe <code>Cle</code> représente une clé dans le jeu d'aventure.
 * Une clé est un objet déplaçable qui peut être utilisé pour ouvrir des serrures.
 * Cette classe hérite de <code>Objet</code> et implémente <code>Serializable</code> pour permettre
 * la sérialisation des instances de clé.
 */
public class Cle extends Objet implements Serializable {

    /**
     * Construit une nouvelle clé avec un nom donné et l'associe à un monde.
     *
     * @param nom Le nom de la clé.
     * @param monde Le monde auquel la clé appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom de la clé est déjà utilisé dans le monde.
     */
    protected Cle(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
    }

    /**
     * Vérifie si la clé est déplaçable.
     *
     * @return <code>true</code> car une clé est toujours déplaçable.
     */
    @Override
    public boolean estDeplacable() {
        return true;
    }

    /**
     * Renvoie une représentation sous forme de chaîne de caractères de la clé.
     *
     * @return Une chaîne de caractères représentant la clé.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}