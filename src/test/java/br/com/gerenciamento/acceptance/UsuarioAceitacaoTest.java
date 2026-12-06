package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAceitacaoTest {

    @LocalServerPort
    private int port;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private WebDriver driver;
    private WebDriverWait espera;

    @Before
    public void abrirNavegador() {
        usuarioRepository.deleteAll();
        driver = FabricaNavegador.abrir();
        driver.manage().window().maximize();
        espera = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
        usuarioRepository.deleteAll();
    }

    @Test
    public void cadastraUmUsuarioPeloNavegadorEEfetuaLogin() {
        String urlBase = "http://localhost:" + port;

        driver.get(urlBase + "/cadastro");
        driver.findElement(By.id("email")).sendKeys("aceitacao@exemplo.com");
        driver.findElement(By.id("user")).sendKeys("aceitacao01");
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("form[action='salvarUsuario'] button[type='submit']")).click();

        espera.until(ExpectedConditions.titleIs("Sistema de Gerenciamento de Alunos - Login"));

        Usuario cadastrado = usuarioRepository.findByEmail("aceitacao@exemplo.com");
        Assert.assertNotNull(cadastrado);
        Assert.assertEquals("aceitacao01", cadastrado.getUser());

        driver.findElement(By.id("user")).sendKeys("aceitacao01");
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("form[action='login'] button[type='submit']")).click();

        espera.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.btn-index")));
        Assert.assertEquals("Sistema de Gerenciamento de Alunos", driver.getTitle());
    }
}
