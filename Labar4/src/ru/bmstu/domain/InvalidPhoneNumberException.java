package ru.bmstu.domain;

public class InvalidPhoneNumberException extends Exception {
    public InvalidPhoneNumberException(String message){
        super(message);
    }
}
