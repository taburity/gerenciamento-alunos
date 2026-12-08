package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        this.alunoRepository.deleteAll();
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
    public void deveCadastrarEListarAlunoPeloNavegador() {
        String baseUrl = "http://localhost:" + this.port;
        this.driver.get(baseUrl + "/index");

        WebElement linkCadastrarAluno = this.wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='inserirAlunos']")));
        linkCadastrarAluno.click();

        WebElement campoNome = this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("nome")));
        campoNome.sendKeys("Mariana Aceitacao");

        new Select(this.driver.findElement(By.name("curso"))).selectByValue("INFORMATICA");

        this.driver.findElement(By.cssSelector("button[onclick*='GerarMatricula']")).click();
        this.wait.until(d -> {
            String valor = d.findElement(By.id("matricula")).getAttribute("value");
            return valor != null && !valor.trim().isEmpty();
        });
        String matriculaGerada = this.driver.findElement(By.id("matricula")).getAttribute("value");

        new Select(this.driver.findElement(By.name("turno"))).selectByValue("MATUTINO");
        new Select(this.driver.findElement(By.name("status"))).selectByValue("ATIVO");

        this.driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        this.wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));
        WebElement corpoTabela = this.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table tbody")));
        String textoTabela = corpoTabela.getText();

        Assert.assertTrue(textoTabela.contains("Mariana Aceitacao"));
        Assert.assertTrue(textoTabela.contains("INFORMATICA"));
        Assert.assertTrue(textoTabela.contains(matriculaGerada));
        Assert.assertTrue(textoTabela.contains("ATIVO"));
        Assert.assertTrue(textoTabela.contains("MATUTINO"));

        List<Aluno> alunos = this.alunoRepository.findAll();
        Assert.assertEquals(1, alunos.size());
        Assert.assertEquals("Mariana Aceitacao", alunos.get(0).getNome());
        Assert.assertEquals(matriculaGerada, alunos.get(0).getMatricula());
    }
}
