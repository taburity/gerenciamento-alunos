package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.acceptance.pages.AlunoFormPage;
import br.com.gerenciamento.acceptance.pages.AlunoListPage;
import br.com.gerenciamento.repository.AlunoRepository;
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

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AlunoAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        alunoRepository.deleteAll();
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
        alunoRepository.deleteAll();
    }

    @Test
    void deveCadastrarAlunoEExibirNaListagem() {
        String baseUrl = "http://localhost:" + port;
        String identificador = String.valueOf(System.currentTimeMillis());
        String nome = "Aluno " + identificador.substring(identificador.length() - 6);
        String matricula = identificador.substring(identificador.length() - 6);

        AlunoListPage listagem = new AlunoFormPage(driver, wait, baseUrl)
                .abrir()
                .cadastrarAluno(nome, matricula, "ADMINISTRACAO", "ATIVO", "NOTURNO")
                .aguardarListagem();

        assertTrue(listagem.contemTexto(nome));
        assertTrue(listagem.contemTexto(matricula));
        assertTrue(listagem.contemTexto("ADMINISTRACAO"));
        assertTrue(listagem.contemTexto("ATIVO"));
        assertTrue(listagem.contemTexto("NOTURNO"));
    }
}
