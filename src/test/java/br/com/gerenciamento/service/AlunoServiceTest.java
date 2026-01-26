package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import java.util.NoSuchElementException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;


@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
            public void deveSalvarAlunoComSucesso() {
                Aluno aluno = new Aluno();
                aluno.setNome("Carlos Silva");
                aluno.setTurno(Turno.NOTURNO);
                aluno.setCurso(Curso.ADMINISTRACAO);
                aluno.setStatus(Status.ATIVO);
                aluno.setMatricula("123456");

                serviceAluno.save(aluno);
                Assert.assertNotNull(aluno.getId());
                Assert.assertEquals("Carlos Silva", aluno.getNome());
            }

            @Test
            public void naoDeveSalvarSemMatricula() {
                Aluno aluno = new Aluno();
                aluno.setNome("Jose Neto");
                aluno.setTurno(Turno.NOTURNO);
                aluno.setCurso(Curso.ADMINISTRACAO);
                aluno.setStatus(Status.ATIVO);

                Assert.assertThrows(ConstraintViolationException.class, () -> {
                    this.serviceAluno.save(aluno);
                });
            }

            @Test
            public void deveAtualizarAluno() {
                Aluno aluno = new Aluno();
                aluno.setNome("Nome Antigo");
                aluno.setTurno(Turno.MATUTINO);
                aluno.setCurso(Curso.DIREITO);
                aluno.setStatus(Status.ATIVO);
                aluno.setMatricula("111");
                serviceAluno.save(aluno);
                Long id = aluno.getId();


                Aluno alunoParaEditar = serviceAluno.getById(id);
                alunoParaEditar.setNome("Nome Novo");
                alunoParaEditar.setStatus(Status.INATIVO);
                serviceAluno.save(alunoParaEditar);


                Aluno alunoEditado = serviceAluno.getById(id);
                Assert.assertEquals("Nome Novo", alunoEditado.getNome());
                Assert.assertEquals(Status.INATIVO, alunoEditado.getStatus());
            }

            @Test
            public void deveDeletarAluno() {
                Aluno aluno = new Aluno();
                aluno.setNome("Para Deletar");
                aluno.setTurno(Turno.NOTURNO);
                aluno.setCurso(Curso.ENFERMAGEM);
                aluno.setStatus(Status.ATIVO);
                aluno.setMatricula("222");
                serviceAluno.save(aluno);
                Long id = aluno.getId();

                serviceAluno.deleteById(id);

                Assert.assertThrows(NoSuchElementException.class, () -> {
                    serviceAluno.getById(id);
        });
    }
}