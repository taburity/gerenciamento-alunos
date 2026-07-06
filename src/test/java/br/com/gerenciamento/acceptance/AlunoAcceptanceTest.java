package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarAlunoEVerificarNaListagem() {
        String sufixo = String.valueOf(System.currentTimeMillis() % 100000);
        String nomeAluno = "Aluno Teste " + sufixo;

        driver.get(baseUrl + "/inserirAlunos");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nome")))
                .sendKeys(nomeAluno);

        new Select(driver.findElement(By.id("curso"))).selectByVisibleText("ADMINISTRACAO");
        driver.findElement(By.id("matricula")).sendKeys("MAT" + sufixo);
        new Select(driver.findElement(By.id("turno"))).selectByVisibleText("NOTURNO");
        new Select(driver.findElement(By.id("status"))).selectByVisibleText("ATIVO");

        driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type=submit]")).click();


        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));

        boolean encontrado = driver.findElements(By.tagName("td")).stream()
                .anyMatch(td -> td.getText().equals(nomeAluno));

        assertTrue("O aluno cadastrado deveria aparecer na listagem", encontrado);
    }
}