package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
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

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AlunoAceitacaoTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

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
    public void realizarCadastroAluno() throws Exception {
        alunoRepository.deleteAll();

        Usuario usuario = new Usuario();
        usuario.setEmail("admin-aluno@email.com");
        usuario.setUser("admin-aluno");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        driver.get("http://localhost:" + port + "/");
        driver.findElement(By.id("user")).sendKeys("admin-aluno");
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        Thread.sleep(2000);

        driver.get("http://localhost:" + port + "/inserirAlunos");
        Thread.sleep(2000);
        
        driver.findElement(By.id("nome")).sendKeys("Aluno Exemplo Novo");
        driver.findElement(By.id("matricula")).sendKeys("XYZ987654");
        driver.findElement(By.id("curso")).sendKeys("INFORMATICA");
        driver.findElement(By.id("turno")).sendKeys("MATUTINO");
        driver.findElement(By.id("status")).sendKeys("ATIVO");
        try {
            driver.findElement(By.cssSelector(".btn-outline-success")).click();
        } catch (Exception e) {
            driver.findElement(By.cssSelector("button[type='submit']")).click();
        }

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("alunos-adicionados"));
        Assert.assertTrue("O aluno deveria estar na lista", driver.getPageSource().contains("Aluno Exemplo Novo"));
        Assert.assertTrue("A matricula deveria estar na lista", driver.getPageSource().contains("XYZ987654"));
    }
}
