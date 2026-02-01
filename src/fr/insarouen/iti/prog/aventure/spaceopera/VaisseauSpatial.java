package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * La classe VaisseauSpatial représente une pièce dans un monde.
 * Une pièce peut contenir des objets et des vivants.
 */
public class VaisseauSpatial extends Piece{

    /**
     * Constructeur de la classe VaisseauSpatial.
     *
     * @param nom   Le nom du vaisseau Spatial.
     * @param monde Le monde auquel appartient le vaisseau Spatial.
     */
    public VaisseauSpatial(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }
}
