package br.com.gerenciamento.controller;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    
    // TESTE #1 -  Login com credenciais inválidas
        
    @Test
    public void loginComCredenciaisInvalidas() throws Exception {
        // Simula o preenchimento do formulário de login com dados errados
        MvcResult result = this.mockMvc.perform(post("/login")
                .param("email", "emailErrado@email.com")
                .param("senha", "senhaErrada"))
                .andReturn();

        // Pega a URL para a qual o controller tentou redirecionar (se houver)
        String redirecionamento = result.getResponse().getRedirectedUrl();
        
        // Garante que o usuário NÃO foi enviado para a área logada (/index)
        Assert.assertNotEquals("/index", redirecionamento);
    }

    
    // TESTE #2 - Acessar a raiz do sistema
    
    @Test
    public void acessarPaginaRaiz() throws Exception {
        // Verifica se a rota principal (geralmente a tela de login) está funcionando
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }

        
    // TESTE #3 - Acessar página de cadastro de usuário
        
    @Test
    public void acessarPaginaDeCadastro() throws Exception {
        // Verifica se a tela de criar conta carrega sem erros
        this.mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk());
    }

        
    // TESTE #4 - Validação de rota inexistente (404)
    
    @Test
    public void testarRotaInexistente() throws Exception {
        // Verifica se o sistema retorna 404 para uma rota que não existe
        this.mockMvc.perform(get("/rota-que-nao-existe-no-sistema-123"))
                .andExpect(status().isNotFound());
    }
}