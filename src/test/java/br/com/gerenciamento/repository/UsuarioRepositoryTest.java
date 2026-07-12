package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveBuscarUsuarioParaLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("usuarioTeste"); 
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("usuarioTeste", "123456");
        Assert.assertNotNull(encontrado);
    }

    @Test
    public void deveRetornarNuloSeSenhaIncorretaNaBuscaDeLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste2@email.com");
        usuario.setUser("usuarioLogin"); 
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("usuarioLogin", "senhaErrada");
        Assert.assertNull(encontrado);
    }
}