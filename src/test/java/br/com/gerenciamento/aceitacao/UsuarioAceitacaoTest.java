package br.com.gerenciamento.aceitacao;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UsuarioAceitacaoTest {

    private WebDriver driver;

    @Before
    public void iniciar() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void finalizar() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void loginComCredenciaisInvalidas() throws Exception {

        // Abre a aplicação
        driver.get("http://localhost:8080/");

        // Preenche usuário e senha
        driver.findElement(By.name("user")).sendKeys("usuario_inexistente");
        driver.findElement(By.name("senha")).sendKeys("senha_errada");

        // Clica no botão Login
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Verifica que NÃO foi para a página inicial
        Assert.assertFalse(driver.getCurrentUrl().contains("/index"));
    }
}