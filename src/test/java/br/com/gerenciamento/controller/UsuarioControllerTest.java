package br.com.gerenciamento.controller;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureTestDatabase 
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;


    @Test
    void postSalvarUsuario_usuarioValido_cadastraPeloServicoERedirecionaParaRaiz() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "junit.controller@teste.com")
                        .param("user", "controller")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        // o serviço salvou o usuário (e criptografou a senha)
        Usuario salvo = usuarioRepository.findByEmail("junit.controller@teste.com");
        assertNotNull(salvo);
        assertEquals("controller", salvo.getUser());
        assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    void postSalvarUsuario_emailJaCadastrado_propagaEmailExistsException() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "junit.repetido@teste.com")
                        .param("user", "primeiro")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection());

        Exception erro = assertThrows(Exception.class, () ->
                mockMvc.perform(post("/salvarUsuario")
                        .param("email", "junit.repetido@teste.com")
                        .param("user", "segundo")
                        .param("senha", "outraSenha")));

        assertInstanceOf(EmailExistsException.class, erro.getCause());
    }

    @Test
    void getRaiz_retornaViewDeLoginComUsuarioVazio() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    void postLogin_credenciaisValidas_guardaUsuarioNaSessaoEVaiParaHome() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("junit.login@teste.com");
        usuario.setUser("logado");
        usuario.setSenha("abc123");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "logado")
                        .param("senha", "abc123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", notNullValue()));
    }

    @Test
    void postLogin_usuarioInexistente_naoCriaSessaoENaoVaiParaHome() throws Exception {
        mockMvc.perform(post("/login")
                        .param("user", "fantasma")
                        .param("senha", "qualquer"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.nullValue()));
    }
}
