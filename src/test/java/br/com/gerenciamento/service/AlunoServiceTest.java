package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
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
        Throwable exception = Assert.assertThrows(TransactionSystemException.class, () -> {
            this.serviceAluno.save(aluno);
        });
        Assert.assertTrue(exception.getCause().getCause() instanceof ConstraintViolationException);
    }
    
    @Test
    public void buscarAlunoPorStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setId(1L);
        alunoAtivo.setNome("Carlos Ativo");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.DIREITO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111111");
        this.serviceAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setId(2L);
        alunoInativo.setNome("Maria Inativa");
        alunoInativo.setTurno(Turno.MATUTINO);
        alunoInativo.setCurso(Curso.BIOMEDICINA);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("222222");
        this.serviceAluno.save(alunoInativo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();

        Assert.assertFalse(ativos.isEmpty());
        boolean contemCarlos = ativos.stream().anyMatch(a -> a.getNome().equals("Carlos Ativo"));
        boolean contemMaria = ativos.stream().anyMatch(a -> a.getNome().equals("Maria Inativa"));

        Assert.assertTrue(contemCarlos);
        Assert.assertFalse(contemMaria);
    }

    @Test
    public void buscarAlunoPorStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setId(1L);
        alunoInativo.setNome("Pedro Inativo");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("333333");
        this.serviceAluno.save(alunoInativo);

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();

        Assert.assertFalse(inativos.isEmpty());
        boolean contemPedro = inativos.stream().anyMatch(a -> a.getNome().equals("Pedro Inativo"));
        Assert.assertTrue(contemPedro);
    }

    @Test
    public void buscarAlunoPorNomeIgnorandoCase() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Fernanda");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("444444");
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("fer");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Fernanda", resultado.get(0).getNome());
    }
    
    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Clodoaldo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999999");
        this.serviceAluno.deleteById(1L);
        
        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertFalse("Erro ao deletar aluno", alunos.stream().anyMatch(a -> a.getNome().equals("Clodoaldo")));
    }
}