package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;

/**
 * L'interface <code>Lecteur</code> définit les méthodes nécessaires pour lire
 * un monde et ses conditions de fin à partir d'une source de données.
 */
public interface Lecteur {

    /**
     * Renvoie le monde lu à partir de la source.
     *
     * @return Le monde.
     */
    public Monde getMonde();

    /**
     * Renvoie les conditions de fin lues à partir de la source.
     *
     * @return Une collection de conditions de fin.
     */
    public Collection<ConditionDeFin> getConditionsDeFin();
}