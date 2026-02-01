package fr.insarouen.iti.prog.aventure;

/**
 * Une exception levée lorsqu'un nom d'entité est déjà utilisé dans un monde.
 * Cette classe étend {@link MondeException}.
 */
public class NomDEntiteDejaUtiliseDansLeMondeException extends MondeException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public NomDEntiteDejaUtiliseDansLeMondeException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public NomDEntiteDejaUtiliseDansLeMondeException(String message, Throwable cause) {
        super(message, cause);
    }
}