package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.io.Serializable;

/**
 * La classe abstraite Entite représente une entité appartenant à un monde.
 * Chaque entité possède un nom et est associée à un monde spécifique.
 */
public abstract class Entite implements Serializable{
    private String nom;
    private Monde monde;

    /**
     * Constructeur de la classe Entite.
     *
     * @param nom   Le nom de l'entité.
     * @param monde Le monde auquel appartient l'entité.
     */
    public Entite(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this.nom = nom;
        this.monde = monde;
        try{
            monde.ajouterEntite(this);
        }
        catch(EntiteDejaDansUnAutreMondeException ex){
            throw new Error("Ne devrait pas arriver");
        }
    }

    /**
     * Retourne le nom de l'entité.
     *
     * @return Le nom de l'entité.
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Retourne le nom du monde auquel appartient l'entité.
     *
     * @return Le nom du monde de l'entité.
     */
    public Monde getMonde() {
        return this.monde;
        //return this.monde.getNom();
    }

    /**
     * Compare l'entité avec un autre objet pour vérifier s'ils sont identiques.
     * Deux entités sont considérées comme égales si elles ont le même nom et appartiennent au même monde.
     *
     * @param o L'objet à comparer.
     * @return true si les entités sont identiques, false sinon.
     */
    public boolean equals(Object o) {
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        return this.getNom().equals(((Entite) o).getNom()) &&
               this.monde.getNom().equals(((Entite) o).monde.getNom());
    }

    /**
     * Retourne une représentation textuelle de l'entité sous la forme :
     * "Nom de l'entité \n Nom du monde".
     *
     * @return Une chaîne de caractères représentant l'entité.
     */
    public String toString() {
        return String.format("%s\n%s", this.nom, this.monde.getNom());
    }
}
