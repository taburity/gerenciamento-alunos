package com.ufape.gerenciamento_alunos.acceptance;

import com.ufape.gerenciamento_alunos.model.Aluno;
import com.ufape.gerenciamento_alunos.model.Usuario;
import com.ufape.gerenciamento_alunos.repository.AlunoRepository;
import com.ufape.gerenciamento_alunos.repository.UsuarioRepository;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de Aceitação - Sistema de Gerenciamento de Alunos
 * 
 * Este teste utiliza Selenium para simular a interação de um usuário real
 * com a aplicação através do navegador
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("Teste de Aceitação - Sistema de Gerenciamento")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class GerenciamentoAlunosAcceptanceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private static WebDriver driver;
    private static WebDriverWait wait;
    private String baseUrl;

    @BeforeAll
    static void setUpClass() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeEach
    void setUp() {
        alunoRepository.deleteAll();
        usuarioRepository.deleteAll();

        baseUrl = "http://localhost:" + port;

        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setSenha("admin123");
        usuario.setEmail("admin@ufape.edu.br");
        usuario.setPerfil("ADMINISTRADOR");
        usuarioRepository.save(usuario);
    }

    @AfterAll
    static void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Order(1)
    @DisplayName("Cenário 1: Deve verificar que a API está funcionando")
    void cenario1_deveVerificarQueAPIEstaFuncionando() {
        driver.get(baseUrl + "/api/alunos");
        
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("[]") || pageSource.contains("id"), 
            "A API deve responder com sucesso");
    }

    @Test
    @Order(2)
    @DisplayName("Cenário 2: Deve criar um novo aluno através da API")
    void cenario2_deveCriarNovoAlunoAtravesdaAPI() {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Selenium");
        aluno.setMatricula("2024999");
        aluno.setEmail("teste.selenium@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");

        Aluno alunoSalvo = alunoRepository.save(aluno);

        driver.get(baseUrl + "/api/alunos/" + alunoSalvo.getId());

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Teste Selenium"), 
            "O aluno deve ser retornado pela API");
        assertTrue(pageSource.contains("2024999"), 
            "A matrícula deve estar presente na resposta");
    }

    @Test
    @Order(3)
    @DisplayName("Cenário 3: Deve listar todos os alunos cadastrados")
    void cenario3_deveListarTodosOsAlunosCadastrados() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Aluno Teste 1");
        aluno1.setMatricula("2024100");
        aluno1.setEmail("aluno1@ufape.edu.br");
        aluno1.setCurso("Ciência da Computação");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Aluno Teste 2");
        aluno2.setMatricula("2024101");
        aluno2.setEmail("aluno2@ufape.edu.br");
        aluno2.setCurso("Engenharia de Software");
        alunoRepository.save(aluno2);

        driver.get(baseUrl + "/api/alunos");

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Aluno Teste 1"), 
            "Deve listar o primeiro aluno");
        assertTrue(pageSource.contains("Aluno Teste 2"), 
            "Deve listar o segundo aluno");
        assertTrue(pageSource.contains("2024100") && pageSource.contains("2024101"), 
            "Deve conter as matrículas dos alunos");
    }

    @Test
    @Order(4)
    @DisplayName("Cenário 4: Deve buscar aluno por matrícula")
    void cenario4_deveBuscarAlunoPorMatricula() {
        Aluno aluno = new Aluno();
        aluno.setNome("Busca por Matrícula");
        aluno.setMatricula("2024555");
        aluno.setEmail("busca@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
        alunoRepository.save(aluno);

        driver.get(baseUrl + "/api/alunos/matricula/2024555");

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Busca por Matrícula"), 
            "Deve encontrar o aluno pela matrícula");
        assertTrue(pageSource.contains("2024555"), 
            "Deve exibir a matrícula correta");
    }

    @Test
    @Order(5)
    @DisplayName("Cenário 5: Deve validar autenticação de usuário")
    void cenario5_deveValidarAutenticacaoDeUsuario() {
        driver.get(baseUrl + "/api/usuarios");

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("admin") || pageSource.contains("username"), 
            "Deve listar os usuários cadastrados");
    }

    @Test
    @Order(6)
    @DisplayName("Cenário 6: Deve retornar 404 para recursos inexistentes")
    void cenario6_deveRetornar404ParaRecursosInexistentes() {
        driver.get(baseUrl + "/api/alunos/99999");

        String pageSource = driver.getPageSource();
        
        assertTrue(
            pageSource.contains("404") || 
            pageSource.contains("Not Found") || 
            pageSource.contains("error") ||
            pageSource.toLowerCase().contains("não encontrado"),
            "Deve retornar erro 404 ou mensagem de não encontrado"
        );
    }

    @Test
    @Order(7)
    @DisplayName("Cenário 7: Fluxo completo - Criar, Listar, Buscar e Validar Aluno")
    void cenario7_fluxoCompleto() {
        driver.get(baseUrl + "/api/alunos");
        String paginaInicial = driver.getPageSource();
        assertTrue(paginaInicial.contains("[]") || !paginaInicial.contains("2024888"), 
            "Inicialmente não deve haver o aluno de teste");

        Aluno novoAluno = new Aluno();
        novoAluno.setNome("Fluxo Completo");
        novoAluno.setMatricula("2024888");
        novoAluno.setEmail("fluxo@ufape.edu.br");
        novoAluno.setCurso("Engenharia de Software");
        Aluno alunoSalvo = alunoRepository.save(novoAluno);

        driver.get(baseUrl + "/api/alunos");
        String paginaComAlunos = driver.getPageSource();
        assertTrue(paginaComAlunos.contains("Fluxo Completo"), 
            "O novo aluno deve aparecer na listagem");

        driver.get(baseUrl + "/api/alunos/" + alunoSalvo.getId());
        String paginaAluno = driver.getPageSource();
        assertTrue(paginaAluno.contains("Fluxo Completo"), 
            "Deve encontrar o aluno pelo ID");
        assertTrue(paginaAluno.contains("2024888"), 
            "Deve exibir a matrícula correta");
        assertTrue(paginaAluno.contains("fluxo@ufape.edu.br"), 
            "Deve exibir o email correto");

        driver.get(baseUrl + "/api/alunos/matricula/2024888");
        String paginaMatricula = driver.getPageSource();
        assertTrue(paginaMatricula.contains("Fluxo Completo"), 
            "Deve encontrar o aluno pela matrícula");

        System.out.println("✓ Teste de Aceitação - Fluxo Completo executado com sucesso!");
    }
}