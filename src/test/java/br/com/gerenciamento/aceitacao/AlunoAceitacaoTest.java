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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = "spring.datasource.url=jdbc:hsqldb:mem:aceitacaoTest")
public class AlunoAceitacaoTest {

    @LocalServerPort
    private int porta;

    private WebDriver driver;
    private WebDriverWait espera;
    private String urlBase;

    @Before
    public void abrirNavegador() {
        this.driver = new ChromeDriver();
        this.espera = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        this.urlBase = "http://localhost:" + this.porta;
    }

    @After
    public void fecharNavegador() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    private boolean tabelaContemNome(String nome) {
        List<WebElement> celulas = this.driver.findElements(By.cssSelector("table tbody td"));
        return celulas.stream().anyMatch(celula -> celula.getText().equals(nome));
    }

    @Test
    public void cadastrarAlunoPeloFormularioEVerNaListagem() {
        String nome = "Aluno Selenium " + (System.currentTimeMillis() % 100000);

        // Formulário de cadastro
        this.driver.get(this.urlBase + "/inserirAlunos");
        this.driver.findElement(By.id("nome")).sendKeys(nome);
        new Select(this.driver.findElement(By.id("curso"))).selectByValue("INFORMATICA");

        // Gera a matrícula pelo botão da própria tela
        this.driver.findElement(By.xpath("//button[text()='Gerar']")).click();
        String matricula = this.driver.findElement(By.id("matricula")).getAttribute("value");
        Assert.assertFalse(matricula.isEmpty());

        new Select(this.driver.findElement(By.id("turno"))).selectByValue("NOTURNO");
        new Select(this.driver.findElement(By.id("status"))).selectByValue("ATIVO");
        this.driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        // Após salvar, o sistema redireciona para a listagem
        this.espera.until(ExpectedConditions.urlContains("/alunos-adicionados"));
        Assert.assertTrue(tabelaContemNome(nome));

        // Como foi cadastrado como ATIVO, deve aparecer também na lista de ativos
        this.driver.get(this.urlBase + "/alunos-ativos");
        Assert.assertTrue(tabelaContemNome(nome));
    }
}