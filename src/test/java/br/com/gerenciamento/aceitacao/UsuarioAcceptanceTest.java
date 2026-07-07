package br.com.gerenciamento.aceitacao;

import java.time.Duration;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
// RANDOM_PORT sobe o servidor numa porta aleatória livre para não dar erro
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void testCadastroUsuarioAceitacao() {
        driver.get("http://localhost:" + port + "/cadastro");

        driver.findElement(By.name("email")).sendKeys("aceitacao@teste.com");
        driver.findElement(By.name("user")).sendKeys("user_aceitacao");
        driver.findElement(By.name("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Assert.assertEquals("http://localhost:" + port + "/", driver.getCurrentUrl());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}