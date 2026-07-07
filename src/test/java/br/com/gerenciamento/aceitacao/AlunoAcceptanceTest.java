package br.com.gerenciamento.aceitacao;

import java.time.Duration;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void testInserirAlunoAceitacao() throws InterruptedException {
        driver.get("http://localhost:" + port + "/cadastro");
        driver.findElement(By.name("email")).sendKeys("admin_teste@gmail.com");
        driver.findElement(By.name("user")).sendKeys("admin_aluno");
        driver.findElement(By.name("senha")).sendKeys("senha123");

        driver.findElement(By.name("user")).submit(); 

        driver.findElement(By.name("user")).sendKeys("admin_aluno");
        driver.findElement(By.name("senha")).sendKeys("senha123");
        driver.findElement(By.name("user")).submit();
        Thread.sleep(1000); 

        driver.get("http://localhost:" + port + "/inserirAlunos");

        driver.findElement(By.name("nome")).sendKeys("Aluno de Teste");
        driver.findElement(By.name("matricula")).sendKeys("999999");
        
        new Select(driver.findElement(By.name("curso"))).selectByIndex(0);
        new Select(driver.findElement(By.name("turno"))).selectByIndex(0);
        new Select(driver.findElement(By.name("status"))).selectByIndex(0);

        driver.findElement(By.name("nome")).submit();

        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}