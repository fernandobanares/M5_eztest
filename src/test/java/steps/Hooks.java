package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.ScreenshotUtils;

public class Hooks {
    
    public static WebDriver driver;
    
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("[HOOK] Iniciando navegador para: " + scenario.getName());
        
        // Configuración de ChromeOptions
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        
        // Inicializar WebDriver
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        
        System.out.println("[HOOK] Navegador iniciado correctamente");
        
        // Captura inicial - navegador abierto
        ScreenshotUtils.takeScreenshot(driver, scenario.getName().replaceAll(" ", "_"), "01_navegador_iniciado");
    }
    
    @After
    public void tearDown(Scenario scenario) {
        System.out.println("[HOOK] Cerrando navegador para: " + scenario.getName());
        
        if (driver != null) {
            // Captura final antes de cerrar
            ScreenshotUtils.takeScreenshot(driver, scenario.getName().replaceAll(" ", "_"), "99_antes_de_cerrar");
            
            // Pequeña pausa para que se vea la captura
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            driver.quit();
            System.out.println("[HOOK] Navegador cerrado correctamente");
        }
    }
}

