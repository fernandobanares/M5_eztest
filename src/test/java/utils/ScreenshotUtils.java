package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {
    
    private static final String SCREENSHOTS_DIR = "screenshots";
    
    public static void takeScreenshot(WebDriver driver, String testName, String step) {
        try {
            // Crear directorio si no existe
            Files.createDirectories(Paths.get(SCREENSHOTS_DIR));
            
            // Generar nombre del archivo con timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String fileName = String.format("%s_%s_%s.png", testName, step, timestamp);
            String filePath = SCREENSHOTS_DIR + File.separator + fileName;
            
            // Tomar captura
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = screenshot.getScreenshotAs(OutputType.BYTES);
            
            // Guardar archivo
            Files.write(Paths.get(filePath), screenshotBytes);
            
            System.out.println("[SCREENSHOT] Captura guardada: " + filePath);
            
        } catch (IOException e) {
            System.out.println("[ERROR] No se pudo tomar la captura: " + e.getMessage());
        }
    }
    
    public static void takeScreenshot(WebDriver driver, String fileName) {
        takeScreenshot(driver, "test", fileName);
    }
}