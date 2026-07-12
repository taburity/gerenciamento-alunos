package br.com.gerenciamento.acceptance.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public LoginPage(WebDriver driver, WebDriverWait wait, String baseUrl) {
        this.driver = driver;
        this.wait = wait;
        this.baseUrl = baseUrl;
    }

    public LoginPage abrir() {
        driver.get(baseUrl + "/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user")));
        return this;
    }

    public HomePage fazerLogin(String usuario, String senha) {
        preencher(By.id("user"), usuario);
        preencher(By.id("senha"), senha);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        return new HomePage(driver, wait, baseUrl);
    }

    public boolean estaNaTelaDeLogin() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2")))
                .getText()
                .contains("Login");
    }

    private void preencher(By locator, String valor) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(valor);
    }
}
