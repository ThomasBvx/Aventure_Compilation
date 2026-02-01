package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Une exception spécifique liée à la gestion des pièces dans l'application ITI Aventure.
 * Cette classe étend {@link ElementStructureException}.
 */
public class PieceException extends ElementStructureException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public PieceException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public PieceException(String message, Throwable cause) {
        super(message, cause);
    }
}