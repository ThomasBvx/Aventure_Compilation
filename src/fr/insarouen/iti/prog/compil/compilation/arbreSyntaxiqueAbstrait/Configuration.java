package fr.insarouen.iti.prog.compil.compilation.arbreSyntaxiqueAbstrait;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import fr.insarouen.iti.prog.compil.patronsConception.visiteur.Visitable;

public class Configuration implements Visitable{

    private List<Affectation> lAff;

    public Configuration(List<Affectation> desAff) {
        this.lAff = new ArrayList<>();
        this.lAff.addAll(desAff);
    }

    public List<Affectation> getAffectations(){
        return this.lAff;
    }

}