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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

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
    public void cadastrarAlunoPeloNavegador() {

        String nome = "Aluno Selenium";
        String matricula = "MAT" + System.nanoTime();

        driver.get("http://localhost:" + port + "/inserirAlunos");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("nome")
        ));

        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("matricula")).sendKeys(matricula);

        new Select(driver.findElement(By.id("curso")))
                .selectByValue("ADMINISTRACAO");

        new Select(driver.findElement(By.id("turno")))
                .selectByValue("MATUTINO");

        new Select(driver.findElement(By.id("status")))
                .selectByValue("ATIVO");

        driver.findElement(
            By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")
        ).click();

        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));

        String pagina = driver.findElement(By.tagName("body")).getText();

        assertTrue(pagina.contains(nome));
        assertTrue(pagina.contains(matricula));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
