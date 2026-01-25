package br.com.gerenciamento.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void preencherUser(String user) {
        this.driver.findElement(By.id("form-user")).sendKeys(user);
    }

    public void preencherSenha() {
        this.driver.findElement(By.id("form-password")).sendKeys("password");
    }

    public void submeterFormulario() {
        this.driver.findElement(By.id("form-login")).submit();
    }
}
