package br.com.gerenciamento.aceitacao;

import org.junit.After;
import org.junit.Assert;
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

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SistemaAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private String baseUrl;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        this.driver = new ChromeDriver(options);
        this.baseUrl = "http://localhost:" + port;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void testFluxoCadastroELoginUsuario() {
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(6);
        String emailUnico = "u_" + timestamp + "@ufape.edu.br";
        String loginUnico = "usr_" + timestamp;

        driver.get(baseUrl + "/");
        
        WebElement linkCadastro = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Clique aqui para se cadastrar")));
        linkCadastro.click();

        WebElement inputEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        inputEmail.sendKeys(emailUnico);
        driver.findElement(By.id("user")).sendKeys(loginUnico);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        
        // Submete o formulário diretamente pelo elemento de input
        driver.findElement(By.id("senha")).submit();

        // Login
        WebElement inputLoginUser = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user")));
        inputLoginUser.sendKeys(loginUnico);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.id("senha")).submit();

        WebElement tituloHome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        Assert.assertTrue(tituloHome.getText().contains("Sistema de Gerenciamento de Alunos"));
    }

    @Test
    public void testFluxoCadastroAluno() {
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(6);
        String emailUnico = "a_" + timestamp + "@ufape.edu.br";
        String loginUnico = "aln_" + timestamp;

        // 1. Login Prévio
        driver.get(baseUrl + "/");
        WebElement linkCadastro = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Clique aqui para se cadastrar")));
        linkCadastro.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(emailUnico);
        driver.findElement(By.id("user")).sendKeys(loginUnico);
        driver.findElement(By.id("senha")).sendKeys("123456");
        driver.findElement(By.id("senha")).submit();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user"))).sendKeys(loginUnico);
        driver.findElement(By.id("senha")).sendKeys("123456");
        driver.findElement(By.id("senha")).submit();

        // 2. Cadastro do Aluno
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        driver.get(baseUrl + "/inserirAlunos");

        WebElement inputNome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nome")));
        inputNome.sendKeys("Aluno Selenium Extra");
        
        // Escreve a matrícula diretamente pulando o readonly via código nativo do Selenium
        WebElement inputMatricula = driver.findElement(By.id("matricula"));
        inputMatricula.sendKeys("ACA" + timestamp);

        // Submete o formulário do aluno de forma direta pelo campo de input
        inputMatricula.submit();

        // 3. Verifica se voltou para a listagem com sucesso
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("table")));
        String corpoDaPagina = driver.getPageSource();
        Assert.assertTrue(corpoDaPagina.contains("Aluno Selenium Extra"));
    }
}