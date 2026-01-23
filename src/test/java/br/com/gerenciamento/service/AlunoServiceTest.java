package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assertions.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assertions.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void editarDadosAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Chappell Roan");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("112233");
        this.serviceAluno.save(aluno);

        aluno.setCurso(Curso.ENFERMAGEM);
        this.serviceAluno.save(aluno);

        Aluno alunoEditado = this.serviceAluno.getById(aluno.getId());
        Assertions.assertEquals(Curso.ENFERMAGEM, alunoEditado.getCurso());
    }

    @Test
    public void alternarStatusAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucy Dacus");
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setMatricula("332211");
        this.serviceAluno.save(aluno);

        aluno.setStatus(Status.INATIVO);
        this.serviceAluno.save(aluno);

        Aluno alunoInativo = this.serviceAluno.getById(aluno.getId());
        Assertions.assertEquals(Status.INATIVO, alunoInativo.getStatus());
    }

    @Test
    public void buscarAlunosInativos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Julien Baker");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("221133");
        this.serviceAluno.save(aluno);

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();
        Assertions.assertFalse(inativos.isEmpty());
        Assertions.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void pesquisarNomeParcial() {
        Aluno aluno = new Aluno();
        aluno.setNome("Phoebe Bridgers");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("331122");
        this.serviceAluno.save(aluno);
        
        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("phoebe");
        Assertions.assertFalse(resultado.isEmpty());
        Assertions.assertTrue(resultado.get(0).getNome().contains("Phoebe"));
    }
}