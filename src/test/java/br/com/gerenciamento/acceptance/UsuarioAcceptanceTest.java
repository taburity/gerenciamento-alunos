package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private WebDriver driver;

    @Before
    public void configurar() {
        this.usuarioRepository.deleteAll();
        this.driver = SeleniumTestSupport.createChromeDriver();
    }

    @After
    public void finalizar() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void cadastrarEFazerLoginComSucesso() {
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));

        this.driver.get("http://localhost:" + this.port + "/cadastro");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("aceitacao@ufape.edu.br");
        this.driver.findElement(By.id("user")).sendKeys("userAceitacao");
        this.driver.findElement(By.id("senha")).sendKeys("senha123");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe("http://localhost:" + this.port + "/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user"))).sendKeys("userAceitacao");
        this.driver.findElement(By.id("senha")).sendKeys("senha123");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.texto-centro")));
        Assert.assertEquals("Sistema de Gerenciamento de Alunos", titulo.getText().trim());
        Assert.assertNotNull(this.usuarioRepository.findByEmail("aceitacao@ufape.edu.br"));
    }
}
