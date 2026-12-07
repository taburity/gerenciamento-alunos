
package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void configurarNavegador() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void cadastrarUsuarioPeloNavegador() {

        String email = "selenium" + System.nanoTime() + "@teste.com";
        String usuario = "u" + System.nanoTime();
        String senha = "senha123";

        driver.get("http://localhost:" + port + "/cadastro");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("email")
        ));

        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("user")).sendKeys(usuario);
        driver.findElement(By.id("senha")).sendKeys(senha);

        driver.findElement(
            By.cssSelector("form[action='salvarUsuario'] button[type='submit']")
        ).click();

        wait.until(ExpectedConditions.urlToBe(
                "http://localhost:" + port + "/"
        ));

        String pagina = driver.findElement(By.tagName("body")).getText();

        assertTrue(pagina.contains("Login"));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}