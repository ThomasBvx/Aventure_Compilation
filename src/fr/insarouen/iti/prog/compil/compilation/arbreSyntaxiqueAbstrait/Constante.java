package fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;

public class Constante extends Parametre{
    private String str = null;
    private EtatDuJeu etatDuJeu = null;
    private Integer nb = null;

    public Constante(String cte) {
        super();
        switch(cte){
            case "SUCCES":
                this.etatDuJeu = EtatDuJeu.SUCCES;
                break;
            case "ECHEC":
                this.etatDuJeu = EtatDuJeu.ECHEC;
                break;
            case "ENCOURS":
                this.etatDuJeu = EtatDuJeu.ENCOURS;
                break;
            default:
                this.str = cte;
        }
        super.setConstante(this);
    }

    public Constante(Integer nb){
        super();
        this.nb = nb;
        super.setConstante(this);
    }

    public Object getConstante(){
        if(this.str == null){
            if(this.etatDuJeu == null){
                return this.nb;
            }
            return this.etatDuJeu;
        }
        return this.str;
    }

    public String toString(){
        Object c = this.getConstante();
        if(c instanceof String){
            return "\"" + (String)c + "\"";
        } else if(c instanceof Integer){
            return c.toString();
        } else{
            if(c.equals(EtatDuJeu.SUCCES)){
                return "SUCCES";
            } else if(c.equals(EtatDuJeu.ECHEC)){
                return "ECHEC";
            } else{
                return "ENCOURS";
            }
        }
    }

}