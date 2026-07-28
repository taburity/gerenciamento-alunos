package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsuarioAcceptanceTest {

    private WebDriver driver;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void deveCadastrarUsuarioComSucesso() {
        driver.get("http://localhost:8080/usuarios");

        driver.findElement(By.name("nome")).sendKeys("Bruno");
        driver.findElement(By.name("email")).sendKeys("bruno@email.com");

        driver.findElement(By.tagName("form")).submit();

        WebElement mensagem = driver.findElement(By.tagName("body"));
        Assertions.assertTrue(mensagem.getText().contains("Usuário cadastrado"));
    }
}