package br.com.gerenciamento.acceptance;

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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.File;
import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class AlunoAcceptanceTest {

    private WebDriver driver;

    @Before
    public void init() {
        ChromeOptions options = new ChromeOptions();
        String bravePath = new File("/usr/bin/brave").exists()
                ? "/usr/bin/brave"
                : "/usr/bin/brave-browser";
        options.setBinary(bravePath);

        this.driver = new ChromeDriver(options);
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @After
    public void after() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void cadastrarAlunoPeloNavegador() {
        String nomeAluno = "João da Silva Pereira";
        String matricula = "12345678";
        this.driver.get("http://localhost:8080/inserirAlunos");
        this.driver.findElement(By.name("nome")).sendKeys(nomeAluno);

        Select selectCurso = new Select(this.driver.findElement(By.name("curso")));
        selectCurso.selectByValue("ADMINISTRACAO");
        this.driver.findElement(By.name("matricula")).sendKeys(matricula);
        Select selectTurno = new Select(this.driver.findElement(By.name("turno")));
        selectTurno.selectByValue("NOTURNO");
        Select selectStatus = new Select(this.driver.findElement(By.name("status")));
        selectStatus.selectByValue("ATIVO");
        this.driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));

        Assert.assertTrue(this.driver.getCurrentUrl().contains("/alunos-adicionados"));
        String paginaListagem = this.driver.getPageSource();
        Assert.assertTrue(paginaListagem.contains(nomeAluno));
        Assert.assertTrue(paginaListagem.contains(matricula));
    }
}