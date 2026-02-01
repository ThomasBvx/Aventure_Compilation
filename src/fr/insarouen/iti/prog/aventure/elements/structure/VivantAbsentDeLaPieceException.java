package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Une exception levée lorsqu'un vivant est absent d'une pièce.
 * Cette classe étend {@link PieceException}.
 */
public class VivantAbsentDeLaPieceException extends PieceException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public VivantAbsentDeLaPieceException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public VivantAbsentDeLaPieceException(String message, Throwable cause) {
        super(message, cause);
    }
}