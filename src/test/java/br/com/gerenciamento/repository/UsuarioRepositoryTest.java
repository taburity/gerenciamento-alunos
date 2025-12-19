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

    // --- TESTE 1: Salvar Usuário ---
    @Test
    public void testSalvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("salvar@teste.com");
        usuario.setUser("user.salvar"); 
        usuario.setSenha("123456");
        
        this.usuarioRepository.save(usuario);
        
        Assert.assertNotNull(usuario.getId());
    }

    // --- TESTE 2: Buscar por Email ---
    @Test
    public void testFindByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("email@teste.com");
        usuario.setUser("user.email");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario usuarioRetorno = this.usuarioRepository.findByEmail("email@teste.com");
        
        Assert.assertNotNull(usuarioRetorno);
        Assert.assertEquals("user.email", usuarioRetorno.getUser());
    }

    // --- TESTE 3: Buscar Login (Cenário de Sucesso) ---
    @Test
    public void testBuscarLoginSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("user.login");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario usuarioLogado = this.usuarioRepository.buscarLogin("user.login", "senha123");
        
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("login@teste.com", usuarioLogado.getEmail());
    }

    // --- TESTE 4: Buscar Login (Cenário de Erro/Não Encontrado) ---
    @Test
    public void testBuscarLoginFalha() {
        Usuario usuario = new Usuario();
        usuario.setEmail("falha@teste.com");
        usuario.setUser("user.falha");
        usuario.setSenha("senhaCerta");
        this.usuarioRepository.save(usuario);

        Usuario usuarioLogado = this.usuarioRepository.buscarLogin("user.falha", "senhaErrada");
        
        Assert.assertNull(usuarioLogado); // Deve retornar nulo
    }
}