package br.com.gerenciamento.e2e;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
public class UsuarioE2ETest extends BaseE2ETest {
    @Test
    public void deveCadastrarUsuario() {
        String user = "user_" + System.nanoTime();
        this.cadastrarUsuario(user);
        Assert.assertTrue(driver.getCurrentUrl().contains("/"));
    }

    @Test
    public void deveLogarUsuario() {
        this.logarUsuario();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
