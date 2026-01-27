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

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import io.github.bonigarcia.wdm.WebDriverManager;

@RunWith(SpringRunner.class)
@SpringBootTest(
    classes = br.com.gerenciamento.GerenciamentoAlunosApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT
)
public class AlunoAcceptanceTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void setUp() throws Exception {
        alunoRepository.deleteAll();
        usuarioRepository.deleteAll();

        Usuario usuario = new Usuario();
        usuario.setEmail("admin@gmail.com");
        usuario.setUser("admin");
        usuario.setSenha(Util.md5("12345"));
        usuarioRepository.save(usuario);

        Aluno aluno = new Aluno();
        aluno.setNome("Ricardo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        alunoRepository.save(aluno);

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
    public void testDeveMostrarAlunoNaLista() {
        driver.get("http://localhost:8080/");
        driver.findElement(By.name("user")).sendKeys("admin");
        driver.findElement(By.name("senha")).sendKeys("12345");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe("http://localhost:8080/")));

        driver.get("http://localhost:8080/alunos-adicionados"); 

        String corpoDaPagina = driver.getPageSource();
        
        Assert.assertTrue(corpoDaPagina.contains("Ricardo"));
    }
}