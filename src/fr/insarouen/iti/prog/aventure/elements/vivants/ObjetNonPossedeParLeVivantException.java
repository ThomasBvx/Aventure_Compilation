package fr.insarouen.iti.prog.aventure.elements.vivants;

/**
 * Une exception levée lorsqu'un objet n'est pas possédé par un vivant.
 * Cette classe étend {@link VivantException}.
 */
public class ObjetNonPossedeParLeVivantException extends VivantException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public ObjetNonPossedeParLeVivantException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public ObjetNonPossedeParLeVivantException(String message, Throwable cause) {
        super(message, cause);
    }
}