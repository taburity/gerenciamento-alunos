package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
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
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        List<Aluno> alunos = this.serviceAluno.findByNomeContainingIgnoreCase("carlos");
        Assert.assertFalse(alunos.isEmpty());
        Assert.assertTrue(alunos.stream().anyMatch(a -> a.getNome().equals("Carlos Eduardo")));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucas Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("112233");
        this.serviceAluno.save(aluno);

        List<Aluno> alunosAtivos = this.serviceAluno.findByStatusAtivo();
        Assert.assertFalse(alunosAtivos.isEmpty());
        Assert.assertTrue(alunosAtivos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void findByStatusInativo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Souza");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("445566");
        this.serviceAluno.save(aluno);

        List<Aluno> alunosInativos = this.serviceAluno.findByStatusInativo();
        Assert.assertFalse(alunosInativos.isEmpty());
        Assert.assertTrue(alunosInativos.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
    }

    @Test
    public void salvarAlunoSucesso() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Lima");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("778899");
        this.serviceAluno.save(aluno);

        List<Aluno> alunos = this.serviceAluno.findByNomeContainingIgnoreCase("Fernanda");
        Assert.assertFalse(alunos.isEmpty());
        Assert.assertEquals("Fernanda Lima", alunos.get(0).getNome());
        Assert.assertEquals("778899", alunos.get(0).getMatricula());
    }
}