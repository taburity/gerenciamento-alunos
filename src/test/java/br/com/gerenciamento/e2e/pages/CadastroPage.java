package br.com.gerenciamento.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CadastroPage {
    private WebDriver driver;

    public CadastroPage(WebDriver driver) {
        this.driver = driver;
    }

    public void preencherEmail(String email) {
        this.driver.findElement(By.id("form-email")).sendKeys(email);
    }

    public void preencherUser(String user) {
        this.driver.findElement(By.id("form-user")).sendKeys(user);
    }

    public void preencherSenha() {
        this.driver.findElement(By.id("form-password")).sendKeys("password");
    }

    public void submeterFormulario() {
        this.driver.findElement(By.id("form-cadastro")).submit();
    }
}
