package fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.prog.compil.patronsConception.visiteur.Visitable;

public class Parametre implements Visitable{

    private String identifiant = null;
    private Constante constante = null;
    private AppelFonction appel_fonction = null;

    public Parametre(String id){
        this.identifiant = id;
    }

    public Parametre(Constante cte){
        this.constante = cte;
    }

    public Parametre(AppelFonction af){
        this.appel_fonction = af;
    }

    public Parametre(){

    }

    public void setConstante(Constante cte){
        this.constante = cte;
    }

    public Object getParametre(){
        if(this.identifiant == null){
            if(this.constante == null){
                return this.appel_fonction;
            }
            return this.constante;
        }
        return this.identifiant;
    }

    public String toString(){
        Object p = this.getParametre();
        if(p instanceof String){
            return (String)p;
        } else{
            return p.toString();
        }
    }

}