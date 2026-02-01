package fr.insarouen.iti.prog.aventure;

/**
 * Une exception de base pour l'application ITI Aventure.
 * Cette classe étend {@link Exception}.
 */
public class ITIAventureException extends Exception {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public ITIAventureException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public ITIAventureException(String message, Throwable cause) {
        super(message, cause);
    }
}