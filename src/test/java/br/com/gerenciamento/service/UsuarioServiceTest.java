package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void contextLoads() {
    }

    @Test
    public void SalvaUsuarioValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("engenharia.soft@teste.com");
        usuario.setUser("farias5044");
        usuario.setSenha("111111");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void RetornarNullQuandoSenhaEstiverIncorreta() throws Exception {
    Usuario usuario = new Usuario();
    usuario.setEmail("senha.soft@gmail.com");
    usuario.setUser("usuario4");
    usuario.setSenha("777777");
    this.serviceUsuario.salvarUsuario(usuario);

    Usuario retorno = this.serviceUsuario.loginUser("usuario4", "senhaErrada");
    Assert.assertNull(retorno);
}

    @Test
    public void AutenticarUsuarioComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.soft@teste.com");
        usuario.setUser("usuario3");
        usuario.setSenha("444444");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario autenticado = this.serviceUsuario.loginUser("usuario3", usuario.getSenha());

        Assert.assertNotNull(autenticado);
        Assert.assertEquals("login.soft@teste.com", autenticado.getEmail());
    }

    @Test
    public void deveRetornarNullParaLoginInvalido() {
        Usuario autenticado = this.serviceUsuario.loginUser("inexistente", "senhaErrada");

        Assert.assertNull(autenticado);
    }
}