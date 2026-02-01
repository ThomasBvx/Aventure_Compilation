package fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.prog.compil.patronsConception.visiteur.Visitable;

public class Affectation implements Visitable{
    
    private String identifiant;
    private AppelFonction appelFonction;

    public Affectation(String identifiant, AppelFonction appelFonction) {
        this.identifiant = identifiant;
        this.appelFonction = appelFonction;
    }

    public String getIdentifiant(){
        return this.identifiant;
    }

    public AppelFonction getAppelFonction(){
        return this.appelFonction;
    }

    public String toString(){
        String res = this.identifiant + " = " + this.appelFonction.toString();
        return res;
    }

}