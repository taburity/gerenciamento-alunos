
package br.com.gerenciamento.acceptance;

import java.time.Duration;
import java.util.UUID;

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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    @Before
    public void configurar() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        baseUrl = "http://localhost:" + port;
    }

    @After
    public void finalizar() {

        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarUsuarioERealizarLogin() {

        String identificador = UUID.randomUUID()
            .toString().substring(0, 8);

        String usuario = "teste" + identificador;
        String email = usuario + "@email.com";
        String senha = "senha123";

        // 1. Acessar a página de login

        driver.get(baseUrl + "/");

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("user")
            )
        );

        // 2. Acessar a página de cadastro

        driver.findElement(
            By.linkText("Clique aqui para se cadastrar")
        ).click();

        wait.until(
            ExpectedConditions.urlContains("/cadastro")
        );

        // 3. Preencher o formulário

        driver.findElement(By.id("email"))
            .sendKeys(email);

        driver.findElement(By.id("user"))
            .sendKeys(usuario);

        driver.findElement(By.id("senha"))
            .sendKeys(senha);

        // 4. Enviar o formulário

        driver.findElement(
            By.cssSelector("button[type='submit']")
        ).click();

        // 5. Verificar o retorno à página de login

        wait.until(
            ExpectedConditions.urlToBe(baseUrl + "/")
        );

        Assert.assertEquals(
            baseUrl + "/", driver.getCurrentUrl()
        );

        // 6. Realizar a autenticação

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("user")
            )
        ).sendKeys(usuario);

        driver.findElement(By.id("senha"))
            .sendKeys(senha);

        driver.findElement(
            By.cssSelector("button[type='submit']")
        ).click();

        // 7. Verificar o acesso à página principal

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.linkText("CADASTRAR ALUNO")
            )
        );

        Assert.assertTrue(
            driver.findElement(
                By.linkText("CADASTRAR ALUNO")
            ).isDisplayed()
        );

        Assert.assertEquals(
            "Sistema de Gerenciamento de Alunos",
            driver.findElement(By.tagName("h1")).getText()
        );
    }
}

