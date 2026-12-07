package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setUp() {
        this.driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void cadastrarEFazerLoginUsuario() {
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));

        this.driver.get("http://localhost:" + this.port + "/");

        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Clique aqui para se cadastrar"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("erik@email.com");
        this.driver.findElement(By.id("user")).sendKeys("erikteste");
        this.driver.findElement(By.id("senha")).sendKeys("123456");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.textToBe(By.tagName("h2"), "Login"));
        this.driver.findElement(By.id("user")).sendKeys("erikteste");
        this.driver.findElement(By.id("senha")).sendKeys("123456");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        Assert.assertEquals("Sistema de Gerenciamento de Alunos", titulo.getText());
    }
}