package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ScreenshotUtils;
import java.time.Duration;

public class StepsLogin {
    
    private WebDriver driver = Hooks.driver;
    private WebDriverWait wait;
    private String currentScenario = "";
    
    @Given("el usuario está en la página de login de SauceDemo")
    public void usuarioEnPaginaLoginSauceDemo() {
        System.out.println("Navegando a la página de login de SauceDemo...");
        
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Verificar que estamos en la página correcta
        WebElement loginLogo = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.className("login_logo"))
        );
        
        // Captura: Página de login cargada
        ScreenshotUtils.takeScreenshot(driver, "login_test", "02_pagina_login_cargada");
        
        System.out.println("Usuario en página de login de SauceDemo");
    }
    
    @When("ingresa usuario {string} y contraseña {string}")
    public void ingresarCredenciales(String usuario, String password) {
        System.out.println("Ingresando credenciales: " + usuario + " / " + password);
        currentScenario = usuario.equals("standard_user") ? "login_exitoso" : "login_fallido";
        
        try {
            // Localizar y llenar campo usuario
            WebElement campoUsuario = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("user-name"))
            );
            campoUsuario.clear();
            campoUsuario.sendKeys(usuario);
            
            // Localizar y llenar campo contraseña
            WebElement campoPassword = driver.findElement(By.id("password"));
            campoPassword.clear();
            campoPassword.sendKeys(password);
            
            // Captura: Credenciales ingresadas
            ScreenshotUtils.takeScreenshot(driver, currentScenario, "03_credenciales_ingresadas");
            
            // Hacer clic en botón login
            WebElement botonLogin = driver.findElement(By.id("login-button"));
            botonLogin.click();
            
            // Pequeña pausa para que se procese el login
            Thread.sleep(2000);
            
            System.out.println("Credenciales ingresadas y enviadas");
            
        } catch (Exception e) {
            System.out.println("Error al ingresar credenciales: " + e.getMessage());
        }
    }
    
    @Then("se muestra la página de productos")
    public void verificarPaginaProductos() {
        System.out.println("Verificando página de productos...");
        
        try {
            // Verificar que estamos en la página de productos
            WebElement inventoryContainer = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("inventory_container"))
            );
            
            if (inventoryContainer.isDisplayed()) {
                // Captura: Página de productos exitosa
                ScreenshotUtils.takeScreenshot(driver, currentScenario, "04_pagina_productos_exitosa");
                System.out.println("Página de productos mostrada correctamente");
            }
            
        } catch (Exception e) {
            System.out.println("No se pudo verificar la página de productos: " + e.getMessage());
        }
    }
    
    @And("aparece el título {string}")
    public void verificarTitulo(String tituloEsperado) {
        System.out.println("Verificando título: " + tituloEsperado);
        
        try {
            WebElement titulo = driver.findElement(By.className("title"));
            String textoTitulo = titulo.getText();
            
            if (textoTitulo.equals(tituloEsperado)) {
                // Captura: Título verificado
                ScreenshotUtils.takeScreenshot(driver, currentScenario, "05_titulo_verificado");
                System.out.println("Título encontrado: " + textoTitulo);
            } else {
                System.out.println("Título no coincide. Esperado: " + tituloEsperado + ", Encontrado: " + textoTitulo);
            }
            
        } catch (Exception e) {
            System.out.println("Título no encontrado: " + e.getMessage());
        }
    }
    
    @Then("se muestra un mensaje de error")
    public void verificarMensajeError() {
        System.out.println("Verificando mensaje de error...");
        
        try {
            WebElement mensajeError = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("[data-test='error']"))
            );
            
            if (mensajeError.isDisplayed()) {
                // Captura: Mensaje de error mostrado
                ScreenshotUtils.takeScreenshot(driver, currentScenario, "04_mensaje_error_mostrado");
                System.out.println("Mensaje de error mostrado: " + mensajeError.getText());
            }
            
        } catch (Exception e) {
            System.out.println("No se encontró mensaje de error: " + e.getMessage());
        }
    }
    
    @And("el usuario permanece en la página de login")
    public void verificarPermanenciaEnLogin() {
        System.out.println("Verificando que el usuario permanece en login...");
        
        try {
            String urlActual = driver.getCurrentUrl();
            WebElement loginLogo = driver.findElement(By.className("login_logo"));
            
            if (urlActual.contains("saucedemo.com") && loginLogo.isDisplayed()) {
                // Captura: Usuario permanece en login
                ScreenshotUtils.takeScreenshot(driver, currentScenario, "05_permanece_en_login");
                System.out.println("Usuario permanece en página de login");
            } else {
                System.out.println("Usuario no está en página de login");
            }
        } catch (Exception e) {
            System.out.println("Error verificando permanencia en login: " + e.getMessage());
        }
    }
}


