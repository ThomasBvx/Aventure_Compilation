package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import java.io.Serializable;

/**
 * La classe abstraite <code>ConditionDeFin</code> représente une condition de fin de jeu.
 * Elle permet de définir si une certaine condition est remplie pour terminer la partie,
 * ainsi que l'état du jeu qui en résulte (victoire, défaite, etc.).
 *
 * Les classes qui étendent cette classe doivent implémenter la méthode
 * <code>verifierCondition</code> pour définir leur propre logique de vérification.
 */
public abstract class ConditionDeFin implements Serializable{

    /**
     * L'état du jeu.
     */
    private EtatDuJeu etat;

    /**
     * Constructeur de la condition de fin.
     *
     * @param etat L'état du jeu associé à cette condition si elle est remplie.
     */
    public ConditionDeFin(EtatDuJeu etat) {
        this.etat = etat;
    }

    /**
     * Renvoie l'état du jeu si la condition de fin est vérifiée.
     *
     * @return L'état du jeu associé à cette condition.
     */
    public EtatDuJeu getEtatSiConditionVerifiee(){
        return this.etat;
    }

    /**
     * Vérifie si la condition de fin est remplie.
     * Si c'est le cas, renvoie l'état correspondant (victoire, défaite, etc.),
     * sinon retourne <code>null</code> ou un autre état selon l'implémentation.
     *
     * @return L'état du jeu si la condition est remplie.
     */
    public abstract EtatDuJeu verifierCondition();
}