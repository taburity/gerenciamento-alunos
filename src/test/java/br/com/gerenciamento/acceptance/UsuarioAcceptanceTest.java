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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void abrirNavegador() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allowed-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarUsuarioEFazerLogin() {
        String base = "http://localhost:" + port;
        String usuario = "selenium" + System.currentTimeMillis() % 100000;
        String email = usuario + "@email.com";

        // Cadastro
        driver.get(base + "/cadastro");
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("user")).sendKeys(usuario);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Redireciona para a tela de login
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user")));
        Assert.assertTrue(driver.getPageSource().contains("Login"));

        // Login
        driver.findElement(By.id("user")).sendKeys(usuario);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Chegou na página inicial (view home/index)
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(text(),'CADASTRAR ALUNO') or contains(text(),'Cadastrar Aluno')]")));
        Assert.assertTrue(driver.getPageSource().contains("Sistema de Gerenciamento de Alunos"));
        Assert.assertFalse(driver.getPageSource().contains("Insira suas credenciais"));
    }
}
