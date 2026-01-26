package br.com.gerenciamento.aceitacao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsuarioAceitacaoTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void cadastrarUsuarioELogar() throws InterruptedException {
        //Acessar a página de cadastro
        driver.get("http://localhost:8080/cadastro");
        //Preencher os dados
        driver.findElement(By.id("email")).sendKeys("neto1@ufape.edu.br");
        driver.findElement(By.id("user")).sendKeys("Jura");
        driver.findElement(By.id("senha")).sendKeys("123456");
        //Clicar no botão de cadastrar
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(2000);

        driver.findElement(By.id("user")).sendKeys("Jura");
        driver.findElement(By.id("senha")).sendKeys("123456");
        driver.findElement(By.xpath("//button[contains(@class, 'btn-primary')]")).click();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
