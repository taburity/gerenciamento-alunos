package br.com.gerenciamento.repository;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

  @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNome("Admin");
        usuario.setEmail("admin@repo.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setNome("Buscar");
        usuario.setEmail("buscar@repo.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Optional<Usuario> encontrado = usuarioRepository.findById(salvo.getId());

        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("buscar@repo.com", encontrado.get().getEmail());
    }

    @Test
    public void buscarUsuarioPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setNome("Email");
        usuario.setEmail("email@repo.com");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        Optional<Usuario> encontrado = usuarioRepository.findByEmail("email@repo.com");

        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Email", encontrado.get().getNome());
    }

    @Test
    public void buscarTodosUsuarios() {
        Usuario usuario1 = new Usuario();
        usuario1.setNome("U1");
        usuario1.setEmail("u1@repo.com");
        usuario1.setSenha("123456");

        Usuario usuario2 = new Usuario();
        usuario2.setNome("U2");
        usuario2.setEmail("u2@repo.com");
        usuario2.setSenha("654321");

        usuarioRepository.save(usuario1);
        usuarioRepository.save(usuario2);

        List<Usuario> usuarios = usuarioRepository.findAll();

        Assert.assertTrue(usuarios.size() >= 2);
    }
}
