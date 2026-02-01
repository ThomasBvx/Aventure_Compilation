package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.Activable;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.io.Serializable;


/**
 * La classe <code>Serrure</code> représente une serrure dans le jeu d'aventure.
 * Une serrure peut être verrouillée ou déverrouillée à l'aide d'une clé spécifique.
 * Cette classe hérite de <code>Objet</code> et implémente les interfaces <code>Activable</code>
 * et <code>Serializable</code> pour permettre l'activation et la sérialisation des instances de serrure.
 */
public class Serrure extends Objet implements Activable, Serializable {

    /**
     * L'état actuel de la serrure (verrouillée ou déverrouillée).
     */
    private Etat etat;

    /**
     * La clé associée à cette serrure.
     */
    private Cle cle = null;

    /**
     * Construit une nouvelle serrure avec un nom donné et l'associe à un monde.
     * La serrure est initialement verrouillée.
     *
     * @param nom Le nom de la serrure.
     * @param monde Le monde auquel la serrure appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom de la serrure est déjà utilisé dans le monde.
     */
    public Serrure(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
        this.etat = Etat.VERROUILLE;
    }

    /**
     * Construit une nouvelle serrure avec un nom généré automatiquement et l'associe à un monde.
     * La serrure est initialement verrouillée.
     *
     * @param monde Le monde auquel la serrure appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom généré est déjà utilisé dans le monde.
     */
    public Serrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        this(monde.genererNom("serrure"), monde);
    }

    /**
     * Vérifie si la serrure est déplaçable.
     *
     * @return <code>false</code> car une serrure n'est pas déplaçable.
     */
    @Override
    public boolean estDeplacable() {
        return false;
    }

    /**
     * Renvoie l'état actuel de la serrure.
     *
     * @return L'état de la serrure (verrouillée ou déverrouillée).
     */
    public Etat getEtat() {
        return this.etat;
    }

    public void setEtat(Etat etat) {
        this.etat = etat;
    }
    /**
     * Active la serrure de manière autonome.
     * Cette méthode lève une exception car une serrure ne peut pas être activée sans clé.
     *
     * @throws ActivationImpossibleException Si l'activation autonome n'est pas possible.
     */
    @Override
    public void activer() throws ActivationImpossibleException {
        throw new ActivationImpossibleException("On ne peut pas activer une serrure sans clé");
    }

    /**
     * Active la serrure en utilisant un objet spécifique.
     * Si l'objet est la clé associée, la serrure change d'état (verrouillée/déverrouillée).
     *
     * @param obj L'objet utilisé pour activer la serrure.
     * @throws ActivationImpossibleAvecObjetException Si l'objet n'est pas la bonne clé pour cette serrure.
     */
    @Override
    public void activerAvec(Objet obj) throws ActivationImpossibleAvecObjetException {
        if (obj.equals(this.cle)) {
            if (this.etat == Etat.VERROUILLE) {
                this.etat = Etat.DEVERROUILLE;
            } else {
                this.etat = Etat.VERROUILLE;
            }
        } else {
            throw new ActivationImpossibleAvecObjetException("Ce n'est pas la bonne clé pour cette serrure");
        }
    }

    /**
     * Vérifie si la serrure peut être activée avec un objet spécifique.
     *
     * @param obj L'objet à vérifier.
     * @return <code>true</code> si l'objet est la clé associée à la serrure, <code>false</code> sinon.
     */
    @Override
    public boolean activableAvec(Objet obj) {
        return (obj != null && obj.equals(this.cle));
    }

    /**
     * Crée une clé pour cette serrure si elle n'en a pas déjà une.
     *
     * @return La clé créée, ou <code>null</code> si la serrure a déjà une clé.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom généré pour la clé est déjà utilisé dans le monde.
     */
    public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException {
        if (this.cle == null) {
            this.cle = new Cle(this.getMonde().genererNom("cle"), this.getMonde());
            return this.cle;
        } else {
            return null;
        }
    }

    public Cle creerCle(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        if (this.cle == null) {
            this.cle = new Cle(nom, this.getMonde());
            return this.cle;
        } else {
            return null;
        }
    }

    /**
     * Renvoie la clé associée à cette serrure.
     *
     * @return La clé associée, ou <code>null</code> si la serrure n'a pas de clé.
     */
    public Cle getCle() {
        return this.cle;
    }

    /**
     * Renvoie une représentation sous forme de chaîne de caractères de la serrure.
     *
     * @return Une chaîne de caractères représentant la serrure.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}