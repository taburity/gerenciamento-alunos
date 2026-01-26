package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.hamcrest.Matchers;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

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
    private AlunoRepository alunoRepository;

    @Test
    public void inserirAlunoValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos").contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("nome","Aluno Teste")
                .param("matricula", "123456")
                .param("curso", "INFORMATICA")
                .param("status", "ATIVO")
                .param("turno", "MATUTINO"))

                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados")
        );
    }

    @Test
    public void inserirAlunoInvalido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "")
                .param("matricula", "123456")
                .param("curso", "INFORMATICA"))

                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasErrors("aluno"));
    }

    @Test
    public void editarESalvarAlteracoes() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Original");
        aluno.setMatricula("111");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno = alunoRepository.save(aluno);

        mockMvc.perform(post("editar")
                .param("id", String.valueOf(aluno.getId()))
                .param("nome", "Editado")
                .param("matricula", "111")
                .param("curso", "DIREITO")
                .param("status", "ATIVO")
                .param("turno", "MATUTINO"))

                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Para deletar");
        aluno.setMatricula("111");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno = alunoRepository.save(aluno);

        mockMvc.perform(get("/remover/" + aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }
}
