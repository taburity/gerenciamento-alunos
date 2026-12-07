package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.File;
import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UsuarioAcceptanceTest {

    private WebDriver driver;

    @Before
    public void init() {
        ChromeOptions options = new ChromeOptions();
        String bravePath = new File("/usr/bin/brave").exists()
                ? "/usr/bin/brave"
                : "/usr/bin/brave-browser";
        options.setBinary(bravePath);

        this.driver = new ChromeDriver(options);
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @After
    public void after() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }

    @Test
    public void cadastrarUsuarioPeloNavegador() {
        String email = "joaodasilva123@gmail.com";
        String user = "Joao123";

        this.driver.get("http://localhost:8080/cadastro");
        this.driver.findElement(By.name("email")).sendKeys(email);
        this.driver.findElement(By.name("user")).sendKeys(user);
        this.driver.findElement(By.name("senha")).sendKeys("12345678");
        this.driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("http://localhost:8080/"));

        Assert.assertEquals("http://localhost:8080/", this.driver.getCurrentUrl());
    }
}