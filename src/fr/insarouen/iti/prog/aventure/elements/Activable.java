package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

/**
 * L'interface <code>Activable</code> définit les méthodes nécessaires pour activer une entité,
 * soit de manière autonome, soit en utilisant un objet spécifique. Les entités qui implémentent
 * cette interface peuvent être activées dans le contexte du jeu d'aventure.
 */
public interface Activable {

    /**
     * Active l'entité de manière autonome.
     *
     * @throws ActivationImpossibleException Si l'activation autonome n'est pas possible.
     */
    void activer() throws ActivationImpossibleException;

    /**
     * Active l'entité en utilisant un objet spécifique.
     *
     * @param obj L'objet utilisé pour activer l'entité.
     * @throws ActivationImpossibleAvecObjetException Si l'activation avec l'objet spécifié n'est pas possible.
     */
    void activerAvec(Objet obj) throws ActivationImpossibleAvecObjetException;

    /**
     * Vérifie si l'entité peut être activée avec un objet spécifique.
     *
     * @param obj L'objet à vérifier.
     * @return <code>true</code> si l'entité peut être activée avec l'objet spécifié, <code>false</code> sinon.
     */
    boolean activableAvec(Objet obj);
}