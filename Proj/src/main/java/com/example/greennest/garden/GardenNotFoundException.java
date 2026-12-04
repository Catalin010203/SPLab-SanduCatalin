package com.example.greennest.garden;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class GardenNotFoundException extends RuntimeException {
    public GardenNotFoundException() {
        super("Grădina solicitată nu a fost găsită.");
    }
}
