
package br.com.gerenciamento.acceptance;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAceitacaoTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void configurarNavegador() {
        driver = new ChromeDriver();
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarUsuarioPeloNavegador() {

        driver.get("http://localhost:" + port + "/cadastro");

        WebElement email = driver.findElement(By.id("email"));
        WebElement usuario = driver.findElement(By.id("user"));
        WebElement senha = driver.findElement(By.id("senha"));

        email.sendKeys("selenium@teste.com");
        usuario.sendKeys("usuarioSelenium");
        senha.sendKeys("Senha123");

        driver.findElement(
            By.xpath("//button[text()='Cadastrar']")
        ).click();

        assertTrue(driver.getCurrentUrl().endsWith("/"));

        assertEquals(
            "Login",
            driver.findElement(By.tagName("h2")).getText()
        );
    }


@Test
public void realizarLoginPeloNavegador() {

    String email = "login" + System.currentTimeMillis() + "@teste.com";
    String nomeUsuario = "usuarioLogin";
    String senhaUsuario = "Senha123";

    // Primeiro, cadastrar um usuário para o login
    driver.get("http://localhost:" + port + "/cadastro");

    driver.findElement(By.id("email")).sendKeys(email);
    driver.findElement(By.id("user")).sendKeys(nomeUsuario);
    driver.findElement(By.id("senha")).sendKeys(senhaUsuario);

    driver.findElement(
        By.xpath("//button[text()='Cadastrar']")
    ).click();

    // Acessar a página de login
    driver.get("http://localhost:" + port + "/");

    driver.findElement(By.id("user")).sendKeys(nomeUsuario);
    driver.findElement(By.id("senha")).sendKeys(senhaUsuario);

    driver.findElement(
        By.xpath("//button[text()='Login']")
    ).click();

    // Verificar se chegou à página inicial
    String titulo = driver.findElement(By.tagName("h1")).getText();

    assertEquals(
        "Sistema de Gerenciamento de Alunos",
        titulo
    );
}

}

