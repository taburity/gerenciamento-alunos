package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;


    @Test
    public void buscarLoginComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste.login@email.com");
        usuario.setUser("ArthurLogin");
        usuario.setSenha("senhaSegura123");
        this.usuarioRepository.save(usuario);

        Usuario usuarioLogado = this.usuarioRepository.buscarLogin("ArthurLogin", "senhaSegura123");

        // Verifica se o método realmente encontrou o usuário e o retornou
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("ArthurLogin", usuarioLogado.getUser());
    }

    
    // TESTE #2 - Salvar Usuário


    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("salvar@email.com");
        usuario.setUser("Maria");
        usuario.setSenha("123456");

        Usuario salvo = this.usuarioRepository.save(usuario);

        // Verifica se foi salvo e recebeu um ID gerado pelo banco
        Assert.assertNotNull(salvo.getId());
    }

    
    // TESTE #3 - Buscar por ID
    
    @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("buscar@email.com");
        usuario.setUser("Joao");
        usuario.setSenha("123456");

        Usuario salvo = this.usuarioRepository.save(usuario);

        // Busca pelo ID gerado
        Optional<Usuario> retornado = this.usuarioRepository.findById(salvo.getId());

        // Verifica se o usuário existe no banco e se o e-mail está correto
        Assert.assertTrue(retornado.isPresent());
        Assert.assertEquals("buscar@email.com", retornado.get().getEmail());
    }

    
    // TESTE #4 - Deletar Usuário
    
    
    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar@email.com");
        usuario.setUser("Pedro");
        usuario.setSenha("123456");

        Usuario salvo = this.usuarioRepository.save(usuario);
        Long id = salvo.getId();

        // Deleta o usuário do banco
        this.usuarioRepository.deleteById(id);

        // Tenta buscar o usuário deletado
        Optional<Usuario> retornado = this.usuarioRepository.findById(id);

        // Verifica se ele realmente não existe mais no banco
        Assert.assertFalse(retornado.isPresent());
    }
}