package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.spaceopera.LecteurBadge;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

public class Teleporteur extends Porte{
    
    public Teleporteur(String nom, Galaxie g, LecteurBadge lecteurBadge, VaisseauSpatial v1, VaisseauSpatial v2) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, g, lecteurBadge, v1,v2);
    }

    public Teleporteur(String nom, Galaxie g, VaisseauSpatial v1, VaisseauSpatial v2) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, g, v1,v2);
    }

    
}
