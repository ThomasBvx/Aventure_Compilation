package fr.insarouen.iti.prog.compil.compilation.compilateur;

public class ExceptionCompilation extends Exception{

    public ExceptionCompilation() {
        super();
    }

    public ExceptionCompilation(String message) {
        super(message);
    }

    public ExceptionCompilation(String message, Throwable cause) {
        super(message, cause);
    }
}
