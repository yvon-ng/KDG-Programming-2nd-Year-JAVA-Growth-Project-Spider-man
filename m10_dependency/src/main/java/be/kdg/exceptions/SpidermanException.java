package be.kdg.exceptions;

import java.io.UncheckedIOException;

//Maak een aparte klasse SpideremanException (Unchecked Exception)
public class SpidermanException extends RuntimeException {

    //Voorzie 5 constructors, naar analogie met de superklasse.
    public SpidermanException(){
        super();
    }

    public SpidermanException(String message){
        super(message);
    }

    public SpidermanException(Throwable throwable){
        super(throwable);
    }

    public SpidermanException(String message, Throwable throwable){
        super(message, throwable);
    }

    public SpidermanException(String message, Throwable throwable, boolean enableSuppression, boolean writableStackTrace){
        super(message, throwable, enableSuppression, writableStackTrace);
    }
}
