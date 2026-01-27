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
    public void listaAlunosAtivos_DeveRetornarApenasAlunosAtivos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("João Ativo");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setMatricula("111111");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setStatus(Status.ATIVO);
        serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Maria Inativa");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setMatricula("222222");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setStatus(Status.INATIVO);
        serviceAluno.save(alunoInativo);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasSize(1)));
    }

    @Test
    public void listaAlunosInativos_DeveRetornarApenasAlunosInativos() throws Exception {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Carlos Ativo");
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setMatricula("333333");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setStatus(Status.ATIVO);
        serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Ana Inativa");
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setMatricula("444444");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setStatus(Status.INATIVO);
        serviceAluno.save(alunoInativo);

        mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attributeExists("alunosInativos"))
                .andExpect(model().attribute("alunosInativos", hasSize(1)));
    }

    @Test
    public void pesquisarAluno_ComNomeValido_DeveRetornarResultados() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Roberto Silva");
        aluno1.setCurso(Curso.BIOMEDICINA);
        aluno1.setMatricula("555555");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setStatus(Status.ATIVO);
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Pedro Santos");
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setMatricula("666666");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        serviceAluno.save(aluno2);

        mockMvc.perform(post("/pesquisar-aluno")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("nome", "Silva"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));
    }

    @Test
    public void pesquisarAluno_SemNome_DeveRetornarTodosAlunos() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Marcos Paulo");
        aluno1.setCurso(Curso.DIREITO);
        aluno1.setMatricula("777777");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setStatus(Status.ATIVO);
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Julia Costa");
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setMatricula("888888");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        serviceAluno.save(aluno2);

        mockMvc.perform(post("/pesquisar-aluno")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(2)));
    }
}