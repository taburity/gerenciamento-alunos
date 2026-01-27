package br.com.gerenciamento;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UsuarioAcceptanceTest {

    private WebDriver driver;

    @Before
    public void setup() {
        System.setProperty("webdriver.edge.driver", "C:\\Driver\\msedgedriver.exe");
        driver = new EdgeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void cadastrarUsuarioComSucesso() {
        driver.get("http://localhost:8080/cadastro");

        // Preenche os campos baseados no arquivo cadastro.html
        driver.findElement(By.name("email")).sendKeys("aluno@teste.com");
        driver.findElement(By.name("user")).sendKeys("usuarioSelenium");
        driver.findElement(By.name("senha")).sendKeys("123456");

        // Clica no botão "Cadastrar"
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Valida se voltou para a tela de login
        Assert.assertTrue(driver.getCurrentUrl().equals("http://localhost:8080/") ||
                driver.getPageSource().contains("Login"));
    }
}