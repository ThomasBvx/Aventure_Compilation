package fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.prog.compil.patronsConception.visiteur.Visitable;

import java.util.List;

public class AppelFonction implements Visitable{
    
    private String nomFonction;
    private List<Parametre> params;

    public AppelFonction(String nomFonction, List<Parametre> params) {
        this.nomFonction = nomFonction;
        this.params = params;
    }

    public String getNomFonction(){
        return this.nomFonction;
    }

    public List<Parametre> getParams(){
        return this.params;
    }

    public String toString(){
        String res = nomFonction + "(";
        for (int i = 0; i < params.size(); i++) {
            res += params.get(i).toString();
            if (i < params.size() - 1) {
                res += ", ";
            }
        }
        res += ")";
        return res.toString();
    }

}