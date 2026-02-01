package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;

public class ConditionDeFinVivantDansPiece extends ConditionDeFin{

    /**
     * Le vivant concerné par la condition.
     */
    private Vivant vivant;

    /**
     * La pièce que le vivant doit atteindre pour remplir la condition.
     */
    private Piece piece;
    
    /**
     * Constructeur de la condition de fin.
     *
     * @param etat L'état du jeu à retourner si la condition est vérifiée.
     * @param vivant Le vivant dont la position est vérifiée.
     * @param piece La pièce que le vivant doit atteindre.
     */
    public ConditionDeFinVivantDansPiece(EtatDuJeu etat, Vivant vivant, Piece piece) {
        super(etat);
        this.vivant = vivant;
        this.piece = piece;
    }

    /**
     * Vérifie si le vivant est dans la pièce attendue.
     * 
     * @return L'état du jeu défini si la condition est remplie, sinon <code>EtatDuJeu.ENCOURS</code>.
     */
    public EtatDuJeu verifierCondition() {
        if ((this.vivant.getPiece()).equals(this.piece)){
            return this.getEtatSiConditionVerifiee();
        } else {
            return EtatDuJeu.ENCOURS;
        }
    }

    public String toString(){
        return this.getClass().getName() + " " + this.getEtatSiConditionVerifiee() + " " + this.vivant.getNom() + " " + this.piece.getNom();
    }
}