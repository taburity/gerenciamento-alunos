package com.ufape.gerenciamento_alunos.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufape.gerenciamento_alunos.model.Usuario;
import com.ufape.gerenciamento_alunos.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Teste de Integração #3 e #4: UsuarioControllerTest
 * Testa a integração completa do controlador de usuários com o banco de dados
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Testes de Integração - UsuarioController")
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    void setUp() {
        usuarioRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um novo usuário via API")
    void deveCriarNovoUsuarioViaAPI() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUsername("novousuario");
        usuario.setSenha("senha123");
        usuario.setEmail("novousuario@ufape.edu.br");
        usuario.setPerfil("ALUNO");

        mockMvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.username").value("novousuario"))
                .andExpect(jsonPath("$.email").value("novousuario@ufape.edu.br"))
                .andExpect(jsonPath("$.perfil").value("ALUNO"));
    }

    @Test
    @DisplayName("Deve retornar erro ao criar usuário com username duplicado")
    void deveRetornarErroAoCriarUsuarioComUsernameDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUsername("usuarioduplicado");
        usuario1.setSenha("senha123");
        usuario1.setEmail("usuario1@ufape.edu.br");
        usuario1.setPerfil("ALUNO");
        usuarioRepository.save(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUsername("usuarioduplicado");
        usuario2.setSenha("outraSenha");
        usuario2.setEmail("usuario2@ufape.edu.br");
        usuario2.setPerfil("PROFESSOR");

        mockMvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario2)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve listar todos os usuários via API")
    void deveListarTodosOsUsuariosViaAPI() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUsername("usuario1");
        usuario1.setSenha("senha1");
        usuario1.setEmail("usuario1@ufape.edu.br");
        usuario1.setPerfil("ALUNO");

        Usuario usuario2 = new Usuario();
        usuario2.setUsername("usuario2");
        usuario2.setSenha("senha2");
        usuario2.setEmail("usuario2@ufape.edu.br");
        usuario2.setPerfil("PROFESSOR");

        usuarioRepository.save(usuario1);
        usuarioRepository.save(usuario2);

        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].username").value("usuario1"))
                .andExpect(jsonPath("$[1].username").value("usuario2"));
    }

    @Test
    @DisplayName("Deve buscar usuário por ID via API")
    void deveBuscarUsuarioPorIdViaAPI() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUsername("testebusca");
        usuario.setSenha("senha123");
        usuario.setEmail("testebusca@ufape.edu.br");
        usuario.setPerfil("ALUNO");
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        mockMvc.perform(get("/api/usuarios/" + usuarioSalvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("testebusca"))
                .andExpect(jsonPath("$.email").value("testebusca@ufape.edu.br"));
    }

    @Test
    @DisplayName("Deve retornar 404 ao buscar usuário inexistente")
    void deveRetornar404AoBuscarUsuarioInexistente() throws Exception {
        mockMvc.perform(get("/api/usuarios/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve deletar usuário via API")
    void deveDeletarUsuarioViaAPI() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUsername("testedelete");
        usuario.setSenha("senha123");
        usuario.setEmail("testedelete@ufape.edu.br");
        usuario.setPerfil("ALUNO");
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        mockMvc.perform(delete("/api/usuarios/" + usuarioSalvo.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/usuarios/" + usuarioSalvo.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve realizar login com credenciais corretas")
    void deveRealizarLoginComCredenciaisCorretas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUsername("userlogin");
        usuario.setSenha("senhaCorreta");
        usuario.setEmail("userlogin@ufape.edu.br");
        usuario.setPerfil("ALUNO");
        usuarioRepository.save(usuario);

        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "userlogin");
        credentials.put("senha", "senhaCorreta");

        mockMvc.perform(post("/api/usuarios/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(credentials)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sucesso").value(true))
                .andExpect(jsonPath("$.mensagem").value("Login realizado com sucesso"));
    }

    @Test
    @DisplayName("Deve falhar no login com senha incorreta")
    void deveFalharNoLoginComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUsername("userlogin2");
        usuario.setSenha("senhaCorreta");
        usuario.setEmail("userlogin2@ufape.edu.br");
        usuario.setPerfil("ALUNO");
        usuarioRepository.save(usuario);

        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "userlogin2");
        credentials.put("senha", "senhaErrada");

        mockMvc.perform(post("/api/usuarios/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(credentials)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.sucesso").value(false))
                .andExpect(jsonPath("$.mensagem").value("Credenciais inválidas"));
    }
}