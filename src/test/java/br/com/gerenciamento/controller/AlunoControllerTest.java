package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void retornarListagemCompletaAlunos() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    void pesquisarAluno() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", "bruno"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    void retornarListaVaziaNomeInxistente() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", "NomeInexistente"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    void retornarAlunosSemParametro() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }
}