package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Factory;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;


public class ITISpaceOperaFactory implements Factory{

    public ITISpaceOperaFactory(){}

    public Galaxie creer_monde(String nom){
        return new Galaxie(nom);
    }

    public Alien creer_monstre(String nom,Monde g , int pointVie, int pointForce, Piece vs) throws MondeException{
        return new Alien(nom, (Galaxie)g, pointVie, pointForce,(VaisseauSpatial)vs);
    }

    public Teleporteur creer_porte(String nom, Monde m, Serrure serrure, Piece pa, Piece pb) throws NomDEntiteDejaUtiliseDansLeMondeException{
        return new Teleporteur(nom,(Galaxie)m, (LecteurBadge)serrure,(VaisseauSpatial)pa,(VaisseauSpatial)pb);
    }

    public Teleporteur creer_porte(String nom, Monde m, Piece pa, Piece pb) throws NomDEntiteDejaUtiliseDansLeMondeException{
        return new Teleporteur(nom,(Galaxie)m,(VaisseauSpatial)pa,(VaisseauSpatial)pb);
    }

    public LecteurBadge creer_serrure(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        return new LecteurBadge(nom, (Galaxie)m);
    }

    public LecteurBadge creer_serrure(Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        return new LecteurBadge((Galaxie)m);
    }

    public VaisseauSpatial creer_piece(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        return new VaisseauSpatial(nom,(Galaxie) m);
    }
    
}
