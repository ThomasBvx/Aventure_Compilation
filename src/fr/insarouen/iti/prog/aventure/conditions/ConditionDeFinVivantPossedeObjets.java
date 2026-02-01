package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * La classe <code>ConditionDeFinVivantPossedeObjets</code> représente une condition de fin
 * qui est remplie si un vivant possède une liste donnée d'objets, peu importe sa position dans le monde.
 */
public class ConditionDeFinVivantPossedeObjets extends ConditionDeFin {

    /**
     * Le vivant concerné par la condition.
     */
    private Vivant vivant;

    /**
     * La liste des objets que le vivant doit posséder pour que la condition soit remplie.
     */
    private ArrayList<Objet> objets;

    /**
     * Constructeur de la condition de fin.
     *
     * @param etat L'état du jeu à retourner si la condition est remplie.
     * @param vivant Le vivant dont les objets sont vérifiés.
     * @param objet La liste des objets que le vivant doit posséder.
     */
    public ConditionDeFinVivantPossedeObjets(EtatDuJeu etat, Vivant vivant, Objet... objet) {
        super(etat);
        this.vivant = vivant;
        this.objets = new ArrayList<>();
        for(Objet o : objet){
            this.objets.add(o);
        }
    }

    /**
     * Vérifie si le vivant possède tous les objets spécifiés.
     *
     * @return L'état du jeu défini si tous les objets sont possédés, sinon <code>EtatDuJeu.ENCOURS</code>.
     */
    public EtatDuJeu verifierCondition() {
        if ((this.vivant.getObjets()).containsAll(this.objets)) {
            return this.getEtatSiConditionVerifiee();
        } else {
            return EtatDuJeu.ENCOURS;
        }
    }

    public String toString(){
        return this.getClass().getName() + " " + this.getEtatSiConditionVerifiee() + " " + this.vivant.getNom() + " " + this.objets;
    }
}