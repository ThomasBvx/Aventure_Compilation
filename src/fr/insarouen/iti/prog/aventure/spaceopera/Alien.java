package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

public class Alien extends Monstre{
    
    public Alien(String nom, Galaxie g, int pointVie, int pointForce, VaisseauSpatial vs) throws MondeException{
        super(nom,g, pointVie, pointForce,vs);
    }
}
