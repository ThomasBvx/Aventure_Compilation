package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.MondeException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public interface Factory {

    public Monde creer_monde(String nom);

    public Monstre creer_monstre(String nom,Monde m , int pointVie, int pointForce, Piece piece) throws MondeException;

    public Porte creer_porte(String nom, Monde m, Serrure serrure, Piece pa, Piece pb) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public Porte creer_porte(String nom, Monde m, Piece pa, Piece pb) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public Serrure creer_serrure(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public Serrure creer_serrure(Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public Piece creer_piece(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException;
}
