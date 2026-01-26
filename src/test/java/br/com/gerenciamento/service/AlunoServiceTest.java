package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.TransactionSystemException;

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
        Assert.assertThrows(TransactionSystemException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarAlunoValido() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("CS123");

        this.serviceAluno.save(aluno);
        Assert.assertNotNull(aluno.getId());
    }

    @Test
    public void buscarAlunosAtivos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Ativa");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("MA999");
        this.serviceAluno.save(aluno);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
    }

    @Test
    public void buscarAlunosInativos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Jose Inativo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("JI888");
        this.serviceAluno.save(aluno);

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
    }

    @Test
    public void buscarAlunoPorNome() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Souza");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("FS777");
        this.serviceAluno.save(aluno);

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("Fernanda");
        Assert.assertFalse(encontrados.isEmpty());
    }

}