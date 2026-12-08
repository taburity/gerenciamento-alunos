package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

    private WebDriver driver;

    @Before
    public void configurar() {
        this.alunoRepository.deleteAll();
        this.driver = SeleniumTestSupport.createChromeDriver();
    }

    @After
    public void finalizar() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void cadastrarEListarAlunoNoNavegador() {
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));

        this.driver.get("http://localhost:" + this.port + "/inserirAlunos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nome"))).sendKeys("Joao Aceitacao");
        new Select(this.driver.findElement(By.id("curso"))).selectByValue("INFORMATICA");

        this.driver.findElement(By.cssSelector("button[onclick='GerarMatricula();']")).click();
        wait.until(d -> {
            String valor = d.findElement(By.id("matricula")).getAttribute("value");
            return valor != null && !valor.isEmpty();
        });
        String matriculaGerada = this.driver.findElement(By.id("matricula")).getAttribute("value");

        new Select(this.driver.findElement(By.id("turno"))).selectByValue("NOTURNO");
        new Select(this.driver.findElement(By.id("status"))).selectByValue("ATIVO");
        this.driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table tbody tr")));

        WebElement tabelaBody = this.driver.findElement(By.cssSelector("table tbody"));
        String textoTabela = tabelaBody.getText();
        Assert.assertTrue(textoTabela.contains("Joao Aceitacao"));
        Assert.assertTrue(textoTabela.contains("INFORMATICA"));
        Assert.assertTrue(textoTabela.contains(matriculaGerada));
        Assert.assertTrue(textoTabela.contains("ATIVO"));
        Assert.assertTrue(textoTabela.contains("NOTURNO"));
    }
}
