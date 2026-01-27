package br.acceptance;

import java.time.Duration;

import org.junit.*;
import org.junit.runner.RunWith;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

import io.github.bonigarcia.wdm.WebDriverManager;

@RunWith(SpringRunner.class)
@SpringBootTest(
    classes = br.com.gerenciamento.GerenciamentoAlunosApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT
)
public class UsuarioAcceptanceTest {
    
    private WebDriver driver;
    private WebDriverWait wait;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void setUp() {
        usuarioRepository.deleteAll();

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCadastrarUsuarioValido() throws Exception {
        driver.get("http://localhost:8080/cadastro");

        driver.findElement(By.name("email")).sendKeys("admin@gmail.com");
        driver.findElement(By.name("user")).sendKeys("Admin");
        driver.findElement(By.name("senha")).sendKeys("12345");

        driver.findElement(By.xpath("//button[text()='Cadastrar']")).click();
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h2[text()='Login']")));

        String urlAtual = driver.getCurrentUrl();
        Assert.assertEquals("http://localhost:8080/", urlAtual);

        Usuario usuarioExiste = usuarioRepository.buscarLogin("Admin", Util.md5("12345"));

        Assert.assertNotNull(usuarioExiste);
    }
}
