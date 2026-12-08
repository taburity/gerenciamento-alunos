package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ServiceAluno serviceAluno;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Tiago Controller");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("137854");
        this.serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Renata Controller");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("1234567");
        this.serviceAluno.save(alunoInativo);

        MvcResult result = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        @SuppressWarnings("unchecked")
        List<Aluno> alunosAtivos = (List<Aluno>) result.getModelAndView().getModel().get("alunosAtivos");
        Assert.assertNotNull(alunosAtivos);
        Assert.assertTrue(alunosAtivos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
        Assert.assertTrue(alunosAtivos.stream().anyMatch(a -> a.getId().equals(alunoAtivo.getId())));
        Assert.assertFalse(alunosAtivos.stream().anyMatch(a -> a.getId().equals(alunoInativo.getId())));
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Juliana Controller")
                        .param("matricula", "4567823")
                        .param("curso", Curso.BIOMEDICINA.name())
                        .param("status", Status.ATIVO.name())
                        .param("turno", Turno.MATUTINO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("Juliana Controller");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertEquals("4567823", encontrados.get(encontrados.size() - 1).getMatricula());
    }

    @Test
    public void listarAlunosAdicionados() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Rafael Listagem");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("4567824");
        this.serviceAluno.save(aluno);

        MvcResult result = this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andReturn();

        @SuppressWarnings("unchecked")
        List<Aluno> alunosList = (List<Aluno>) result.getModelAndView().getModel().get("alunosList");
        Assert.assertNotNull(alunosList);
        Assert.assertTrue(alunosList.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Daniela Remover");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("4567825");
        this.serviceAluno.save(aluno);

        Long id = aluno.getId();

        this.mockMvc.perform(get("/remover/" + id))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(id);
        });
    }
}
