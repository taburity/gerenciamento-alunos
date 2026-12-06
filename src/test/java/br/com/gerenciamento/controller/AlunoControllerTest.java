package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, Turno turno, Curso curso, Status status, String matricula) {
        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setTurno(turno);
        aluno.setCurso(curso);
        aluno.setStatus(status);
        aluno.setMatricula(matricula);

        return aluno;
    }

    private Aluno criarAluno() {
        Aluno aluno = new Aluno();

        aluno.setNome("Ivieri");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("177771");

        return aluno;
    }

    @Test
    public void deveRetornarListaAlunosAtivos() throws Exception {
        Aluno alunoAtivo = criarAluno(
                "Manoel Gomes", Turno.NOTURNO, Curso.ADMINISTRACAO, Status.ATIVO, "911910"
        );

        Aluno alunoInativo = criarAluno(
                "Ronaldinho", Turno.MATUTINO, Curso.DIREITO, Status.INATIVO, "166661"
        );

        alunoRepository.save(alunoAtivo);

        alunoRepository.save(alunoInativo);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasSize(1)))
                .andExpect(model().attribute("alunosAtivos", contains(alunoAtivo)));
    }

    @Test
    public void deveSalvarAlunoValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Manoel Gomes")
                .param("turno", "NOTURNO")
                .param("curso", "INFORMATICA")
                .param("status", "ATIVO")
                .param("matricula", "177771"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertFalse(alunoRepository.findAll().isEmpty());
    }

    @Test
    public void naoDeveSalvarAlunoComNomeInvalido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "OI")
                .param("turno", "NOTURNO")
                .param("curso", "INFORMATICA")
                .param("status", "ATIVO")
                .param("matricula", "177771"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));

        Assert.assertTrue(alunoRepository.findAll().isEmpty());
    }

    @Test
    public void deveRemoverAlunoExistente() throws Exception {
        Aluno aluno = criarAluno();
        alunoRepository.save(aluno);

        mockMvc.perform(get("/remover/{id}", aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertTrue(alunoRepository.findAll().isEmpty());
    }
}
