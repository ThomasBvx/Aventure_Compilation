package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Une exception spécifique liée à la gestion des vivants dans l'application ITI Aventure.
 * Cette classe étend {@link ITIAventureException}.
 */
public class VivantException extends ITIAventureException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public VivantException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public VivantException(String message, Throwable cause) {
        super(message, cause);
    }
}