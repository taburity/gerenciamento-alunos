package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveBuscarUsuarioPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("busca@gmail.com");
        usuario.setUser("userBusca");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("busca@gmail.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userBusca", encontrado.getUser());
    }

    @Test
    public void deveRetornarNuloAoBuscarEmailInexistente() {
        Usuario encontrado = usuarioRepository.findByEmail("naoexiste@gmail.com");
        Assert.assertNull(encontrado);
    }

    @Test
    public void deveBuscarUsuarioPorLoginESenha() {
        Usuario usuario = new Usuario();
        usuario.setEmail("loginrepo@gmail.com");
        usuario.setUser("repoUser");
        usuario.setSenha("senhaRepo");
        usuarioRepository.save(usuario);

        Usuario logado = usuarioRepository.buscarLogin("repoUser", "senhaRepo");
        Assert.assertNotNull(logado);
        Assert.assertEquals("loginrepo@gmail.com", logado.getEmail());
    }

    @Test
    public void deveRetornarNullSeLoginOuSenhaInvalidos() {
        Usuario usuario = new Usuario();
        usuario.setEmail("invalido@gmail.com");
        usuario.setUser("userCerto");
        usuario.setSenha("senhaCerta");
        usuarioRepository.save(usuario);

        Usuario logado = usuarioRepository.buscarLogin("userCerto", "senhaErrada");
        Assert.assertNull(logado);
    }
}
