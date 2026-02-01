package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.io.IOException;
import java.io.ObjectOutputStream;

import java.util.Collection;

/**
 * La classe <code>EnregistreurSerialisation</code> implémente l'interface <code>Enregistreur</code>
 * et permet de sauvegarder un monde et ses conditions de fin à l'aide de la sérialisation Java.
 */
public class EnregistreurSerialisation implements Enregistreur {

    /**
     * Le flux de sortie utilisé pour la sérialisation des objets.
     */
    private ObjectOutputStream oos;

    /**
     * Constructeur de l'enregistreur par sérialisation.
     *
     * @param oos Le flux de sortie sur lequel seront écrits les objets sérialisés.
     * @throws IOException Si une erreur d'entrée/sortie survient lors de l'initialisation.
     */
    public EnregistreurSerialisation(ObjectOutputStream oos) throws IOException {
        this.oos = oos;
    }

    /**
     * Sérialise et enregistre le monde et les conditions de fin associées.
     *
     * @param monde Le monde à enregistrer.
     * @param conditionsDeFin La collection des conditions de fin du jeu.
     * @throws IOException Si une erreur survient lors de l'écriture des objets.
     */
    public void enregistrer(Monde monde, Collection<ConditionDeFin> conditionsDeFin) throws IOException {
        oos.writeObject(monde);
        oos.writeObject(conditionsDeFin);
        oos.close();
    }
}