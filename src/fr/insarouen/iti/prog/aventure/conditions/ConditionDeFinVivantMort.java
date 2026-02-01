package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;

/**
 * La classe <code>ConditionDeFinVivantMort</code> représente une condition de fin
 * qui est remplie lorsqu'un vivant donné est mort.
 */
public class ConditionDeFinVivantMort extends ConditionDeFin{

    /**
     * Le vivant concerné par la condition.
     */
    private Vivant vivant;
    
    /**
     * Constructeur de la condition de fin.
     *
     * @param etat L'état du jeu à retourner si la condition est remplie.
     * @param vivant Le vivant dont l'état de vie est vérifié.
     */
    public ConditionDeFinVivantMort(EtatDuJeu etat, Vivant vivant) {
        super(etat);
        this.vivant = vivant;
    }

    /**
     * Vérifie si le vivant est mort.
     *
     * @return L'état du jeu défini si le vivant est mort, sinon <code>EtatDuJeu.ENCOURS</code>.
     */
    public EtatDuJeu verifierCondition() {
        if (this.vivant.estMort()) {
            return this.getEtatSiConditionVerifiee();
        } else {
            return EtatDuJeu.ENCOURS;
        }
    }
}