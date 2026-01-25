package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.springframework.beans.factory.annotation.Autowired;

public class AlunoAcceptanceTest extends BaseAcceptanceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void cadastrarListarAluno() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("admin@escola.com");
        user.setUser("admin");
        user.setSenha("admin123");
        serviceUsuario.salvarUsuario(user);

        driver.get(baseUrl + "/");
        driver.findElement(By.name("user")).sendKeys("admin");
        driver.findElement(By.name("senha")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(5_000);
        driver.get(baseUrl + "/inserirAlunos");
        Thread.sleep(5_000);
        driver.findElement(By.name("nome")).sendKeys("Student Test");

        driver.findElement(By.name("matricula")).sendKeys("ACA2026752");

        driver.findElement(By.name("curso")).sendKeys("DIREITO");
        driver.findElement(By.name("turno")).sendKeys("NOTURNO");
        driver.findElement(By.name("status")).sendKeys("ATIVO");

        driver.findElement(By.cssSelector(".btn-outline-success")).click();

        Thread.sleep(5_000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados"));

        String pageSource = driver.getPageSource();
        Assert.assertTrue("O aluno deveria estar na lista", pageSource.contains("Student Test"));
        Assert.assertTrue("A matrícula deveria estar na lista", pageSource.contains("ACA2026752"));
    }
}