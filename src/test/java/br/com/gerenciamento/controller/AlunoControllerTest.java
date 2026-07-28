package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc 
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    
    // TESTE #1 - Pesquisa com nome vazio
  
    @Test
    public void pesquisarAlunoComNomeVazio() throws Exception {
        // Envia um POST para /pesquisar-aluno com o parâmetro 'nome' vazio
        this.mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", ""))
                .andExpect(status().isOk()); // Verifica se retorna 200 OK (Listagem completa sem erros)
    }

   
    // TESTE #2 - Pesquisa com nome preenchido
    
    @Test
    public void pesquisarAlunoComNomePreenchido() throws Exception {
        this.mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", "Arthur"))
                .andExpect(status().isOk());
    }

    // TESTE #3 - Acessar página de cadastro
   
    @Test
    public void acessarPaginaDeInserirAluno() throws Exception {
        // Faz um GET na rota de inserir alunos. 
      
        this.mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk());
    }

    
    // TESTE #4 - Acessar listagem de alunos
    
    @Test
    public void acessarListagemDeAlunos() throws Exception {
        // Faz um GET na rota de listagem.
      
        this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk());
    }
}