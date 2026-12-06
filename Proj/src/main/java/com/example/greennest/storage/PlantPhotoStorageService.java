package com.example.greennest.storage;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class PlantPhotoStorageService {
    private static final long MAX_PHOTO_BYTES = 5L * 1024 * 1024;
    private final Path uploadDirectory;

    public PlantPhotoStorageService(
            @Value("${greennest.storage.plant-images-dir:uploads/plant-images}") String uploadDirectory) {
        this.uploadDirectory = Path.of(uploadDirectory).toAbsolutePath().normalize();
    }

    public String store(MultipartFile photo) {
        if (photo == null || photo.isEmpty()) return null;
        if (photo.getSize() > MAX_PHOTO_BYTES) {
            throw new InvalidPlantPhotoException("Fotografia trebuie să aibă cel mult 5 MB.");
        }
        try {
            byte[] content = photo.getBytes();
            String filename = UUID.randomUUID() + detectImageExtension(content);
            Files.createDirectories(uploadDirectory);
            Files.write(uploadDirectory.resolve(filename), content, StandardOpenOption.CREATE_NEW);
            return filename;
        } catch (InvalidPlantPhotoException exception) {
            throw exception;
        } catch (IOException exception) {
            throw new PlantPhotoStorageException("Fotografia nu a putut fi salvată.", exception);
        }
    }

    public Resource load(String filename) {
        Path path = resolve(filename);
        if (!Files.isRegularFile(path)) {
            throw new PlantPhotoStorageException("Fotografia nu a fost găsită.", new IOException(filename));
        }
        return new FileSystemResource(path);
    }

    public MediaType mediaType(String filename) {
        String lowerName = filename.toLowerCase();
        if (lowerName.endsWith(".png")) return MediaType.IMAGE_PNG;
        if (lowerName.endsWith(".webp")) return MediaType.parseMediaType("image/webp");
        return MediaType.IMAGE_JPEG;
    }

    public void delete(String filename) {
        if (filename == null || filename.isBlank()) return;
        try {
            Files.deleteIfExists(resolve(filename));
        } catch (IOException exception) {
            throw new PlantPhotoStorageException("Fotografia nu a putut fi ștearsă.", exception);
        }
    }

    private Path resolve(String filename) {
        Path path = uploadDirectory.resolve(filename).normalize();
        if (!path.getParent().equals(uploadDirectory)) {
            throw new InvalidPlantPhotoException("Numele fotografiei nu este valid.");
        }
        return path;
    }

    private String detectImageExtension(byte[] content) {
        if (content.length >= 8
                && content[0] == (byte) 0x89 && content[1] == 0x50
                && content[2] == 0x4E && content[3] == 0x47
                && content[4] == 0x0D && content[5] == 0x0A
                && content[6] == 0x1A && content[7] == 0x0A) return ".png";
        if (content.length >= 3
                && content[0] == (byte) 0xFF && content[1] == (byte) 0xD8
                && content[2] == (byte) 0xFF) return ".jpg";
        if (content.length >= 12
                && content[0] == 'R' && content[1] == 'I'
                && content[2] == 'F' && content[3] == 'F'
                && content[8] == 'W' && content[9] == 'E'
                && content[10] == 'B' && content[11] == 'P') return ".webp";
        throw new InvalidPlantPhotoException("Alege o fotografie JPG, PNG sau WEBP.");
    }
}
