package fr.insarouen.iti.prog.compil.compilation.compilateur;

public class IdentifiantInconnuException extends ExceptionCompilation{
    public IdentifiantInconnuException() {
        super();
    }

    public IdentifiantInconnuException(String message) {
        super(message);
    }

    public IdentifiantInconnuException(String message, Throwable cause) {
        super(message, cause);
    }
}
