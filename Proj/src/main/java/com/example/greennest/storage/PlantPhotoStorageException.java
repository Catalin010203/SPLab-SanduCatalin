package com.example.greennest.storage;

import java.io.IOException;

public class PlantPhotoStorageException extends RuntimeException {
    public PlantPhotoStorageException(String message, IOException cause) { super(message, cause); }
}
