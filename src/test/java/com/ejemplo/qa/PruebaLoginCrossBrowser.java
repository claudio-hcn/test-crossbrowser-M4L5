package com.ejemplo.qa;

import org.testng.annotations.Test;
import org.testng.annotations.Parameters;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class PruebaLoginCrossBrowser {

    @Test
    @Parameters("browser")
    public void loginTest(String browser) {
        WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--headless");
            driver = new FirefoxDriver(options);
        }

        try {
            driver.get("https://the-internet.herokuapp.com/login");

            driver.findElement(By.id("username")).sendKeys("tomsmith");
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button.radius")).click();

            String mensaje = driver.findElement(By.id("flash")).getText();
            assertTrue(mensaje.contains("You logged into a secure area!"), "Login fallido en " + browser);

            System.out.println("✅ Login exitoso en: " + browser);
        } catch (Exception e) {
            System.out.println("Error en " + browser + ": " + e.getMessage());
            fail("Falló el flujo en " + browser);
        } finally {
            driver.quit();
        }
    }
}



