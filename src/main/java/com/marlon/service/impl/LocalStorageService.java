package com.marlon.service.impl;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.UUID;

@Service
public class LocalStorageService {
    
    @Value("${app.upload.dir:uploads/images}")
    private String uploadDir;
    
    @Value("${app.upload.url-prefix:/uploads/images}")
    private String urlPrefix;
    

    public String uploadBase64Image(String base64Image) throws IOException {
        String imageData = base64Image;
        String mimeType = "image/jpeg"; 
        
        if (base64Image.contains(",")) {
            String[] parts = base64Image.split(",");
            imageData = parts[1];
            // Extraer mime type del prefijo (ej: data:image/png;base64)
            String prefix = parts[0];
            if (prefix.contains("image/")) {
                mimeType = prefix.split(":")[1].split(";")[0];
            }
        }
        
        // Decodificar Base64
        byte[] imageBytes = Base64.getDecoder().decode(imageData);

        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);
        
        String extension = getExtensionFromMimeType(mimeType);
        String fileName = UUID.randomUUID().toString() + extension;
        Path filePath = uploadPath.resolve(fileName);
        
        // Guardar archivo
        Files.write(filePath, imageBytes);
        
        // Retornar URL relativa
        return urlPrefix + "/" + fileName;
    }
    
    public String getImageUrl(String imagePath) {
        if (imagePath == null || imagePath.isEmpty()) {
            return null;
        }
        
        // Si ya es una URL completa, retornarla
        if (imagePath.startsWith("http://") || imagePath.startsWith("https://")) {
            return imagePath;
        }
        
        // Si es una ruta relativa, completarla
        if (!imagePath.startsWith(urlPrefix)) {
            return urlPrefix + "/" + imagePath;
        }
        
        return imagePath;
    }
    
    public void deleteImage(String imagePath) throws IOException {
        if (imagePath == null || imagePath.isEmpty()) {
            return;
        }
        
        // Extraer nombre de archivo de la URL
        String fileName = imagePath.substring(imagePath.lastIndexOf("/") + 1);
        Path filePath = Paths.get(uploadDir, fileName);
        
        if (Files.exists(filePath)) {
            Files.delete(filePath);
        }
    }
    
    private String getExtensionFromMimeType(String mimeType) {
        return switch (mimeType) {
            case "image/jpeg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/gif" -> ".gif";
            case "image/webp" -> ".webp";
            case "image/svg+xml" -> ".svg";
            default -> ".jpg";
        };
    }
}