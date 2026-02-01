package fr.insarouen.iti.prog.compil.compilation.compilateur;

public class NombreParametreIncorrectException extends ExceptionCompilation{
    public NombreParametreIncorrectException() {
        super();
    }

    public NombreParametreIncorrectException(String message) {
        super(message);
    }

    public NombreParametreIncorrectException(String message, Throwable cause) {
        super(message, cause);
    }
}
