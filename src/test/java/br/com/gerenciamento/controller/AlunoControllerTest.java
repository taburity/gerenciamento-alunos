package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private MockMvc mockMvc;

    @Before
    public void antesDeCadaTeste() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        limparTabelaAluno();
    }

    @After
    public void depoisDeCadaTeste() {
        limparTabelaAluno();
    }

    private void limparTabelaAluno() {
        this.jdbcTemplate.execute("TRUNCATE TABLE aluno RESTART IDENTITY AND COMMIT NO CHECK");
    }

    private static Aluno novoAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void getAlunosAtivosRetornaViewEListaApenasDeAlunosAtivos() throws Exception {
        Aluno ativo = this.alunoRepository.save(novoAluno("Ana Beatriz", "M001", Status.ATIVO));
        this.alunoRepository.save(novoAluno("Bruno Costa", "M002", Status.INATIVO));

        MvcResult resultado = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        @SuppressWarnings("unchecked")
        List<Aluno> alunosAtivos = (List<Aluno>) resultado.getModelAndView().getModel().get("alunosAtivos");
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals(ativo.getId(), alunosAtivos.get(0).getId());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    public void postInsertAlunosComDadosValidosSalvaERedirecionaParaListagem() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Gabriel Rocha")
                        .param("matricula", "M010")
                        .param("curso", Curso.INFORMATICA.name())
                        .param("turno", Turno.MATUTINO.name())
                        .param("status", Status.ATIVO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> salvos = this.alunoRepository.findAll();
        Assert.assertEquals(1, salvos.size());
        Assert.assertEquals("Gabriel Rocha", salvos.get(0).getNome());
        Assert.assertEquals("M010", salvos.get(0).getMatricula());
        Assert.assertEquals(Status.ATIVO, salvos.get(0).getStatus());
    }

    @Test
    public void postInsertAlunosComNomeInvalidoNaoSalvaEVoltaParaOFormulario() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Ana")
                        .param("matricula", "M011")
                        .param("curso", Curso.INFORMATICA.name())
                        .param("turno", Turno.MATUTINO.name())
                        .param("status", Status.ATIVO.name()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));

        Assert.assertEquals(0, this.alunoRepository.count());
    }

    @Test
    public void getRemoverAlunoExcluiERedirecionaParaListagem() throws Exception {
        Aluno aluno = this.alunoRepository.save(novoAluno("Carla Dias", "M003", Status.ATIVO));

        this.mockMvc.perform(get("/remover/{id}", aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertTrue(this.alunoRepository.findById(aluno.getId()).isEmpty());
    }
}
