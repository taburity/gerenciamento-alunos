package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void buscarPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("carlos.almeida@gmail.com");
        usuario.setUser("carlos.adm");
        usuario.setSenha("senhaForte123");
        usuarioRepository.save(usuario);

        Usuario retorno = usuarioRepository.findByEmail("carlos.almeida@gmail.com");
        Assert.assertNotNull(retorno);
        Assert.assertEquals("carlos.adm", retorno.getUser());
    }

    @Test
    public void buscarPorLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("ana.souza@yahoo.com");
        usuario.setUser("ana_rh");
        usuario.setSenha("1234");
        usuarioRepository.save(usuario);

        // Corrigido: Agora passamos user E senha
        Usuario retorno = usuarioRepository.buscarLogin("ana_rh", "1234");
        Assert.assertNotNull(retorno);
    }

    @Test
    public void buscarLoginSenha() {
        Usuario usuario = new Usuario();
        usuario.setEmail("marcos.dev@outlook.com");
        usuario.setUser("marcosdev");
        usuario.setSenha("java2025");
        usuarioRepository.save(usuario);

        Usuario retorno = usuarioRepository.buscarLogin("marcosdev", "java2025");
        Assert.assertNotNull(retorno);
    }

    @Test
    public void buscarLoginSenhaErrada() {
        Usuario usuario = new Usuario();
        usuario.setEmail("julia.teste@bol.com.br");
        usuario.setUser("julia.vendas");
        usuario.setSenha("vendas123");
        usuarioRepository.save(usuario);

        Usuario retorno = usuarioRepository.buscarLogin("julia.vendas", "senhaErrada");
        Assert.assertNull(retorno);
    }
}