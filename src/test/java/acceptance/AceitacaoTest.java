package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AceitacaoTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    @Before
    public void iniciarNavegador() {
        baseUrl = "http://localhost:" + port;
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarUsuarioPeloNavegador() {

        driver.get(baseUrl + "/cadastro");

        String email = "teste" + System.currentTimeMillis() + "@email.com";

        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("user")).sendKeys("usuarioTeste");
        driver.findElement(By.id("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));

        assertTrue(driver.getCurrentUrl().equals(baseUrl + "/"));
    }

    @Test
    public void cadastrarAlunoPeloNavegador() {

        // Cria um usuário para realizar o login
        String email = "aluno" + System.currentTimeMillis() + "@email.com";
        String usuario = "user" + System.currentTimeMillis();

        // Cadastro do usuário
        driver.get(baseUrl + "/cadastro");

        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("user")).sendKeys(usuario);
        driver.findElement(By.id("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));

        // Realiza o login
        driver.findElement(By.id("user")).sendKeys(usuario);
        driver.findElement(By.id("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        System.out.println("APÓS LOGIN: " + driver.getCurrentUrl());

        // Acessa o formulário de cadastro de aluno
        driver.get(baseUrl + "/inserirAlunos");

        System.out.println("FORMULÁRIO: " + driver.getCurrentUrl());

        // Preenche os dados do aluno
        driver.findElement(By.id("nome"))
                .sendKeys("Aluno Teste Selenium");

        driver.findElement(By.id("matricula"))
                .sendKeys(String.valueOf(System.currentTimeMillis()));

        new Select(driver.findElement(By.id("curso")))
                .selectByValue("ADMINISTRACAO");

        new Select(driver.findElement(By.id("turno")))
                .selectByValue("NOTURNO");

        new Select(driver.findElement(By.id("status")))
                .selectByValue("ATIVO");

        // Envia o formulário de cadastro
        driver.findElement(By.cssSelector(
                "form[action='/InsertAlunos'] button[type='submit']"
        )).click();

        System.out.println("APÓS SALVAR: " + driver.getCurrentUrl());

        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));

        assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados"));
    }
}