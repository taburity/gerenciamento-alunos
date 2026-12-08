package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBase() {
        this.alunoRepository.deleteAll();
    }

    @Test
    @SuppressWarnings("unchecked")
    public void listarAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Alice Pereira");
        alunoAtivo.setMatricula("MAT5001");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Bruno Martins");
        alunoInativo.setMatricula("MAT5002");
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(alunoAtivo);
        this.serviceAluno.save(alunoInativo);

        MvcResult result = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> alunosAtivos = (List<Aluno>) result.getModelAndView().getModel().get("alunosAtivos");
        Assert.assertNotNull(alunosAtivos);
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals("Alice Pereira", alunosAtivos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Daniela Ribeiro")
                        .param("matricula", "MAT5003")
                        .param("curso", Curso.INFORMATICA.name())
                        .param("status", Status.ATIVO.name())
                        .param("turno", Turno.MATUTINO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertEquals(1, alunos.size());
        Assert.assertEquals("Daniela Ribeiro", alunos.get(0).getNome());
        Assert.assertEquals("MAT5003", alunos.get(0).getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunos.get(0).getCurso());
    }

    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Eduardo Nunes");
        aluno.setMatricula("MAT5004");
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(get("/remover/" + aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertTrue(this.serviceAluno.findAll().isEmpty());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void pesquisarAlunoPorNome() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Fernanda Lima");
        aluno1.setMatricula("MAT5005");
        aluno1.setCurso(Curso.ENFERMAGEM);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setTurno(Turno.MATUTINO);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Roberto Silva");
        aluno2.setMatricula("MAT5006");
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(aluno1);
        this.serviceAluno.save(aluno2);

        MvcResult result = this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "fernanda"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andReturn();

        List<Aluno> encontrados = (List<Aluno>) result.getModelAndView().getModel().get("ListaDeAlunos");
        Assert.assertNotNull(encontrados);
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Fernanda Lima", encontrados.get(0).getNome());
    }
}

