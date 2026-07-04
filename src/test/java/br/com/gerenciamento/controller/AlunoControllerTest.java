package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Before
    public void setUp() {
        Aluno aluno = new Aluno();
        aluno.setNome("Alexandre Teste");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setMatricula("12345");
        aluno.setStatus(Status.ATIVO);
        this.serviceAluno.save(aluno);
    }

    @Test
    public void pesquisarAlunoNomeVazio() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.post("/pesquisar-aluno")
                .param("nome", ""))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("ListaDeAlunos"))
                .andExpect(MockMvcResultMatchers.view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    public void retornarFormularioInserirAlunos() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/inserirAlunos"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"))
                .andExpect(MockMvcResultMatchers.view().name("Aluno/formAluno"));
    }

    @Test
    public void listarAlunosAdicionados() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/alunos-adicionados"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("alunosList"))
                .andExpect(MockMvcResultMatchers.view().name("Aluno/listAlunos"));
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/alunos-ativos"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("alunosAtivos"))
                .andExpect(MockMvcResultMatchers.view().name("Aluno/alunos-ativos"));
    }
}