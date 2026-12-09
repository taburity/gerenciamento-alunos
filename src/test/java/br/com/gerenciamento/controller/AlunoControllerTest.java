package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.service.ServiceAluno;
import org.hamcrest.Matchers;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void listarAlunosAtivos() throws Exception {
        this.alunoRepository.deleteAll();

        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ana Clara Souza");
        alunoAtivo.setMatricula("2026301");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Pedro Henrique");
        alunoInativo.setMatricula("2026302");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.serviceAluno.save(alunoInativo);

        this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", Matchers.hasSize(1)));
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        this.alunoRepository.deleteAll();

        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Rafael Oliveira")
                        .param("matricula", "2026303")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> alunos = this.serviceAluno.findByNomeContainingIgnoreCase("Rafael Oliveira");
        Assert.assertEquals(1, alunos.size());
    }

    @Test
    public void abrirFormularioInserirAlunos() throws Exception {
        this.mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void removerAlunoPorId() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Camila Martins");
        aluno.setMatricula("2026304");
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        this.serviceAluno.save(aluno);

        Long id = aluno.getId();

        this.mockMvc.perform(get("/remover/" + id))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertFalse(this.alunoRepository.findById(id).isPresent());
    }
}