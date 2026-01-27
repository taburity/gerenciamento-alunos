package br.com.gerenciamento.controller;

import org.hamcrest.Matchers;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.NoSuchElementException;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;

import jakarta.transaction.Transactional;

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
    public void testDeveListarApenasAlunosAtivos() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardo");
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("111");
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardão");
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("222");
        serviceAluno.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("Ricardinho");
        aluno3.setCurso(Curso.BIOMEDICINA);
        aluno3.setTurno(Turno.NOTURNO);
        aluno3.setStatus(Status.ATIVO);
        aluno3.setMatricula("333");
        serviceAluno.save(aluno3);

        mockMvc.perform(get("/alunos-ativos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/alunos-ativos"))
            .andExpect(model().attribute("alunosAtivos", 
                Matchers.everyItem(Matchers.hasProperty("status", Matchers.is(Status.ATIVO))))
        );
    }

    @Test
    public void testDeveRemoverAluno() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardo");
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("111");
        serviceAluno.save(aluno1);

        mockMvc.perform(get("/remover/" + aluno1.getId()))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/alunos-adicionados"));
        
        Assert.assertThrows(NoSuchElementException.class, () -> {
            serviceAluno.getById(aluno1.getId());
        });
    }

    @Test
    public void testDevePesquisarAlunoPorNome() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardo Ricardinho");
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("111");
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardo Ricardão");
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("222");
        serviceAluno.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("João Joãozinho");
        aluno3.setCurso(Curso.BIOMEDICINA);
        aluno3.setTurno(Turno.NOTURNO);
        aluno3.setStatus(Status.ATIVO);
        aluno3.setMatricula("333");
        serviceAluno.save(aluno3);

        mockMvc.perform(post("/pesquisar-aluno").param("nome", "ricardo"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/pesquisa-resultado"))
            .andExpect(model().attribute("ListaDeAlunos",
                Matchers.everyItem(Matchers.hasProperty("nome", Matchers.containsStringIgnoringCase("ricardo")))
            ));
    }

    @Test
    public void testDeveInserirAlunoValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
            .param("nome", "Ricardo")
            .param("curso", "ADMINISTRACAO")
            .param("turno", "NOTURNO")
            .param("status", "ATIVO")
            .param("matricula", "111")
        )
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> aluno = serviceAluno.findByNomeContainingIgnoreCase("ricardo");

        Assert.assertFalse(aluno.isEmpty());
    }
}
