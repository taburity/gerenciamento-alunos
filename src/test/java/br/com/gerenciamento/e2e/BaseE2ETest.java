package br.com.gerenciamento.e2e;

import java.time.Duration;

import org.junit.*;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import br.com.gerenciamento.e2e.pages.CadastroPage;
import br.com.gerenciamento.e2e.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
public abstract class BaseE2ETest {
    @LocalServerPort
    protected int port;

    protected WebDriver driver;

    protected CadastroPage cadastroPage;
    protected LoginPage loginPage;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);

        this.cadastroPage = new CadastroPage(driver);
        this.loginPage = new LoginPage(driver);
    }

    @After
    public void teardown() {
        driver.quit();
    }

    protected String url(String path) {
        return "http://localhost:" + port + path;
    }

    protected void cadastrarUsuario(String uniqueUser) {
        driver.get(url("/"));
        driver.findElement(By.id("link-cta-cadastro")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("form-email")));

        String email = uniqueUser + "@example.com";

        this.cadastroPage.preencherEmail(email);
        this.cadastroPage.preencherUser(uniqueUser);
        this.cadastroPage.preencherSenha();
        this.cadastroPage.submeterFormulario();
    }

    protected void logarUsuario() {
        String uniqueUser = "user_" + System.nanoTime();
        this.cadastrarUsuario(uniqueUser);

        String currentUrl = driver.getCurrentUrl();

        System.out.println(currentUrl);

        this.loginPage.preencherUser(uniqueUser);
        this.loginPage.preencherSenha();
        this.loginPage.submeterFormulario();
    }
}
