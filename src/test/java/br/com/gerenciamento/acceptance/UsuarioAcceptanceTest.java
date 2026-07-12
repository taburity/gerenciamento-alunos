package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.acceptance.pages.CadastroUsuarioPage;
import br.com.gerenciamento.acceptance.pages.HomePage;
import br.com.gerenciamento.acceptance.pages.LoginPage;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UsuarioAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        usuarioRepository.deleteAll();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        usuarioRepository.deleteAll();
    }

    @Test
    void deveCadastrarUsuarioEFazerLoginComSucesso() {
        String baseUrl = "http://localhost:" + port;
        String identificador = String.valueOf(System.currentTimeMillis());
        String email = "usuario" + identificador + "@email.com";
        String usuario = "user" + identificador.substring(identificador.length() - 6);
        String senha = "senha123";

        LoginPage loginPage = new CadastroUsuarioPage(driver, wait, baseUrl)
                .abrir()
                .cadastrar(email, usuario, senha);
        boolean voltouParaLogin = loginPage.estaNaTelaDeLogin();
        HomePage homePage = loginPage.fazerLogin(usuario, senha).aguardarCarregamento();

        assertTrue(voltouParaLogin);
        assertEquals("Sistema de Gerenciamento de Alunos", homePage.obterTituloPrincipal());
    }
}
