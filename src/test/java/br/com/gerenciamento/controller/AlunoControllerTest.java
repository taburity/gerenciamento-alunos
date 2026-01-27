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
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void inserirAluno_DeveSalvarERedirecionar() throws Exception {

        mockMvc.perform(post("/InsertAlunos")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("nome", "Lucas Silva")
                        .param("curso", "DIREITO")
                        .param("matricula", "123456")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/alunos-adicionados"))
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    public void listagemAlunos_DeveRetornarViewComLista() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Beatriz");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setMatricula("987654");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(model().attribute("alunosList", hasSize(1)));
    }

    @Test
    public void editar_DeveRetornarViewComDadosDoAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Carlos");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setMatricula("111222");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/editar/" + aluno.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/editar"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(model().attribute("aluno", notNullValue()));
    }

    @Test
    public void removerAluno_DeveDeletarERedirecionar() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Deletavel");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setMatricula("333333");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.INATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/remover/" + aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/alunos-adicionados"));
    }
}