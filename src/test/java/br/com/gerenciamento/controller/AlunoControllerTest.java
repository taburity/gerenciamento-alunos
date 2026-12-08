package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.hamcrest.Matchers;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void getAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Juliana Pereira");
        alunoAtivo.setMatricula("2026201");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Marcos Souza");
        alunoInativo.setMatricula("2026202");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoInativo);

        this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", Matchers.hasSize(1)));
    }

    @Test
    public void postInsertAlunosValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Thiago Nogueira")
                        .param("matricula", "2026203")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertEquals(1, this.alunoRepository.findAll().size());
    }

    @Test
    public void postInsertAlunosComErroValidacao() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Ana") // inválido: menor que 5 caracteres
                        .param("matricula", "2026204")
                        .param("curso", "ENFERMAGEM")
                        .param("status", "ATIVO")
                        .param("turno", "MATUTINO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"));

        Assert.assertEquals(0, this.alunoRepository.findAll().size());
    }

    @Test
    public void postPesquisarAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Patricia Gomes");
        aluno.setMatricula("2026205");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(aluno);

        this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "Patricia"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", Matchers.hasSize(1)));
    }
}