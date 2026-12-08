package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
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

    @Test
    public void getAlunosAtivosDeveRetornarViewEListaDeAtivos() throws Exception {
        Aluno ativo = new Aluno();
        ativo.setNome("Lucas Ferreira");
        ativo.setMatricula("202601");
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setTurno(Turno.NOTURNO);
        ativo.setStatus(Status.ATIVO);
        serviceAluno.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Carla Monteiro");
        inativo.setMatricula("202602");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        serviceAluno.save(inativo);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos",
                        hasItem(hasProperty("nome", is("Lucas Ferreira")))))
                .andExpect(model().attribute("alunosAtivos",
                        not(hasItem(hasProperty("nome", is("Carla Monteiro"))))));
    }

    @Test
    public void postInsertAlunosDeveSalvarERedirecionar() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Patricia Souza")
                        .param("matricula", "202603")
                        .param("curso", Curso.ADMINISTRACAO.name())
                        .param("turno", Turno.NOTURNO.name())
                        .param("status", Status.ATIVO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    public void getAlunosAdicionadosDeveRetornarListaCompleta() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Thiago Ribeiro");
        aluno.setMatricula("202604");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(model().attribute("alunosList",
                        hasItem(hasProperty("nome", is("Thiago Ribeiro")))));
    }

    @Test
    public void getAlunosInativosDeveRetornarViewEListaDeInativos() throws Exception {
        Aluno inativo = new Aluno();
        inativo.setNome("Bruna Tavares");
        inativo.setMatricula("202605");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        serviceAluno.save(inativo);

        mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attributeExists("alunosInativos"))
                .andExpect(model().attribute("alunosInativos",
                        hasItem(hasProperty("nome", is("Bruna Tavares")))));
    }
}