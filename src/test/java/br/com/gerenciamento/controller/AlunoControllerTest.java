package br.com.gerenciamento.controller;

import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void statusListaAlunos() throws Exception {
        this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"));
    }

    @Test
    public void inserirAluno() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                .param("nome", "José Pedro")
                .param("turno", "NOTURNO")
                .param("curso", "ADMINISTRACAO")
                .param("status", "ATIVO")
                .param("matricula", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/alunos-adicionados"));
    }

    @Test
    public void paginaAlunosInativos() throws Exception {
        this.mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosInativos"));
    }

    @Test
    public void pesquisarAluno() throws Exception {
        this.mockMvc.perform(post("/pesquisar-aluno")
                .param("nome", "Marcos"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"));
    }
}
