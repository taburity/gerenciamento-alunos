package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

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

    @Autowired
    private ServiceAluno serviceAluno;

    //Teste 1: Listar alunos ativos
    @Test
    public void listarAlunosAtivos() throws Exception {

        Aluno aluno = new Aluno();
        aluno.setNome("Joao da Silva");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        MvcResult resultado = mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("alunosAtivos"));

        List<Aluno> alunos = (List<Aluno>) model.getModel()
                .get("alunosAtivos");

        Assert.assertTrue(
                alunos.stream().anyMatch(a ->
                        a.getMatricula().equals(aluno.getMatricula()))
        );
    }
    //Teste 2: Listar alunos inativos
    @Test
    public void listarAlunosInativos() throws Exception {

        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Santos");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);

        serviceAluno.save(aluno);

        MvcResult resultado = mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("alunosInativos"));

        List<Aluno> alunos = (List<Aluno>) model.getModel().get("alunosInativos");

        Assert.assertTrue(alunos.stream()
                .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula())));
    }
    //Teste 3: Listar todos os alunos
    @Test
    public void listarTodosAlunos() throws Exception {

        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Souza");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        MvcResult resultado = mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("alunosList"));

        List<Aluno> alunos = (List<Aluno>) model.getModel().get("alunosList");

        Assert.assertTrue(alunos.stream()
                .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula())));
    }

    //Teste 4: Pesquisar aluno pelo nome
    @Test
    public void pesquisarAlunoPorNome() throws Exception {

        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Almeida");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        MvcResult resultado = mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "Roberto"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("ListaDeAlunos"));

        List<Aluno> alunos = (List<Aluno>) model.getModel().get("ListaDeAlunos");

        Assert.assertTrue(alunos.stream()
                .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula())));
    }
}