package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.service.ServiceAluno;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.List;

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
    ServiceAluno serviceAluno;

    @Autowired
    AlunoRepository alunoRepository;

    @Test
    public void testInserirAlunoComSucesso() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Kaladin Stormblessed")
                        .param("matricula", "2026001")
                        .param("curso", Curso.INFORMATICA.name())
                        .param("turno", Turno.NOTURNO.name())
                        .param("status", Status.ATIVO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("Kaladin Stormblessed");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertEquals("2026001", encontrados.get(0).getMatricula());
    }

    @Test
    public void testListaAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Kaladin");
        alunoAtivo.setMatricula("2026201");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setStatus(Status.ATIVO);
        serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Dalinar");
        alunoInativo.setMatricula("2026202");
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setTurno(Turno.MATUTINO);
        alunoInativo.setStatus(Status.INATIVO);
        serviceAluno.save(alunoInativo);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"));
    }

    @Test
    public void testRemoverAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Shallan");
        aluno.setMatricula("2026102");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/remover/{id}", aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertEquals(0, alunoRepository.findByNomeContainingIgnoreCase("Shallan").size());
    }

    @Test
    public void testPesquisarAlunoPorNome() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Adolin Kolin");
        aluno.setMatricula("2026103");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "adolin"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"));
    }
}
