package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import br.com.gerenciamento.repository.UsuarioRepository;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

  @Autowired
    private ServiceUsuario serviceUsuario;
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Admin");
        usuario.setEmail("admin@email.com");
        usuario.setSenha("123456");

      this.serviceUsuario.salvarUsuario(usuario);

    Assert.assertNotNull(usuario.getId());
    Assert.assertEquals("admin@email.com", usuario.getEmail());
    }

  @Test
    public void salvarUsuarioSemEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("João");
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }

  @Test
    public void salvarUsuarioComEmailDuplicado()  throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("Maria");
        usuario1.setEmail("duplicado@email.com");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUser("Carlos");
        usuario2.setEmail("duplicado@email.com");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

  @Test
  public void buscarUsuarioPorEmail() throws Exception {
    Usuario usuario = new Usuario();
    usuario.setUser("Teste");
    usuario.setEmail("buscar@email.com");
    usuario.setSenha("123456");

    this.serviceUsuario.salvarUsuario(usuario);

    Usuario retorno = this.usuarioRepository.findByEmail("buscar@email.com");

    Assert.assertNotNull(retorno);
    Assert.assertEquals("buscar@email.com", retorno.getEmail());
}
  
}
