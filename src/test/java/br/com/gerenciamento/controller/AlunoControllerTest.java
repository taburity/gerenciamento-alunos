package br.com.gerenciamento.controller;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceAluno serviceAluno;

    @Test
    public void pesquisarAlunoNomeVazio() throws Exception {

        Mockito.when(serviceAluno.findAll()).thenReturn(List.of(
             new Aluno(),
                new Aluno()
        ));

        mockMvc.perform(post("/pesquisar-aluno")
             .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"));
    }

    @Test
    public void pesquisarAlunoPorNome() throws Exception {

        Aluno aluno = new Aluno();
        aluno.setNome("Pedro");

        Mockito.when(serviceAluno.findByNomeContainingIgnoreCase("Pedro"))
             .thenReturn(List.of(aluno));

        mockMvc.perform(post("/pesquisar-aluno")
             .param("nome", "Pedro"))
             .andExpect(status().isOk())
             .andExpect(model().attributeExists("ListaDeAlunos"));
    }

    @Test
    public void abrirFormularioAluno() throws Exception {

        mockMvc.perform(get("/inserirAlunos"))
             .andExpect(status().isOk())
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void listarAlunos() throws Exception {

        Mockito.when(serviceAluno.findAll()).thenReturn(List.of(
                new Aluno(),
                new Aluno()
        ));

     mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"));
    }
    
}