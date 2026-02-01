package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import java.lang.reflect.InvocationTargetException;

/**
 * L'interface <code>Executable</code> définit une méthode unique pour exécuter une action
 * dans le contexte du jeu d'aventure. Les classes qui implémentent cette interface doivent
 * fournir une implémentation de la méthode <code>executer</code>, qui peut lever une
 * <code>ITIAventureException</code> en cas d'erreur.
 */
public interface Executable {

    /**
     * Exécute l'action définie par l'implémentation.
     * Cette méthode doit contenir la logique spécifique à l'exécution de l'action.
     *
     * @throws ITIAventureException Si une erreur survient lors de l'exécution de l'action.
     */
    void executer() throws ITIAventureException;
}