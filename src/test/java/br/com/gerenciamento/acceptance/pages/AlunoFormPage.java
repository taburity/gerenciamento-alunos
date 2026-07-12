package br.com.gerenciamento.acceptance.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlunoFormPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public AlunoFormPage(WebDriver driver, WebDriverWait wait, String baseUrl) {
        this.driver = driver;
        this.wait = wait;
        this.baseUrl = baseUrl;
    }

    public AlunoFormPage abrir() {
        driver.get(baseUrl + "/inserirAlunos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nome")));
        return this;
    }

    public AlunoListPage cadastrarAluno(String nome, String matricula, String curso, String status, String turno) {
        preencher(By.id("nome"), nome);
        preencher(By.id("matricula"), matricula);
        selecionarPorValor(By.id("curso"), curso);
        selecionarPorValor(By.id("status"), status);
        selecionarPorValor(By.id("turno"), turno);
        driver.findElement(By.cssSelector("form[action='/InsertAlunos'] button[type='submit']")).click();
        return new AlunoListPage(driver, wait);
    }

    private void preencher(By locator, String valor) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(valor);
    }

    private void selecionarPorValor(By locator, String valor) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        new Select(element).selectByValue(valor);
    }
}
