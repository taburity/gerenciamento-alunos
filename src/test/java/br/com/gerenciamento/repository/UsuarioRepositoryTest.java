package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("testerepo@ufape.edu.br");
        usuario.setUser("usuarioRepo");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("testerepo@ufape.edu.br");
        Assertions.assertNotNull(encontrado);
        Assertions.assertEquals("usuarioRepo", encontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("loginrepo@ufape.edu.br");
        usuario.setUser("adminteste");
        usuario.setSenha("senhasegura");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("adminteste", "senhasegura");
        Assertions.assertNotNull(logado);
    }

    @Test
    public void findByEmailInexistente() {
        Usuario encontrado = this.usuarioRepository.findByEmail("naoexiste@ufape.edu.br");
        Assertions.assertNull(encontrado);
    }

    @Test
    public void buscarLoginIncorreto() {
        Usuario logado = this.usuarioRepository.buscarLogin("adminteste", "senhaerrada");
        Assertions.assertNull(logado);
    }
}