package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Une exception spécifique liée à la gestion des portes dans l'application ITI Aventure.
 * Cette classe étend {@link ElementStructureException}.
 */
public class PorteFermeException extends ElementStructureException {

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     */
    public PorteFermeException(String message) {
        super(message);
    }

    /**
     * Construit une nouvelle exception avec le message d'erreur spécifié et la cause sous-jacente.
     *
     * @param message Le message d'erreur décrivant la raison de l'exception.
     * @param cause La cause sous-jacente de l'exception (une autre exception).
     */
    public PorteFermeException(String message, Throwable cause) {
        super(message, cause);
    }
}