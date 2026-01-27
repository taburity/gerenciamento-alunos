package br.com.gerenciamento.acceptance;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.springframework.beans.factory.annotation.Autowired;

public class AlunoAcceptanceTest extends BaseAcceptance {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void executarCadastroDeAluno() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("novo_admin@gmail.com");
        user.setUser("novo_admin");
        user.setSenha("senha123");
        serviceUsuario.salvarUsuario(user);

        driver.get(baseUrl + "/");
        driver.findElement(By.name("user")).sendKeys("novo_admin");
        driver.findElement(By.name("senha")).sendKeys("senha123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(5_000);
        driver.get(baseUrl + "/inserirAlunos");
        Thread.sleep(5_000);
        driver.findElement(By.name("nome")).sendKeys("Aluno Exemplo Novo");

        driver.findElement(By.name("matricula")).sendKeys("XYZ987654");

        driver.findElement(By.name("curso")).sendKeys("INFORMATICA");
        driver.findElement(By.name("turno")).sendKeys("MATUTINO");
        driver.findElement(By.name("status")).sendKeys("ATIVO");

        driver.findElement(By.cssSelector(".btn-outline-success")).click();

        Thread.sleep(5_000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/alunos-adicionados"));

        String pageSource = driver.getPageSource();
        Assert.assertTrue("O aluno deveria estar na lista", pageSource.contains("Aluno Exemplo Novo"));
        Assert.assertTrue("A matrícula deveria estar na lista", pageSource.contains("XYZ987654"));
    }
}