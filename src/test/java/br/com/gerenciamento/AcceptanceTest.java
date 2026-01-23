package br.com.gerenciamento;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AcceptanceTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        this.driver = new ChromeDriver(options);
    }

    @AfterEach
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void testeAceitacaoUsuario() throws InterruptedException {
        driver.get("http://localhost:" + port + "/cadastro");
        
        driver.findElement(By.name("email")).sendKeys("selenium@ufape.edu.br");
        driver.findElement(By.name("user")).sendKeys("usuarioSelenium");
        driver.findElement(By.name("senha")).sendKeys("123456");
        
        driver.findElement(By.xpath("//button[contains(text(),'Cadastrar')]")).click();
        
        Thread.sleep(2000); 
        assertTrue(driver.getCurrentUrl().endsWith("/") || driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testeAceitacaoAluno() throws InterruptedException {
        driver.get("http://localhost:" + port + "/inserirAlunos");

        driver.findElement(By.id("nome")).sendKeys("Selene Selenium");
        driver.findElement(By.id("matricula")).sendKeys("999000");
        driver.findElement(By.id("curso")).sendKeys("INFORMATICA");
        driver.findElement(By.id("turno")).sendKeys("MATUTINO");
        driver.findElement(By.id("status")).sendKeys("ATIVO");

        driver.findElement(By.xpath("//button[contains(text(),'Salvar')]")).click();

        Thread.sleep(2000);
        assertTrue(driver.getPageSource().contains("Selene Selenium"));
    }
}