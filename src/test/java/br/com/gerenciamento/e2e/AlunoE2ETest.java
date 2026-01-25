package br.com.gerenciamento.e2e;

import java.time.Duration;

import org.junit.*;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
public class AlunoE2ETest extends BaseE2ETest {

    @Test
    public void deveCadastrarAluno() {
        this.logarUsuario();

        this.driver.findElement(By.id("link-cta-cadastrar-aluno")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("form-nome")));

        this.driver.findElement(By.id("form-nome")).sendKeys("Jonh Doe");
        new Select(this.driver.findElement(By.id("form-curso")))
                .selectByValue("ADMINISTRACAO");

        this.driver.findElement(By.id("matricula")).sendKeys("123456");

        new Select(this.driver.findElement(By.id("form-turno")))
                .selectByValue("NOTURNO");

        new Select(this.driver.findElement(By.id("form-status")))
                .selectByValue("ATIVO");

        this.driver.findElement(By.id("form-cadastro-alunos")).submit();

        Assert.assertTrue(this.driver.getCurrentUrl().contains("/alunos-adicionados"));
    }
}
