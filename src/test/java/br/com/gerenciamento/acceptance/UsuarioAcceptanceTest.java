package br.com.gerenciamento.acceptance;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class UsuarioAcceptanceTest {

    @Test
    public void testarTelaLoginUsuario() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8080/");

        assertTrue(driver.getTitle()
                .contains("Sistema de Gerenciamento de Alunos"));

        driver.findElement(By.name("user"))
                .sendKeys("teste");

        driver.findElement(By.name("senha"))
                .sendKeys("123456");

        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

        Thread.sleep(2000);

        driver.quit();
    }
}