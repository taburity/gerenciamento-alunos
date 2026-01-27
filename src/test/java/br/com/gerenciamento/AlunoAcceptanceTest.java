package br.com.gerenciamento;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class AlunoAcceptanceTest {

    private WebDriver driver;

    @Before
    public void setup() {
        System.setProperty("webdriver.edge.driver", "C:\\Driver\\msedgedriver.exe");
        driver = new EdgeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void cadastrarAlunoComSucesso() throws InterruptedException {
        // 1. Criar o usuário para garantir que o login funcione (Independência do Banco)
        driver.get("http://localhost:8080/cadastro");
        driver.findElement(By.name("email")).sendKeys("qa@escola.com");
        driver.findElement(By.name("user")).sendKeys("admin_qa");
        driver.findElement(By.name("senha")).sendKeys("123456");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // 2. Efetuar Login
        driver.findElement(By.name("user")).sendKeys("admin_qa");
        driver.findElement(By.name("senha")).sendKeys("123456");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // 3. Ir para o formulário de Aluno
        driver.get("http://localhost:8080/inserirAlunos");

        // 4. Preencher dados manualmente (Evita falhas no botão 'Gerar')
        driver.findElement(By.name("nome")).sendKeys("Carlos Silva"); // Nome seguro (12 chars)
        driver.findElement(By.name("matricula")).sendKeys("2024XYZ"); // Digita direto no campo

        // Seleciona as opções (usa o primeiro item de cada lista)
        new Select(driver.findElement(By.name("curso"))).selectByIndex(0);
        new Select(driver.findElement(By.name("turno"))).selectByIndex(0);
        new Select(driver.findElement(By.name("status"))).selectByIndex(0);

        // 5. Salvar e aguardar carregamento
        driver.findElement(By.cssSelector("button.btn-outline-success")).click();
        Thread.sleep(2000); // Tempo para o banco processar e carregar a lista

        // 6. Verificação Final
        String corpoPagina = driver.getPageSource();
        Assert.assertTrue("O aluno 'Carlos Silva' deveria estar na lista!", corpoPagina.contains("Carlos Silva"));
    }
}