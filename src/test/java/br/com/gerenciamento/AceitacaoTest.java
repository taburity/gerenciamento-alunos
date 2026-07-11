package br.com.gerenciamento;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AceitacaoTest {

    private WebDriver driver;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void deveRealizarLoginComSucesso() {
        driver.get(BASE_URL + "/");

        WebElement usuarioField = driver.findElement(By.name("user"));
        WebElement senhaField = driver.findElement(By.name("senha"));
        WebElement botaoLogin = driver.findElement(By.cssSelector("button[type='submit']"));

        usuarioField.sendKeys("admin");
        senhaField.sendKeys("admin");
        botaoLogin.click();

        assertTrue(driver.getCurrentUrl().contains("/index") || driver.getTitle().contains("Sistema de Gerenciamento de Alunos"));
    }

    @Test
    void deveCadastrarNovoAlunoPeloFormulario() {
        driver.get(BASE_URL + "/");

        WebElement usuarioField = driver.findElement(By.name("user"));
        WebElement senhaField = driver.findElement(By.name("senha"));
        WebElement botaoLogin = driver.findElement(By.cssSelector("button[type='submit']"));
        usuarioField.sendKeys("admin");
        senhaField.sendKeys("admin");
        botaoLogin.click();

        WebElement cadastrarAlunoLink = driver.findElement(By.cssSelector("a.btn-index[href*='inserirAlunos']"));
        cadastrarAlunoLink.click();

        WebElement nomeField = driver.findElement(By.name("nome"));
        WebElement matriculaField = driver.findElement(By.name("matricula"));
        WebElement cursoField = driver.findElement(By.name("curso"));
        WebElement turnoField = driver.findElement(By.name("turno"));
        WebElement statusField = driver.findElement(By.name("status"));
        WebElement salvarButton = driver.findElement(By.cssSelector("button[type='submit']"));

        nomeField.sendKeys("Aluno Selenium");
        matriculaField.clear();
        matriculaField.sendKeys("999999");
        cursoField.sendKeys("ADMINISTRACAO");
        turnoField.sendKeys("DIURNO");
        statusField.sendKeys("ATIVO");
        salvarButton.click();

        assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados") || driver.getTitle().contains("Sistema de Gerenciamento de Alunos"));
    }
}
