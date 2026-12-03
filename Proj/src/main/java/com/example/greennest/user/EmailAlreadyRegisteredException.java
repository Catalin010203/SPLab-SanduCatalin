package com.example.greennest.user;

public class EmailAlreadyRegisteredException extends RuntimeException {
    public EmailAlreadyRegisteredException() {
        super("Există deja un cont înregistrat cu această adresă de email.");
    }
}
