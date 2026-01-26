package br.com.gerenciamento.acceptance;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private String baseUrl;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarAluno() throws InterruptedException {
        driver.get(baseUrl + "/");
        driver.findElement(By.xpath("//a[contains(text(),'Clique aqui para se cadastrar')]")).click();
        driver.findElement(By.name("email")).sendKeys("alunoTest@teste.com");
        driver.findElement(By.name("user")).sendKeys("adminAluno");
        driver.findElement(By.name("senha")).sendKeys("admin");
        driver.findElement(By.cssSelector("button.btn-primary")).click();

        driver.findElement(By.name("user")).sendKeys("adminAluno");
        driver.findElement(By.name("senha")).sendKeys("admin");
        driver.findElement(By.cssSelector("button.btn-primary")).click();

        driver.findElement(By.linkText("Cadastrar Aluno")).click();

        driver.findElement(By.name("nome")).sendKeys("Aluno Selenium");

        driver.findElement(By.name("curso")).sendKeys("Enfermagem");

        driver.findElement(By.name("turno")).sendKeys("Noturno");

        driver.findElement(By.name("status")).sendKeys("Ativo");

        driver.findElement(By.xpath("//button[contains(text(),'Gerar')]")).click();

        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[contains(text(),'Salvar')]")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("alunos-adicionados"));

        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Aluno Selenium"));
        Assert.assertTrue(pageSource.contains("ENFERMAGEM"));
    }
}