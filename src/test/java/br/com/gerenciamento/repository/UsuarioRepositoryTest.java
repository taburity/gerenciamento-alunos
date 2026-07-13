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
    public void buscarLoginComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo_user@ufape.edu.br");
        usuario.setUser("repouser");
        usuario.setSenha("senhaRepo123"); // Note que na camada de repository a senha é gravada pura ou já criptografada, testamos a correspondência direta
        this.usuarioRepository.save(usuario);

        // Obrigatório: Testar o método buscarLogin()
        Usuario encontrado = this.usuarioRepository.buscarLogin("repouser", "senhaRepo123");
        
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("repo_user@ufape.edu.br", encontrado.getEmail());
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@ufape.edu.br");
        usuario.setUser("user_valido");
        usuario.setSenha("123");
        this.usuarioRepository.save(usuario);

        // Tenta buscar com a senha errada
        Usuario encontrado = this.usuarioRepository.buscarLogin("user_valido", "senha_errada");
        Assert.assertNull(encontrado);
    }

    @Test
    public void findByEmailComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("busca_email@ufape.edu.br");
        usuario.setUser("emailuser");
        usuario.setSenha("abc");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("busca_email@ufape.edu.br");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("emailuser", encontrado.getUser());
    }

    @Test
    public void buscarEmailInexistente() {
        Usuario encontrado = this.usuarioRepository.findByEmail("nao_existe@ufape.edu.br");
        Assert.assertNull(encontrado);
    }
}