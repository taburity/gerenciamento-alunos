package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAceitacaoTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private WebDriver driver;
    private WebDriverWait espera;

    @Before
    public void abrirNavegador() {
        limparTabela();
        driver = FabricaNavegador.abrir();
        driver.manage().window().maximize();
        espera = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
        limparTabela();
    }

    private void limparTabela() {
        jdbcTemplate.execute("DELETE FROM aluno");
        jdbcTemplate.execute("ALTER TABLE aluno ALTER COLUMN id RESTART WITH 1");
    }

    @Test
    public void cadastraUmAlunoPeloNavegadorEOExibeNaListagem() {
        String nome = "Aluno Aceitacao";

        driver.get("http://localhost:" + port + "/inserirAlunos");
        driver.findElement(By.id("nome")).sendKeys(nome);
        new Select(driver.findElement(By.id("curso"))).selectByValue("INFORMATICA");
        driver.findElement(By.xpath("//button[normalize-space()='Gerar']")).click();
        new Select(driver.findElement(By.id("turno"))).selectByValue("NOTURNO");
        new Select(driver.findElement(By.id("status"))).selectByValue("ATIVO");
        String matricula = driver.findElement(By.id("matricula")).getAttribute("value");
        driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();

        espera.until(ExpectedConditions.urlContains("/alunos-adicionados"));
        espera.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//td[normalize-space()='" + nome + "']")));

        List<Aluno> salvos = alunoRepository.findByNomeContainingIgnoreCase(nome);
        Assert.assertEquals(1, salvos.size());
        Assert.assertEquals(matricula, salvos.get(0).getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, salvos.get(0).getCurso());
        Assert.assertEquals(Turno.NOTURNO, salvos.get(0).getTurno());
        Assert.assertEquals(Status.ATIVO, salvos.get(0).getStatus());
    }
}
