package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;


/**
 * La classe <code>CommandeImpossiblePourLeVivantException</code> représente une exception
 * levée lorsqu'une commande ne peut pas être exécutée par un vivant dans le jeu d'aventure.
 * Cette exception hérite de <code>ITIAventureException</code> et fournit des constructeurs
 * pour créer des instances avec des messages d'erreur personnalisés.
 */
public class CommandeImpossiblePourLeVivantException extends ITIAventureException {

    /**
     * Construit une nouvelle exception avec un message d'erreur spécifique.
     *
     * @param message Le message d'erreur décrivant la raison pour laquelle la commande est impossible.
     */
    public CommandeImpossiblePourLeVivantException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec un message d'erreur spécifique et une cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison pour laquelle la commande est impossible.
     * @param cause La cause sous-jacente de l'exception.
     */
    public CommandeImpossiblePourLeVivantException(String message, Throwable cause) {
        super(message, cause);
    }
}