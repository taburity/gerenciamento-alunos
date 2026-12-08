package br.com.gerenciamento.controller;

import static org.hamcrest.Matchers.hasSize;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ana Beatriz");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("101010");
        this.serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Bruno Santos");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("202020");
        this.serviceAluno.save(alunoInativo);

        this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasSize(1)));
    }

    @Test
    public void inserirAlunoComSucesso() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Carlos Eduardo")
                        .param("matricula", "123456")
                        .param("curso", "INFORMATICA")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertEquals(1, this.serviceAluno.findAll().size());
        Assert.assertEquals("Carlos Eduardo", this.serviceAluno.findAll().get(0).getNome());
    }

    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Henrique");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("303030");
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(get("/remover/" + aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertTrue(this.serviceAluno.findAll().isEmpty());
    }

    @Test
    public void pesquisarAlunoPorNome() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Lucas Ferreira");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.ENFERMAGEM);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("404040");
        this.serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Mariana Costa");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.BIOMEDICINA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("505050");
        this.serviceAluno.save(aluno2);

        this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "lucas"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));
    }
}