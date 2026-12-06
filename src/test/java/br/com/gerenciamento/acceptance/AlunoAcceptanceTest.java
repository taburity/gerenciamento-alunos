package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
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
    private WebDriverWait wait;

    @Before
    public void init() {
        alunoRepository.deleteAll();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void free() {
        if (driver != null) {
            driver.quit();
        }
        alunoRepository.deleteAll();
    }

    @Test
    public void deveCadastrarAlunoPeloNavegadorEExibirNaListagem() {
        String baseUrl = "http://localhost:" + port;

        // Acessa o formulário de cadastro de aluno
        driver.get(baseUrl + "/inserirAlunos");
        driver.findElement(By.id("nome")).sendKeys("Manoel Gomes");
        new Select(driver.findElement(By.id("curso"))).selectByVisibleText("INFORMATICA");

        // Clica no botão "Gerar" para preencher a matrícula
        driver.findElement(By.xpath("//button[text()='Gerar']")).click();

        new Select(driver.findElement(By.id("turno"))).selectByVisibleText("NOTURNO");
        new Select(driver.findElement(By.id("status"))).selectByVisibleText("ATIVO");

        // Salva o formulário
        driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        // Aguarda redirecionar para a listagem de alunos e verifica se o aluno cadastrado aparece na tabela
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/alunos-adicionados"));
        String conteudoTabela = driver.findElement(By.tagName("tbody")).getText();
        Assert.assertTrue(conteudoTabela.contains("Manoel Gomes"));
    }
}