package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsuarioAceitacaoTest {

    @LocalServerPort
    private int port;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void realizarCadastro() throws InterruptedException {
        driver.get("http://localhost:" + port + "/cadastro");
        
        driver.findElement(By.id("email")).sendKeys("aceitacao@email.com");
        driver.findElement(By.id("user")).sendKeys("aceitacaoUser");
        driver.findElement(By.id("senha")).sendKeys("123456");
        
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        Thread.sleep(1000); 
        
        assertTrue(driver.getCurrentUrl().contains("login") || driver.getPageSource().contains("Login"));
    }
    
    @Test
    public void realizarLogin() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("loginaceitacao@email.com");
        usuario.setUser("loginAceitacao");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);
        
        driver.get("http://localhost:" + port + "/");
        
        driver.findElement(By.id("user")).sendKeys("loginAceitacao");
        driver.findElement(By.id("senha")).sendKeys("123456");
        
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        Thread.sleep(1000); 
        
        assertTrue(driver.getPageSource().contains("Gerenciamento de Alunos"));
    }
}
