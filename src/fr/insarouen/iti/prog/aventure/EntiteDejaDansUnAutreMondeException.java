package fr.insarouen.iti.prog.aventure;

/**
 * Une exception levée lorsqu'une entité est déjà présente dans un autre monde.
 * Cette exception est une sous-classe de {@link MondeException}.
 */
public class EntiteDejaDansUnAutreMondeException extends MondeException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public EntiteDejaDansUnAutreMondeException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public EntiteDejaDansUnAutreMondeException(String message, Throwable cause) {
        super(message, cause);
    }
}