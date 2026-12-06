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
    public void findByEmailExistenteEInexistente() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo.busca@teste.com");
        usuario.setUser("repobusca");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("repo.busca@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("repobusca", encontrado.getUser());

        Usuario naoEncontrado = this.usuarioRepository.findByEmail("nao.existe@teste.com");
        Assert.assertNull(naoEncontrado);
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo.login@teste.com");
        usuario.setUser("repologin");
        usuario.setSenha("segredo");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("repologin", "segredo");
        Assert.assertNotNull(resultado);
        Assert.assertEquals("repo.login@teste.com", resultado.getEmail());
    }

    @Test
    public void buscarLoginSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo.senha@teste.com");
        usuario.setUser("reposenha");
        usuario.setSenha("correta");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("reposenha", "errada");
        Assert.assertNull(resultado);
    }

    @Test
    public void salvarEAtualizarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo.update@teste.com");
        usuario.setUser("antesupdate");
        usuario.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(usuario);

        salvo.setUser("depoisupdate");
        this.usuarioRepository.save(salvo);

        Usuario atualizado = this.usuarioRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(atualizado);
        Assert.assertEquals("depoisupdate", atualizado.getUser());
    }
}