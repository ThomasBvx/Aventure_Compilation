package fr.insarouen.iti.prog.compil.compilation.compilateur;

public class MauvaisTypeException extends ExceptionCompilation{
    public MauvaisTypeException() {
        super();
    }

    public MauvaisTypeException(String message) {
        super(message);
    }

    public MauvaisTypeException(String message, Throwable cause) {
        super(message, cause);
    }
}
