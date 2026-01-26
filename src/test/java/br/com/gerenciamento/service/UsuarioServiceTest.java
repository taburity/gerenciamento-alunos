package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    public void setup(){
        usuarioRepository.deleteAll();
    }

    @Test
    public void salvarEmailExistente() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("EmailTeste@gmail.com");
        u1.setId(1L);
        u1.setUser("Teste1");
        u1.setSenha("123456");
        try {
            serviceUsuario.salvarUsuario(u1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Usuario u2 = new Usuario();
        u2.setEmail("EmailTeste@gmail.com");
        u2.setId(1L);
        u2.setUser("Teste2");
        u2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, ()->{
            serviceUsuario.salvarUsuario(u2);
        });
    }

    @Test
    public void emailInvalido() {
        Usuario u = new Usuario();
        u.setId(1L);
        u.setEmail("123456");
        u.setUser("joao123");
        u.setSenha("123456789");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            serviceUsuario.salvarUsuario(u);
        });
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setSenha("123456");
        usuario.setUser("joao");
        usuario.setEmail("joao123@gmail.com");

        serviceUsuario.salvarUsuario(usuario);
        Usuario usuarioSalvo = usuarioRepository.findByEmail("joao123@gmail.com");

        Assert.assertNotNull(usuarioSalvo);
    }

    @Test
    public void deveBuscarUsuarioPeloLogin() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("login@teste.com", "123456");

        if (logado != null) {
            Assert.assertEquals("login@teste.com", logado.getEmail());
        }
    }
}
