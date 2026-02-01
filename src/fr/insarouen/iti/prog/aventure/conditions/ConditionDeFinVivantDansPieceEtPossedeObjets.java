package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * La classe <code>ConditionDeFinVivantDansPieceEtPossedeObjets</code> représente une condition de fin
 * qui est remplie si un vivant donné se trouve dans une pièce précise et possède une liste donnée d'objets.
 */
public class ConditionDeFinVivantDansPieceEtPossedeObjets extends ConditionDeFin{

    /**
     * Le vivant concerné par la condition.
     */
    private Vivant vivant;

    /**
     * La liste des objets que le vivant doit posséder.
     */
    private ArrayList<Objet> objets;

    /**
     * La pièce dans laquelle le vivant doit se trouver.
     */
    private Piece piece;
    
    /**
     * Constructeur de la condition de fin.
     *
     * @param etat L'état du jeu à retourner si la condition est remplie.
     * @param vivant Le vivant dont la position et les objets sont vérifiés.
     * @param piece La pièce que le vivant doit atteindre.
     * @param objet La liste des objets que le vivant doit posséder.
     */
    public ConditionDeFinVivantDansPieceEtPossedeObjets(EtatDuJeu etat, Vivant vivant, Piece piece, Objet... objet) {
        super(etat);
        this.vivant = vivant;
        this.piece = piece;
        this.objets = new ArrayList<>();
        for(Objet o : objet){
            this.objets.add(o);
        }
    }

    /**
     * Vérifie si le vivant est dans la pièce spécifiée et possède tous les objets requis.
     *
     * @return L'état du jeu défini si la condition est remplie, sinon <code>EtatDuJeu.ENCOURS</code>.
     */
    public EtatDuJeu verifierCondition() {
        if (((this.vivant.getPiece()).equals(this.piece)) && ((this.vivant.getObjets()).containsAll(this.objets))) {
            return this.getEtatSiConditionVerifiee();
        } else {
            return EtatDuJeu.ENCOURS;
        }
    }
}