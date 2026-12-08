
package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAceitacaoTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void configurarNavegador() {
        driver = new ChromeDriver();
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarAlunoPeloNavegador() {

        String nome = "Aluno Selenium " + System.currentTimeMillis();

        driver.get("http://localhost:" + port + "/inserirAlunos");

        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("matricula")).sendKeys(
            String.valueOf(System.currentTimeMillis())
        );

        driver.findElement(By.xpath("//button[text()='Salvar']")).click();

        assertTrue(
            driver.getCurrentUrl().contains("/alunos-adicionados")
        );
    }

    @Test
    public void listarAlunosPeloNavegador() {

        String nome = "Aluno Lista " + System.currentTimeMillis();

        driver.get("http://localhost:" + port + "/inserirAlunos");

        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("matricula")).sendKeys(
            String.valueOf(System.currentTimeMillis())
        );

        driver.findElement(By.xpath("//button[text()='Salvar']")).click();

        driver.get("http://localhost:" + port + "/alunos-adicionados");

        String pagina = driver.findElement(By.tagName("body")).getText();

        assertTrue(pagina.contains(nome));
    }
}
