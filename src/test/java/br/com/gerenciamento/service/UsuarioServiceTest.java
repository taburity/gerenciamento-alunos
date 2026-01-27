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
    public void salvarUsuarioSemSenhaTest() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("teste@teste.com.br");
        usuario.setUser("Fábio");
        Assert.assertThrows("Erro ao salvar usuário sem senha",NullPointerException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario); 
        });
    }

    @Test
    public void salvarUsuarioComEmailJaCadastradoTest() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setId(1L);
        usuario1.setEmail("fabio@teste.com.br");
        usuario1.setSenha("123456");
        usuario1.setUser("Fábio");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setEmail("fabio@teste.com.br");
        usuario2.setSenha("654321");
        usuario2.setUser("Horácio");

        Assert.assertThrows("Erro ao salvar usuário com email já cadastrado", EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }
    
    @Test
    public void loginUsuarioCadastradoTest() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("pedro@teste.com.br");
        usuario.setUser("Pedro");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser(usuario.getUser(), usuario.getSenha());
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals(usuario.getId(), usuarioLogado.getId());
        Assert.assertEquals(usuario.getUser(), usuarioLogado.getUser());
        Assert.assertEquals(usuario.getEmail(), usuarioLogado.getEmail());
        Assert.assertEquals(usuario.getSenha(), usuarioLogado.getSenha());
    }

    @Test
    public void loginUsuarioNaoCadastradoTest() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("maria@teste.com.br");
        usuario.setUser("Maria");
        usuario.setSenha("1112222");

        Usuario usuarioLogado = this.serviceUsuario.loginUser(usuario.getUser(), usuario.getSenha());
        Assert.assertNull(usuarioLogado);
    }
}
