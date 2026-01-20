package br.com.gerenciamento.aceitacao;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.concurrent.TimeUnit;

public class AceitacaoTest {

    private WebDriver driver;

    @Before
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testeLoginUsuario() {

        driver.get("http://localhost:8080/");


        WebElement inputUser = driver.findElement(By.id("user"));
        WebElement inputSenha = driver.findElement(By.id("senha"));


        inputUser.sendKeys("admin");
        inputSenha.sendKeys("admin");


        WebElement btnLogin = driver.findElement(By.cssSelector("button[type='submit']"));
        btnLogin.click();


        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/index") || driver.getTitle().contains("Gerenciamento"));
    }

    @Test
    public void testeCadastroAluno() throws InterruptedException {

        driver.get("http://localhost:8080/");
        driver.findElement(By.id("user")).sendKeys("admin");
        driver.findElement(By.id("senha")).sendKeys("admin");


        driver.findElement(By.cssSelector("button[type='submit']")).click();


        driver.get("http://localhost:8080/inserirAlunos");


        driver.findElement(By.id("nome")).sendKeys("Aluno");
        driver.findElement(By.id("matricula")).sendKeys("123456");


        Select selectTurno = new Select(driver.findElement(By.id("turno")));
        selectTurno.selectByIndex(1);

        Select selectCurso = new Select(driver.findElement(By.id("curso")));
        selectCurso.selectByIndex(1);

        Select selectStatus = new Select(driver.findElement(By.id("status")));
        selectStatus.selectByIndex(1);


        driver.findElement(By.xpath("//button[contains(text(), 'Salvar')]")).click();


        Thread.sleep(2000);


        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL FINAL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("/alunos-adicionados"));
    }
}