package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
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
    public void setUp() {
        this.usuarioRepository.deleteAll();
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        this.driver = new EdgeDriver(options);
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(15));
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void deveCadastrarUsuarioEFazerLoginPeloNavegador() {
        String baseUrl = "http://localhost:" + this.port;
        this.driver.get(baseUrl + "/");

        WebElement linkCadastro = this.wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='cadastro']")));
        linkCadastro.click();

        WebElement campoEmail = this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        campoEmail.sendKeys("aceitacao.usuario@email.com");
        this.driver.findElement(By.name("user")).sendKeys("useraceitacao");
        this.driver.findElement(By.name("senha")).sendKeys("senha123");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        this.wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h2"), "Login"));
        WebElement campoUserLogin = this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("user")));
        campoUserLogin.sendKeys("useraceitacao");
        this.driver.findElement(By.name("senha")).sendKeys("senha123");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement tituloHome = this.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.texto-centro")));
        Assert.assertEquals("Sistema de Gerenciamento de Alunos", tituloHome.getText().trim());

        Usuario usuarioCadastrado = this.usuarioRepository.findByEmail("aceitacao.usuario@email.com");
        Assert.assertNotNull(usuarioCadastrado);
        Assert.assertEquals("useraceitacao", usuarioCadastrado.getUser());
    }
}
