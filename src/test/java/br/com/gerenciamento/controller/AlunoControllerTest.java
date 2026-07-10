package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private AlunoController alunoController;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(this.alunoController).build();
    }

    @Test
    public void retornarInserirAlunosForm() throws Exception {
        this.mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk());
    }

    @Test
    public void retornarListagemAlunos() throws Exception {
        this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk());
    }

    @Test
    public void cadastrarAlunoValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Juarez Silva")
                .param("matricula", "987654")
                .param("curso", "INFORMATICA")
                .param("turno", "NOTURNO")
                .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    public void pesquisarAlunoComNomeVazio() throws Exception {
        this.mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", ""))
                .andExpect(status().isOk());
    }
}