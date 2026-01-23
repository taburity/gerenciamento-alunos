package br.com.es.gerenciamentoalunos;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UsuarioLoginAcceptanceTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // abre o navegador
        driver = new ChromeDriver();
    }

    @AfterEach
    void tearDown() {
        // fecha o navegador
        driver.quit();
    }

    @Test
    void deveRealizarLoginComSucesso() {

        // 1️⃣ abre a página de login
        driver.get("http://localhost:8080/login");

        // 2️⃣ preenche usuário
        WebElement campoUsuario = driver.findElement(By.id("user"));
        campoUsuario.sendKeys("admin");

        // 3️⃣ preenche senha
        WebElement campoSenha = driver.findElement(By.id("senha"));
        campoSenha.sendKeys("123");

        // 4️⃣ clica no botão Login
        WebElement botaoLogin = driver.findElement(
                By.xpath("//button[text()='Login']")
        );
        botaoLogin.click();

        // 5️⃣ verifica se login funcionou
        assertTrue(
                driver.getPageSource().contains("Bem-vindo"),
                "Login não foi realizado com sucesso"
        );
    }
}
