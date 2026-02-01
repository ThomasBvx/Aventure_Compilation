package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.io.IOException;
import java.io.ObjectInputStream;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * La classe <code>LecteurSerialisation</code> permet de lire un monde et ses conditions de fin
 * à partir d'un flux d'objets sérialisés. Cette classe implémente l'interface <code>Lecteur</code>
 * et utilise la sérialisation Java pour désérialiser les objets.
 */
public class LecteurSerialisation implements Lecteur {

    /**
     * Le flux d'objets sérialisés à partir duquel les données sont lues.
     */
    private ObjectInputStream ois;

    /**
     * Le monde construit à partir des données désérialisées.
     */
    private Monde monde;

    /**
     * La liste des conditions de fin extraites des données désérialisées.
     */
    private List<ConditionDeFin> conditions;

    /**
     * Construit un lecteur à partir d'un flux d'objets sérialisés.
     * Ce constructeur lit et désérialise les objets pour instancier le monde et les conditions de fin.
     *
     * @param ois Le flux d'objets sérialisés contenant les données.
     * @throws IOException En cas d'erreur de lecture.
     * @throws ClassNotFoundException Si les objets lus ne correspondent pas aux types attendus.
     */
    public LecteurSerialisation(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        this.ois = ois;

        // Lecture et vérification de l'objet Monde
        Object mondeObj = this.ois.readObject();
        if (!(mondeObj instanceof Monde)) {
            throw new ClassNotFoundException("L'objet lu n'est pas de type Monde");
        }
        this.monde = (Monde) mondeObj;

        // Lecture et vérification de la liste des conditions de fin
        Object conditionsObj = this.ois.readObject();
        if (!(conditionsObj instanceof List)) {
            if (conditionsObj != null){
                throw new ClassNotFoundException("L'objet lu n'est pas une List");
            }
        }
        else{
            List<?> lConds = (List) conditionsObj;
            List<ConditionDeFin> lCondsVerif = new ArrayList<>();
            for (Object o : lConds) {
                if (!(o instanceof ConditionDeFin)) {
                    throw new ClassNotFoundException("La liste lue ne contient pas des objets de type ConditionDeFin");
                } else {
                    lCondsVerif.add((ConditionDeFin) o);
                }
            }
            this.conditions = lCondsVerif;
        }
        ois.close();
    }

    /**
     * Renvoie le monde construit depuis les données désérialisées.
     *
     * @return Le monde instancié.
     */
    public Monde getMonde() {
        return this.monde;
    }

    /**
     * Renvoie la liste des conditions de fin définies dans les données désérialisées.
     *
     * @return La collection des conditions de fin.
     */
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }
}