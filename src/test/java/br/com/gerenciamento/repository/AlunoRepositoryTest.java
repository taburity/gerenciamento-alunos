package br.com.gerenciamento.repository;

import java.util.List;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void setupBeforeEach() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void deveLancarErroMatriculaInvalida() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("1");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.alunoRepository.save(aluno);
        });
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo1 = new Aluno();
        alunoAtivo1.setNome("Vinicius");
        alunoAtivo1.setTurno(Turno.NOTURNO);
        alunoAtivo1.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo1.setStatus(Status.ATIVO);
        alunoAtivo1.setMatricula("123456");
        this.alunoRepository.save(alunoAtivo1);

        Aluno alunoAtivo2 = new Aluno();
        alunoAtivo2.setNome("Jonh Doe");
        alunoAtivo2.setTurno(Turno.NOTURNO);
        alunoAtivo2.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo2.setStatus(Status.ATIVO);
        alunoAtivo2.setMatricula("789101");
        this.alunoRepository.save(alunoAtivo2);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Jonh Doe 2");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("111213");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();

        Assert.assertEquals(alunosAtivos.size(), 2);
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo1 = new Aluno();
        alunoInativo1.setNome("Vinicius");
        alunoInativo1.setTurno(Turno.NOTURNO);
        alunoInativo1.setCurso(Curso.ADMINISTRACAO);
        alunoInativo1.setStatus(Status.INATIVO);
        alunoInativo1.setMatricula("123456");
        this.alunoRepository.save(alunoInativo1);

        Aluno alunoInativo2 = new Aluno();
        alunoInativo2.setNome("Jonh Doe");
        alunoInativo2.setTurno(Turno.NOTURNO);
        alunoInativo2.setCurso(Curso.ADMINISTRACAO);
        alunoInativo2.setStatus(Status.INATIVO);
        alunoInativo2.setMatricula("789101");
        this.alunoRepository.save(alunoInativo2);

        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Jonh Doe 2");
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111213");
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();

        Assert.assertEquals(alunosInativos.size(), 2);
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.alunoRepository.save(aluno);

        List<Aluno> alunos = this.alunoRepository.findByNomeContainingIgnoreCase("VINI");

        Assert.assertEquals(alunos.size(), 1);
        Assert.assertEquals(alunos.get(0).getNome(), "Vinicius");
    }
}
