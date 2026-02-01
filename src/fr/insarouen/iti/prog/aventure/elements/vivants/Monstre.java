package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.MondeException;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Collection;

/**
 * La classe <code>Monstre</code> représente un monstre dans le jeu d'aventure.
 * Un monstre est un vivant qui peut se déplacer entre les pièces, ramasser et déposer des objets,
 * et perdre des points de vie à chaque tour.
 */
public class Monstre extends Vivant {

    /**
     * Construit un nouveau monstre avec un nom, des points de vie, des points de force,
     * et une pièce de départ.
     *
     * @param nom Le nom du monstre.
     * @param monde Le monde auquel le monstre appartient.
     * @param pointVie Les points de vie du monstre.
     * @param pointForce Les points de force du monstre.
     * @param piece La pièce de départ du monstre.
     * @throws MondeException Si le nom du monstre est déjà utilisé dans le monde.
     */
    // public Monstre(String nom, Monde monde, int pointVie, int pointForce, Piece piece) throws MondeException {
    //     super(nom, monde, pointVie, pointForce, piece, new Objet[0]);
    // }

    public Monstre(String nom, Monde monde, int pointVie, int pointForce, Piece piece, Objet... objets) throws MondeException {
        super(nom, monde, pointVie, pointForce, piece, objets);
    }

    /**
     * Exécute les actions du monstre à chaque tour.
     * Le monstre perd un point de vie, cherche une porte ouverte ou fermée à franchir,
     * ramasse tous les objets dans la nouvelle pièce, et dépose tous ses objets actuels.
     *
     * @throws ITIAventureException Si une erreur survient lors de l'exécution des actions.
     */
    @Override
    public void executer() throws ITIAventureException {
        if (this.pointVie > 0) {
            this.pointVie--;
            Optional<Porte> premierePorteOuverteOuFermee = this.getPiece().getPortes().stream()
                    .filter(p -> (p.getEtat() == Etat.OUVERT) || (p.getEtat() == Etat.FERME))
                    .findFirst();
            if (premierePorteOuverteOuFermee.isPresent()) {
                Porte porteFranchissable = premierePorteOuverteOuFermee.get();
                if (porteFranchissable.getEtat() == Etat.FERME) {
                    porteFranchissable.activer();
                }
                this.franchir(porteFranchissable);
                Collection<Objet> inventaireMonstreTemp = this.getObjets();
                for (Objet o : this.getPiece().getObjets()) {
                    this.prendre(o);
                }
                for (Objet o : inventaireMonstreTemp) {
                    this.deposer(o);
                }
            }
        }
    }

    @Override
    public String toString() {
        String res = "";
        res += this.getNom() + " :\n";
        res += "Objets possédés : \n";
        for (Objet o : this.getObjets()) {
            res += "\t" + o.getNom() + "\n";
        }
        res += "Points de vie : " + this.getPointVie() + "\n";
        res += "Points de force : " + this.getPointForce() + "\n";
        res += "Pièce du Monstre : " + this.getPiece().toString();
        return res;
    }
}