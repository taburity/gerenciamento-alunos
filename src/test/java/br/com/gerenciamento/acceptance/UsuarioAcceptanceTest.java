package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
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
    private String baseUrl;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void realizarCadastroELogin() throws InterruptedException {
        driver.get(baseUrl + "/");

        WebElement linkCadastro = driver.findElement(By.xpath("//a[contains(text(),'Clique aqui para se cadastrar')]"));
        linkCadastro.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/cadastro"));

        driver.findElement(By.name("email")).sendKeys("selenium@teste.com");
        driver.findElement(By.name("user")).sendKeys("seleniumUser");
        driver.findElement(By.name("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button.btn-primary")).click();

        driver.findElement(By.name("user")).sendKeys("seleniumUser");
        driver.findElement(By.name("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button.btn-primary")).click();

        WebElement titulo = driver.findElement(By.className("texto-centro"));
        Assert.assertTrue(titulo.getText().contains("Sistema de Gerenciamento de Alunos"));
    }
}