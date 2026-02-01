package fr.insarouen.iti.prog.aventure.elements.objets;

/**
 * Une exception levée lorsqu'un objet ne peut pas être déplacé.
 * Cette classe étend {@link ObjetException}.
 */
public class ObjetNonDeplacableException extends ObjetException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public ObjetNonDeplacableException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public ObjetNonDeplacableException(String message, Throwable cause) {
        super(message, cause);
    }
}