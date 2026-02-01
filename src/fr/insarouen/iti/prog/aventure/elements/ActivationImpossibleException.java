package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.ActivationException;

/**
 * Une exception spécifique liée à la gestion des activations dans l'application ITI Aventure.
 * Cette classe étend {@link ITIAventureException}.
 */
public class ActivationImpossibleException extends ActivationException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public ActivationImpossibleException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public ActivationImpossibleException(String message, Throwable cause) {
        super(message, cause);
    }
}