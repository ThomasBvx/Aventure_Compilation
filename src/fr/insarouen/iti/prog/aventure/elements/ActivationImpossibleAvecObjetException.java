package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;

/**
 * Une exception spécifique liée à la gestion des activations dans l'application ITI Aventure.
 * Cette classe étend {@link ITIAventureException}.
 */
public class ActivationImpossibleAvecObjetException extends ActivationException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public ActivationImpossibleAvecObjetException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public ActivationImpossibleAvecObjetException(String message, Throwable cause) {
        super(message, cause);
    }
}