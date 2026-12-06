package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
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
    private WebDriverWait wait;

    @Before
    public void init() {
        usuarioRepository.deleteAll();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void free() {
        if (driver != null) {
            driver.quit();
        }
        usuarioRepository.deleteAll();
    }

    @Test
    public void deveCadastrarUsuarioEFazerLoginPeloNavegador() {
        String baseUrl = "http://localhost:" + port;

        // Acessa a página de cadastro e cria o usuário
        driver.get(baseUrl + "/cadastro");
        driver.findElement(By.id("email")).sendKeys("ronaldinho.silva@gmail.com");
        driver.findElement(By.id("user")).sendKeys("Ronaldinho");
        driver.findElement(By.id("senha")).sendKeys("senhaSuperRonaldinho");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Aguarda redirecionar para a tela de login ("/")
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));

        // Preenche o login e envia
        driver.findElement(By.id("user")).sendKeys("Ronaldinho");
        driver.findElement(By.id("senha")).sendKeys("senhaSuperRonaldinho");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Valida que entrou na página inicial
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        String tituloHome = driver.findElement(By.tagName("h1")).getText();
        Assert.assertTrue(tituloHome.contains("Sistema de Gerenciamento de Alunos"));
    }
}