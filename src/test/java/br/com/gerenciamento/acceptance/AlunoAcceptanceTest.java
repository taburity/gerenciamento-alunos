package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlunoAcceptanceTest {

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
    void deveCadastrarAlunoComSucesso() {
        driver.get("http://localhost:8080/alunos");

        driver.findElement(By.name("nome")).sendKeys("Didi");
        driver.findElement(By.name("matricula")).sendKeys("12345");

        driver.findElement(By.tagName("form")).submit();

        WebElement mensagem = driver.findElement(By.tagName("body"));
        Assertions.assertTrue(mensagem.getText().contains("Aluno cadastrado"));
    }
}