package br.com.gerenciamento.aceitacao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlunoAceitacaoTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void cadastrarAluno(){
        driver.get("http://localhost:8080/inserirAlunos");

        driver.findElement(By.id("nome")).sendKeys("Aluno");
        driver.findElement(By.id("matricula")).sendKeys("12345");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
