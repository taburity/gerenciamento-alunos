package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class AlunoAcceptanceTest {

    private WebDriver driver;

    @Before
    public void iniciarNavegador() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }


    @Test
    public void cadastrarAlunoComSucesso() {

        driver.get("http://localhost:8080/inserirAlunos");

        driver.findElement(By.name("nome"))
                .sendKeys("Aluno Teste");

        driver.findElement(By.name("matricula"))
                .sendKeys("123456");


        driver.findElement(By.name("curso"))
                .sendKeys("ENFERMAGEM");


        driver.findElement(By.name("turno"))
                .sendKeys("MANHA");


        driver.findElement(By.name("status"))
                .sendKeys("ATIVO");


        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();


        System.out.println(driver.getCurrentUrl());
    }


    @After
    public void fecharNavegador() {
        driver.quit();
    }
}