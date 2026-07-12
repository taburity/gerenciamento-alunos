package br.com.gerenciamento.acceptance.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlunoListPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AlunoListPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public AlunoListPage aguardarListagem() {
        wait.until(ExpectedConditions.urlContains("/alunos-adicionados"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));
        return this;
    }

    public boolean contemTexto(String texto) {
        String tabela = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table"))).getText();
        return tabela.contains(texto);
    }
}
