package br.com.gerenciamento.aceptance;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.Select;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class SistemaAcceptanceTest {

    @LocalServerPort
    private int porta;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private WebDriver driver;
    private String urlBase;

    @Before
    public void iniciar() throws Exception {

        FirefoxOptions options = new FirefoxOptions();


        // options.addArguments("-headless");

        driver = new FirefoxDriver(options);

        urlBase = "http://localhost:" + porta;

        criarUsuarioParaLogin();
    }

    @After
    public void finalizar() {
        if (driver != null) {
            driver.quit();
        }
    }

    /*
     * 1 - A página inicial deve exibir o formulário de login.
     */
    @Test
    public void deveAbrirPaginaDeLogin() {

        driver.get(urlBase + "/");

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("/")
        );

        Assert.assertTrue(
                driver.findElement(By.name("user")).isDisplayed()
        );

        Assert.assertTrue(
                driver.findElement(By.name("senha")).isDisplayed()
        );
    }

    /*
     * 2 - Credenciais inválidas não devem levar à página index.
     */
    @Test
    public void loginInvalidoNaoDeveAbrirIndex() {

        driver.get(urlBase + "/");

        driver.findElement(By.name("user"))
                .sendKeys("usuarioInvalido");

        driver.findElement(By.name("senha"))
                .sendKeys("senhaErrada");

        enviarFormulario();

        Assert.assertFalse(
                driver.getCurrentUrl().endsWith("/index")
        );
    }

    /*
     * 3 - Usuário válido deve conseguir realizar login.
     */
    @Test
    public void usuarioValidoDeveRealizarLogin() {

        driver.get(urlBase + "/");

        driver.findElement(By.name("user"))
                .sendKeys("usuarioTeste");

        driver.findElement(By.name("senha"))
                .sendKeys("123456");

        enviarFormulario();

        Assert.assertTrue(
                driver.getPageSource().contains("Gerenciamento")
                        || driver.getCurrentUrl().contains("/index")
        );
    }

    /*
     * 4 - Usuário deve conseguir cadastrar um aluno pela interface.
     */
    @Test
    public void deveCadastrarAlunoPelaInterface() {

        driver.get(urlBase + "/inserirAlunos");

        driver.findElement(By.name("nome"))
                .sendKeys("Aluno Selenium");

        driver.findElement(By.name("matricula"))
                .sendKeys("998877");

        new Select(driver.findElement(By.name("curso")))
                .selectByValue("ADMINISTRACAO");

        new Select(driver.findElement(By.name("status")))
                .selectByValue("ATIVO");

        new Select(driver.findElement(By.name("turno")))
                .selectByValue("NOTURNO");

        driver.findElement(
                By.cssSelector(
                        "form[action$='InsertAlunos'] button[type='submit'], " +
                        "form[action$='InsertAlunos'] input[type='submit']"
                )
        ).click();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.urlContains("/alunos-adicionados")
        );

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("/alunos-adicionados")
        );
    }

    private void enviarFormulario() {

        WebElement botao = driver.findElement(
                By.cssSelector(
                        "button[type='submit'], input[type='submit']"
                )
        );

        botao.click();
    }

    private void criarUsuarioParaLogin() throws Exception {

        Usuario usuario = new Usuario();

        usuario.setEmail("selenium@email.com");
        usuario.setUser("usuarioTeste");
        usuario.setSenha("123456");

        try {
            serviceUsuario.salvarUsuario(usuario);
        } catch (Exception ignored) {
            // O usuário pode já existir caso o banco não seja recriado.
        }
    }
}