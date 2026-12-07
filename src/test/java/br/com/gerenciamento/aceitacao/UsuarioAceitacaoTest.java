package br.com.gerenciamento.aceitacao;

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
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = "spring.datasource.url=jdbc:hsqldb:mem:aceitacaoTest")
public class UsuarioAceitacaoTest {

    @LocalServerPort
    private int porta;

    private WebDriver driver;
    private WebDriverWait espera;
    private String urlBase;

    @Before
    public void abrirNavegador() {
        this.driver = new ChromeDriver();
        this.espera = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        this.urlBase = "http://localhost:" + this.porta;
    }

    @After
    public void fecharNavegador() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void usuarioSeCadastraEFazLoginNoSistema() {
        long sufixo = System.currentTimeMillis() % 100000;
        String username = "user" + sufixo;
        String email = "user" + sufixo + "@email.com";
        String senha = "senha123";

        // Cadastro
        this.driver.get(this.urlBase + "/cadastro");
        this.driver.findElement(By.id("email")).sendKeys(email);
        this.driver.findElement(By.id("user")).sendKeys(username);
        this.driver.findElement(By.id("senha")).sendKeys(senha);
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Após cadastrar, o sistema redireciona para a tela de login
        this.espera.until(ExpectedConditions.urlToBe(this.urlBase + "/"));
        Assert.assertEquals("Login", this.driver.findElement(By.tagName("h2")).getText());

        // Login com o usuário recém-cadastrado
        this.driver.findElement(By.id("user")).sendKeys(username);
        this.driver.findElement(By.id("senha")).sendKeys(senha);
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Deve chegar à página inicial do sistema
        String titulo = this.espera.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
        Assert.assertEquals("Sistema de Gerenciamento de Alunos", titulo);
    }
}