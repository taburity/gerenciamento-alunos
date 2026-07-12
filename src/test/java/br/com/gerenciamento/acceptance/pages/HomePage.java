package br.com.gerenciamento.acceptance.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public HomePage(WebDriver driver, WebDriverWait wait, String baseUrl) {
        this.driver = driver;
        this.wait = wait;
        this.baseUrl = baseUrl;
    }

    public HomePage aguardarCarregamento() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.texto-centro")));
        return this;
    }

    public String obterTituloPrincipal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.texto-centro"))).getText();
    }

    public AlunoFormPage abrirCadastroAluno() {
        driver.get(baseUrl + "/inserirAlunos");
        return new AlunoFormPage(driver, wait, baseUrl);
    }
}
