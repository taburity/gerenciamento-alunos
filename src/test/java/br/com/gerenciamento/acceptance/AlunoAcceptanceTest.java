package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void abrirNavegador() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allowed-origins=*");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarAlunoEVerNaLista() {
        String base = "http://localhost:" + port;
        String nome = "Aluno Selenium";

        driver.get(base + "/inserirAlunos");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nome")));
        driver.findElement(By.id("nome")).sendKeys(nome);
        new Select(driver.findElement(By.id("curso"))).selectByIndex(0);
        driver.findElement(By.id("matricula")).sendKeys("987654");
        new Select(driver.findElement(By.id("turno"))).selectByIndex(0);
        new Select(driver.findElement(By.id("status"))).selectByIndex(0);
        driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        // Redireciona para a listagem
        wait.until(ExpectedConditions.urlContains("alunos-adicionados"));
        Assert.assertTrue(driver.getPageSource().contains(nome));
        Assert.assertTrue(driver.getPageSource().contains("987654"));
    }
}
