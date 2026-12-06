package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AceitacaoSeleniumTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setup() {
        this.driver = new ChromeDriver();
        this.driver.manage().window().maximize();
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void testarCadastroUsuario() {
        String baseUrl = "http://localhost:" + port;
        driver.get(baseUrl + "/cadastro");

        driver.findElement(By.name("email")).sendKeys("selenium_user@email.com");
        driver.findElement(By.name("user")).sendKeys("seleniumUser");
        driver.findElement(By.name("senha")).sendKeys("senha123");

        driver.findElement(By.cssSelector("form[action='salvarUsuario'] button[type='submit']")).click();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/"));
        Assert.assertTrue(driver.getPageSource().contains("Login"));
    }

    @Test
    public void testarCadastroAluno() {
        String baseUrl = "http://localhost:" + port;
        driver.get(baseUrl + "/inserirAlunos");

        driver.findElement(By.name("nome")).sendKeys("Aluno Selenium");

        Select selectCurso = new Select(driver.findElement(By.name("curso")));
        selectCurso.selectByValue(Curso.ADMINISTRACAO.name());

        driver.findElement(By.id("matricula")).sendKeys("889900");

        Select selectTurno = new Select(driver.findElement(By.name("turno")));
        selectTurno.selectByValue(Turno.NOTURNO.name());

        Select selectStatus = new Select(driver.findElement(By.name("status")));
        selectStatus.selectByValue(Status.ATIVO.name());

        WebElement btnSalvar = driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSalvar);

        Assert.assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados"));
        Assert.assertTrue(driver.getPageSource().contains("Aluno Selenium"));
    }
}