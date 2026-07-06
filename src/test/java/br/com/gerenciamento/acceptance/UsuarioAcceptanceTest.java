package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
    private String baseUrl;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarELogarComSucesso() {
        String sufixo = String.valueOf(System.currentTimeMillis() % 100000);
        String email = "usuario" + sufixo + "@email.com";
        String username = "user" + sufixo;
        String senha = "123456";


        driver.get(baseUrl + "/cadastro");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("email")))
                .sendKeys(email);
        driver.findElement(By.id("user")).sendKeys(username);
        driver.findElement(By.id("senha")).sendKeys(senha);
        driver.findElement(By.cssSelector("button[type=submit]")).click();


        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user")));


        driver.findElement(By.id("user")).sendKeys(username);
        driver.findElement(By.id("senha")).sendKeys(senha);
        driver.findElement(By.cssSelector("button[type=submit]")).click();


        WebElement titulo = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("h1.texto-centro")));

        assertTrue(titulo.getText().contains("Sistema de Gerenciamento de Alunos"));
    }
}