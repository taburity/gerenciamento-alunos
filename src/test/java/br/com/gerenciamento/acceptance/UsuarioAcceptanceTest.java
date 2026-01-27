package br.com.gerenciamento.acceptance;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class UsuarioAcceptanceTest extends BaseAcceptance {

    @Test
    public void integracaoDeCadastroLogin() throws InterruptedException {
        driver.get(baseUrl + "/cadastro");

        driver.findElement(By.name("email")).sendKeys("testezinho@gmail.com");
        driver.findElement(By.name("user")).sendKeys("userTeste");
        driver.findElement(By.name("senha")).sendKeys("user123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(1000);
        String urlAtual = driver.getCurrentUrl();
        Assert.assertTrue(urlAtual.endsWith("/"));

        driver.findElement(By.name("user")).sendKeys("userTeste");
        driver.findElement(By.name("senha")).sendKeys("user123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(1_000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));

        WebElement body = driver.findElement(By.tagName("body"));
        Assert.assertTrue(body.getText().contains("Sistema de Gerenciamento de Alunos"));
    }
}