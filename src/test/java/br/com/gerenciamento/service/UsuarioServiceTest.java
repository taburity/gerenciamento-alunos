package br.com.gerenciamento.service;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

  @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setNome("Admin");
        usuario.setEmail("admin@email.com");
        usuario.setSenha("123456");

        Usuario usuarioSalvo = this.serviceUsuario.save(usuario);

        Assert.assertNotNull(usuarioSalvo.getId());
        Assert.assertEquals("admin@email.com", usuarioSalvo.getEmail());
    }

  @Test
    public void salvarUsuarioSemEmail() {
        Usuario usuario = new Usuario();
        usuario.setNome("João");
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.save(usuario);
        });
    }

  @Test
    public void salvarUsuarioComEmailDuplicado() {
        Usuario usuario1 = new Usuario();
        usuario1.setNome("Maria");
        usuario1.setEmail("duplicado@email.com");
        usuario1.setSenha("123456");
        this.serviceUsuario.save(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setNome("Carlos");
        usuario2.setEmail("duplicado@email.com");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.save(usuario2);
        });
    }

  @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setNome("Teste");
        usuario.setEmail("buscar@email.com");
        usuario.setSenha("123456");

        Usuario salvo = this.serviceUsuario.save(usuario);

        Usuario retorno = this.serviceUsuario.getById(salvo.getId());

        Assert.assertEquals("buscar@email.com", retorno.getEmail());
    }
  
}
