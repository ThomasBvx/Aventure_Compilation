package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.Collection;

/**
 * L'interface <code>Enregistreur</code> définit un contrat pour les classes chargées
 * de sauvegarder un monde ainsi que ses conditions de fin.
 */
public interface Enregistreur {

    /**
     * Enregistre le monde et ses conditions de fin.
     *
     * @param monde Le monde à enregistrer.
     * @param conditionsDeFin La collection de conditions de fin associées au monde.
     * @throws Throwable Si une erreur survient lors de l'enregistrement.
     */
    void enregistrer(Monde monde, Collection<ConditionDeFin> conditionsDeFin) throws Throwable;
}