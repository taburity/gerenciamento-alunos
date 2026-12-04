
package br.com.gerenciamento.acceptance;

import java.time.Duration;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;

@RunWith(SpringRunner.class)
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    @Before
    public void configurar() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        baseUrl = "http://localhost:" + port;
    }

    @After
    public void finalizar() {

        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void cadastrarAlunoEVerificarListagem()
            throws Exception {

        // 1. Preparar um usuario para autenticacao

        String identificador = UUID.randomUUID()
            .toString().substring(0, 8);

        String nomeUsuario = "teste" + identificador;
        String senha = "senha123";

        Usuario usuario = new Usuario();
        usuario.setUser(nomeUsuario);
        usuario.setEmail(nomeUsuario + "@email.com");
        usuario.setSenha(senha);

        serviceUsuario.salvarUsuario(usuario);

        // 2. Acessar a pagina de login

        driver.get(baseUrl + "/");

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("user")
            )
        ).sendKeys(nomeUsuario);

        driver.findElement(By.id("senha"))
            .sendKeys(senha);

        driver.findElement(
            By.cssSelector("button[type='submit']")
        ).click();

        // 3. Acessar o formulario de cadastro de aluno

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.linkText("CADASTRAR ALUNO")
            )
        ).click();

        wait.until(
            ExpectedConditions.urlContains("/inserirAlunos")
        );

        // 4. Preparar os dados do aluno

        String nomeAluno = "Aluno Teste Selenium";

        String matricula = String.valueOf(
            ThreadLocalRandom.current()
                .nextInt(100000, 1000000)
        );

        // 5. Preencher o formulario

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("nome")
            )
        ).sendKeys(nomeAluno);

        WebElement campoMatricula =
            driver.findElement(By.id("matricula"));

        campoMatricula.clear();
        campoMatricula.sendKeys(matricula);

        new Select(
            driver.findElement(By.id("curso"))
        ).selectByValue("ADMINISTRACAO");

        new Select(
            driver.findElement(By.id("turno"))
        ).selectByValue("NOTURNO");

        new Select(
            driver.findElement(By.id("status"))
        ).selectByValue("ATIVO");

        // 6. Salvar o aluno

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector(
                    "form[action='/InsertAlunos'] button[type='submit']"
                )
            )
        ).click();

        // 7. Verificar o redirecionamento

        wait.until(
            ExpectedConditions.urlContains(
                "/alunos-adicionados"
            )
        );

        Assert.assertEquals(
            baseUrl + "/alunos-adicionados",
            driver.getCurrentUrl()
        );

        // 8. Verificar o aluno na tabela

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.tagName("table")
            )
        );

        List<WebElement> linhas = driver.findElements(
            By.cssSelector("table tr")
        );

        boolean alunoEncontrado = linhas.stream()
            .anyMatch(linha -> {

                List<WebElement> colunas =
                    linha.findElements(By.tagName("td"));

                return colunas.size() >= 5
                    && colunas.get(0).getText().equals(nomeAluno)
                    && colunas.get(1).getText().equals("ADMINISTRACAO")
                    && colunas.get(2).getText().equals(matricula)
                    && colunas.get(3).getText().equals("ATIVO")
                    && colunas.get(4).getText().equals("NOTURNO");
            });

        Assert.assertTrue(
            "O aluno cadastrado deve aparecer na listagem "
                + "com todos os dados corretos.",
            alunoEncontrado
        );
    }
}
