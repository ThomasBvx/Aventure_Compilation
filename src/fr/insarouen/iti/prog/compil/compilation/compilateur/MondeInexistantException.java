package fr.insarouen.iti.prog.compil.compilation.compilateur;

public class MondeInexistantException extends ExceptionCompilation{
    
    public MondeInexistantException() {
        super();
    }

    public MondeInexistantException(String message) {
        super(message);
    }

    public MondeInexistantException(String message, Throwable cause) {
        super(message, cause);
    }
}
