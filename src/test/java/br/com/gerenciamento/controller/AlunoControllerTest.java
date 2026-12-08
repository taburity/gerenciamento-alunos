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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    @Test
    @SuppressWarnings("unchecked")
    public void listarAlunosAtivos() throws Exception {
        Aluno ativo = new Aluno();
        ativo.setNome("Beatriz Souza");
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setTurno(Turno.MATUTINO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("202620");
        this.serviceAluno.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Rafael Torres");
        inativo.setCurso(Curso.DIREITO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("202621");
        this.serviceAluno.save(inativo);

        MvcResult result = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> alunosAtivos = (List<Aluno>) result.getModelAndView().getModel().get("alunosAtivos");
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals("Beatriz Souza", alunosAtivos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Gabriel Mendes")
                        .param("curso", "INFORMATICA")
                        .param("matricula", "202699")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertEquals(1, alunos.size());
        Assert.assertEquals("Gabriel Mendes", alunos.get(0).getNome());
    }

    @Test
    public void inserirAlunoInvalidoRetornaFormulario() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Ab")
                        .param("curso", "DIREITO")
                        .param("matricula", "12")
                        .param("turno", "MATUTINO")
                        .param("status", "ATIVO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().hasErrors());

        Assert.assertTrue(this.serviceAluno.findAll().isEmpty());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void pesquisarAlunoPorNome() throws Exception {
        Aluno aluna1 = new Aluno();
        aluna1.setNome("Mariana Silva");
        aluna1.setCurso(Curso.ENFERMAGEM);
        aluna1.setTurno(Turno.MATUTINO);
        aluna1.setStatus(Status.ATIVO);
        aluna1.setMatricula("202622");
        this.serviceAluno.save(aluna1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Thiago Rocha");
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("202623");
        this.serviceAluno.save(aluno2);

        MvcResult result = this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "mariana"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andReturn();

        List<Aluno> encontrados = (List<Aluno>) result.getModelAndView().getModel().get("ListaDeAlunos");
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Mariana Silva", encontrados.get(0).getNome());
    }
}
