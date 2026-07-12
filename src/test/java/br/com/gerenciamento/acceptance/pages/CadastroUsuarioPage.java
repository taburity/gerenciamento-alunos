package br.com.gerenciamento.acceptance.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CadastroUsuarioPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public CadastroUsuarioPage(WebDriver driver, WebDriverWait wait, String baseUrl) {
        this.driver = driver;
        this.wait = wait;
        this.baseUrl = baseUrl;
    }

    public CadastroUsuarioPage abrir() {
        driver.get(baseUrl + "/cadastro");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        return this;
    }

    public LoginPage cadastrar(String email, String usuario, String senha) {
        preencher(By.id("email"), email);
        preencher(By.id("user"), usuario);
        preencher(By.id("senha"), senha);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        return new LoginPage(driver, wait, baseUrl);
    }

    private void preencher(By locator, String valor) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(valor);
    }
}
