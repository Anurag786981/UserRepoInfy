package org.example.dto.Exception;

public class InvalidCriteria extends RuntimeException{

    public InvalidCriteria(){
        super("Invalid Input");
    }
    public InvalidCriteria(String message){
        super(message);
    }
}
