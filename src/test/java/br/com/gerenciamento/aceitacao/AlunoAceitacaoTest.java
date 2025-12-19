package br.com.gerenciamento.aceitacao;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class AlunoAceitacaoTest {

    private WebDriver driver;

    @LocalServerPort
    private int port;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.firefoxdriver().setup();
    }

    @BeforeEach
    public void setup() {
        driver = new FirefoxDriver();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testeAceitacaoUsuario() throws InterruptedException {
        driver.get("http://localhost:" + port + "/");
        String uniqueId = String.valueOf(System.currentTimeMillis());

        driver.findElement(By.linkText("Clique aqui para se cadastrar")).click();
        driver.findElement(By.name("email")).sendKeys("selenium" + uniqueId + "@teste.com");
        driver.findElement(By.name("user")).sendKeys("user" + uniqueId);
        driver.findElement(By.name("senha")).sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        Thread.sleep(1000);
        assertTrue(driver.getCurrentUrl().endsWith("/")); 
    }

    @Test
    public void testeAceitacaoAluno() throws InterruptedException {
        driver.get("http://localhost:" + port + "/");
        
        String uniqueId = String.valueOf(System.currentTimeMillis());
        String nomeAluno = "Aluno Teste Selenium"; 
        
        // --- 1. CADASTRO DO USUÁRIO ---
        driver.findElement(By.linkText("Clique aqui para se cadastrar")).click();
        driver.findElement(By.name("email")).sendKeys("prof" + uniqueId + "@teste.com");
        driver.findElement(By.name("user")).sendKeys("prof" + uniqueId);
        driver.findElement(By.name("senha")).sendKeys("123456");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(1500); 

        // --- 2. LOGIN ---
        driver.findElement(By.name("user")).sendKeys("prof" + uniqueId);
        driver.findElement(By.name("senha")).sendKeys("123456");
        driver.findElement(By.className("btn-primary")).click();
        Thread.sleep(1500);

        // --- 3. CADASTRO DE ALUNO ---
        driver.findElement(By.linkText("Cadastrar Aluno")).click();
        Thread.sleep(1500);

        driver.findElement(By.id("nome")).sendKeys(nomeAluno);
        driver.findElement(By.id("matricula")).sendKeys("9999"); 
        
        // Seleção dos campos (mantendo Index 1 para evitar opção vazia)
        new Select(driver.findElement(By.id("curso"))).selectByIndex(1);
        new Select(driver.findElement(By.id("turno"))).selectByIndex(1);
        new Select(driver.findElement(By.id("status"))).selectByIndex(1);

        try {
            driver.findElement(By.cssSelector("form[action*='InsertAlunos'] button[type='submit']")).click();
        } catch (Exception e) {
            driver.findElement(By.xpath("//button[contains(text(),'Salvar')]")).click();
        }
        
        Thread.sleep(4000);

        // --- 4. VALIDAÇÃO ---
        String pageSource = driver.getPageSource();
        
        if (!pageSource.contains(nomeAluno)) {
            System.out.println("Aluno não encontrado. URL atual: " + driver.getCurrentUrl());
        }

        assertTrue(pageSource.contains(nomeAluno));
    }
}