package br.com.gerenciamento.aceitacao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlunoAceitacaoTest {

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
    public void cadastrarAluno() throws InterruptedException {

        driver.get("http://localhost:8080/cadastro");

        driver.findElement(By.name("user")).sendKeys("teste");
        driver.findElement(By.name("email")).sendKeys("teste@teste.com");
        driver.findElement(By.name("senha")).sendKeys("123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(1500);

        driver.get("http://localhost:8080/");

        driver.findElement(By.name("user")).sendKeys("teste");
        driver.findElement(By.name("senha")).sendKeys("123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(1500);

        driver.get("http://localhost:8080/inserirAlunos");

        driver.findElement(By.name("nome")).sendKeys("Aluno Selenium");

        new Select(driver.findElement(By.name("curso")))
                .selectByVisibleText("ADMINISTRACAO");

        driver.findElement(By.name("matricula")).sendKeys("999999");

        new Select(driver.findElement(By.name("turno")))
                .selectByVisibleText("NOTURNO");

        new Select(driver.findElement(By.name("status")))
                .selectByVisibleText("ATIVO");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(2000);
        
    }
}