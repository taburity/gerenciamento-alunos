package br.com.gerenciamento;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class WebAcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        this.driver = new ChromeDriver(options);
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void testeAceitacaoCadastroUsuario() throws InterruptedException {
        this.driver.get("http://localhost:" + port + "/cadastro");
        Thread.sleep(1000);

        this.driver.findElement(By.name("email")).sendKeys("aceitacao_web@teste.com");
        this.driver.findElement(By.name("user")).sendKeys("userWeb");
        this.driver.findElement(By.name("senha")).sendKeys("senha123");

        this.driver.findElement(By.xpath("//button[@type='submit' or contains(text(), 'Cadastrar')]")).click();
        Thread.sleep(1500);

        String urlAtual = this.driver.getCurrentUrl();
        Assert.assertFalse(urlAtual.contains("/cadastro"));
    }

    @Test
    public void testeAceitacaoCadastroAluno() throws InterruptedException {
        this.driver.get("http://localhost:" + port + "/inserirAlunos");
        Thread.sleep(1000);

        this.driver.findElement(By.name("nome")).sendKeys("Aluno Selenium Extra");
        this.driver.findElement(By.name("matricula")).sendKeys("20261122");
        this.driver.findElement(By.name("curso")).sendKeys("INFORMATICA");
        this.driver.findElement(By.name("turno")).sendKeys("NOTURNO");

        this.driver.findElement(By.xpath("//button[@type='submit' or contains(text(), 'Salvar')]")).click();
        Thread.sleep(1500);

        String urlAtual = this.driver.getCurrentUrl();
        Assert.assertFalse(urlAtual.contains("/inserirAlunos"));
    }
}