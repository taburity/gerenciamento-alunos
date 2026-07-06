package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testInsertAlunos() throws Exception {
        mockMvc.perform(get("/inserirAlunos"))
               .andExpect(status().isOk())
               .andExpect(view().name("Aluno/formAluno"));
    }

    @Test
    public void testListagemAlunos() throws Exception {
        mockMvc.perform(get("/alunos-adicionados"))
               .andExpect(status().isOk())
               .andExpect(view().name("Aluno/listAlunos"));
    }

    @Test
    public void testPesquisarAluno() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", ""))
               .andExpect(status().isOk())
               .andExpect(view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    public void testInserirAlunoPost() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Lucas Silva")
                .param("turno", "MATUTINO")
                .param("curso", "ADMINISTRACAO")
                .param("status", "ATIVO")
                .param("matricula", "123456"))
               .andExpect(status().is3xxRedirection())
               .andExpect(view().name("redirect:/alunos-adicionados"));
    }
}
