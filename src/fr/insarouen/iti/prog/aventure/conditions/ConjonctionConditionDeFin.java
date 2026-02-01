package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.ArrayList;

/**
 * Représente une condition de fin composée d'une conjonction logique de plusieurs conditions.
 * Vérifie l'état du jeu en fonction de multiples conditions combinées.
 * 
 * @see ConditionDeFin
 */
public class ConjonctionConditionDeFin extends ConditionDeFin {

    /**
     * La liste des conditions de fin
     */
    private ArrayList<ConditionDeFin> listDConditions;

    /**
     * Construit une conjonction de conditions de fin.
     * 
     * @param etat État du jeu à retourner si toutes les conditions sont vérifiées
     * @param conditions Liste des conditions à vérifier (une ou plusieurs)
     */
    public ConjonctionConditionDeFin(EtatDuJeu etat, ConditionDeFin... conditions) {
        super(etat);
        listDConditions = new ArrayList<ConditionDeFin>();
        for (ConditionDeFin cdf : conditions) {
            listDConditions.add(cdf);
        }
    }

    /**
     * Vérifie l'ensemble des conditions selon la logique de conjonction (ECHEC > EN COURS > SUCCES).
     * 
     * @return L'état du jeu résultant de la vérification des conditions :
     *         - ECHEC      si au moins une condition échoue
     *         - ENCOURS    si au moins une condition est en cours et que les autres conditions ne sont pas ECHEC
     *         - SUCCES     uniquement si toutes les conditions sont réussies
     */
    public EtatDuJeu verifierCondition() {
        int flag = 0 ;
        for (ConditionDeFin cdf : this.listDConditions) {
            if (cdf.getEtatSiConditionVerifiee().equals(EtatDuJeu.ECHEC)) {
                return EtatDuJeu.ECHEC;
            }
            if (cdf.getEtatSiConditionVerifiee().equals(EtatDuJeu.ENCOURS)) {
                flag += 1;
            }
        }
        if (flag >= 1 ){
            return EtatDuJeu.ENCOURS;
        }
        return EtatDuJeu.SUCCES;
    }
}