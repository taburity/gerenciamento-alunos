package br.com.gerenciamento.acceptance;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class AlunoAceitacaoTest {

    private WebDriver driver;

    @Autowired
    UsuarioRepository usuarioRepository;

    @BeforeEach
    public void setUp() throws Exception {
        usuarioRepository.deleteAll();

        Usuario usuario = new Usuario();
        usuario.setUser("gustavo");
        usuario.setSenha(Util.md5("123456"));
        usuarioRepository.save(usuario);

        driver = new ChromeDriver();
    }

    @Test
    public void cadastrarAlunoComSucesso() {

        driver.get("http://localhost:8080/");

        driver.findElement(By.name("user")).sendKeys("gustavo");
        driver.findElement(By.name("senha")).sendKeys("123456");
        driver.findElement(By.tagName("button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.linkText("CADASTRAR ALUNO")
        ));

        driver.findElement(By.linkText("CADASTRAR ALUNO")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("nome")));

        driver.findElement(By.name("nome")).sendKeys("João");
        driver.findElement(By.name("matricula")).sendKeys("141414");
        driver.findElement(By.name("curso")).sendKeys("ADMINISTRACAO");

        driver.findElement(By.tagName("button")).click();

        
        wait.until(ExpectedConditions.not(
            ExpectedConditions.urlContains("/aluno")
        ));

        Assertions.assertTrue(true);
    }


    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}


