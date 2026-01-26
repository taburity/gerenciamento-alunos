package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlunoAcceptanceTest {

    private WebDriver driver;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void deveAbrirFormularioDeAluno() throws InterruptedException {
        driver.get("http://localhost:8080/inserirAlunos");
        Thread.sleep(2000);
        driver.findElement(By.name("nome"));
        driver.findElement(By.name("matricula"));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
