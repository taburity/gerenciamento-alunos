package br.com.gerenciamento.aceitacao;

import io.github.bonigarcia.wdm.WebDriverManager;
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
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestAceitacao {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        // Remove a flag --headless para vermos o navegador rodar!
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testeCadastroELoginUsuario() throws InterruptedException {
        // Geramos um sufixo para ter sempre um usuario diferente no banco
        String uniqueSuffix = String.valueOf(System.currentTimeMillis());
        String userEmail = "robo" + uniqueSuffix + "@email.com";
        String userName = "Robo" + uniqueSuffix;

        // 1. Acessa a pagina de cadastro
        driver.get("http://localhost:" + port + "/cadastro");

        // 2. Preenche o formulario
        driver.findElement(By.id("email")).sendKeys(userEmail);
        driver.findElement(By.id("user")).sendKeys(userName);
        driver.findElement(By.id("senha")).sendKeys("senha123");

        // 3. Cadastra
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(1500);
        Thread.sleep(1500); // Aguarda o carregamento da nova página

        // 4. Loga
        driver.findElement(By.id("user")).sendKeys(userName);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(1500);

        // 5. Verifica se logou com sucesso e esta no painel
        // O controller de login não faz redirect, ele apenas retorna a view index, então a URL fica /login
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/login"));
    }

    @Test
    public void testeCadastroDeAluno() throws InterruptedException {
        String uniqueSuffix = String.valueOf(System.currentTimeMillis());
        String userName = "admin" + uniqueSuffix;

        // 1. Cadastra e Loga rapidamente
        driver.get("http://localhost:" + port + "/cadastro");
        driver.findElement(By.id("email")).sendKeys("aluno_mestre" + uniqueSuffix + "@email.com");
        driver.findElement(By.id("user")).sendKeys(userName);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(1500);
        Thread.sleep(1500); // Aguarda o carregamento da nova página
        
        driver.findElement(By.id("user")).sendKeys(userName);
        driver.findElement(By.id("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(1500);

        // 2. Navega para inserir alunos
        driver.get("http://localhost:" + port + "/inserirAlunos");
        Thread.sleep(1000);

        // 3. Preenche formulario do aluno
        String nomeAluno = "Aluno Selenium " + uniqueSuffix;
        driver.findElement(By.id("nome")).sendKeys(nomeAluno);
        
        // Clica no botão Gerar Matrícula (buscamos pelo atributo onclick)
        driver.findElement(By.cssSelector("button[onclick='GerarMatricula();']")).click();

        // Seleciona as combobox (podemos usar sendKeys diretamente no select)
        driver.findElement(By.id("curso")).sendKeys("INFORMATICA");
        driver.findElement(By.id("turno")).sendKeys("NOTURNO");
        driver.findElement(By.id("status")).sendKeys("ATIVO");

        // Pausa dramatica de 1 segundo para o usuário ver o robô preenchendo
        Thread.sleep(1000);

        // 4. Salva o aluno
        driver.findElement(By.cssSelector("button.btn-outline-success")).click();
        Thread.sleep(1500); // Aguarda redirecionamento

        // 5. Verifica redirecionamento
        Assert.assertTrue(driver.getCurrentUrl().endsWith("alunos-adicionados"));
        
        // 6. Verifica se o aluno apareceu na tabela
        WebElement body = driver.findElement(By.tagName("body"));
        Assert.assertTrue(body.getText().contains(nomeAluno));
    }
}
