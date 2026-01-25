package br.com.gerenciamento.controller;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;

import br.com.gerenciamento.repository.AlunoRepository;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void deveAbrirFormularioAluno() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/inserirAlunos"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/formAluno"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"));
    }

    @Test
    public void deveEnviarFormularioAluno() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/InsertAlunos")
                .param("nome", "Jonh Doe")
                .param("matricula", "123456")
                .param("curso", "INFORMATICA")
                .param("status", "ATIVO")
                .param("turno", "NOTURNO"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/alunos-adicionados"));

        Assert.assertEquals(this.alunoRepository.count(), 1);
    }

    @Test
    public void naoDeveRedirecionarFormularioInvalido() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/InsertAlunos")
                .param("nome", "Jonh Doe")
                .param("matricula", "1")
                .param("curso", "INFORMATICA")
                .param("status", "ATIVO")
                .param("turno", "NOTURNO"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/formAluno"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"));
    }

    @Test
    public void deveAbrirListaAlunosAdicionados() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/alunos-adicionados"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/listAlunos"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("alunosList"));
    }
}
