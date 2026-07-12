package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void pesquisarAluno() throws Exception { // OBRIGATÓRIO #2
        this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"));
    }

    @Test
    public void testInserirAlunoForm() throws Exception {
        this.mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void testListagemAlunos() throws Exception {
        this.mockMvc.perform(get("/alunos-cadastrados"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"));
    }

    @Test
    public void testRemoverAlunoInexistente() throws Exception {
        this.mockMvc.perform(get("/remover/99999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-cadastrados"));
    }
}