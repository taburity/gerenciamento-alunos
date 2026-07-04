package br.com.gerenciamento;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AceitacaoSeleniumTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setUp() {
        this.driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void testeAceitacaoUsuarioCadastro() throws InterruptedException {
        this.driver.get("http://localhost:" + port + "/cadastro");
        Thread.sleep(1000);

        WebElement inputEmail = this.driver.findElement(By.id("email"));
        WebElement inputUser = this.driver.findElement(By.id("user"));
        WebElement inputSenha = this.driver.findElement(By.id("senha"));
        WebElement botaoSalvar = this.driver.findElement(By.xpath("//button[@type='submit']"));

        inputEmail.sendKeys("selenium_user@ufape.com");
        inputUser.sendKeys("seleniumUser");
        inputSenha.sendKeys("senha123");
        Thread.sleep(1000);

        botaoSalvar.click();
        Thread.sleep(1500);

        String urlAtual = this.driver.getCurrentUrl();
        Assert.assertTrue(urlAtual.endsWith("/") || urlAtual.contains("/login"));
    }

    @Test
    public void testeAceitacaoAlunoFormulario() throws InterruptedException {
        this.driver.get("http://localhost:" + port + "/inserirAlunos");
        Thread.sleep(1000);

        WebElement inputNome = this.driver.findElement(By.id("nome"));
        WebElement inputMatricula = this.driver.findElement(By.id("matricula"));
        
        Assert.assertNotNull(inputNome);
        Assert.assertNotNull(inputMatricula);
        
        inputNome.sendKeys("Aluno Automacao");
        Thread.sleep(1500);
    }
}