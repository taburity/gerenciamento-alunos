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
import org.springframework.transaction.TransactionSystemException;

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
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void buscarPorNomeIgnorandoMaiusculas() {
        // 1. salvando um aluno
        Aluno aluno = new Aluno();
        aluno.setNome("Arthur Ramos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        // 2. Chama o método da atividade buscando com letras minúsculas
        List<Aluno> alunos = this.serviceAluno.findByNomeContainingIgnoreCase("arthur");

        // 3. Verifica se encontrou o aluno
        Assert.assertFalse(alunos.isEmpty());
        Assert.assertTrue(alunos.get(0).getNome().equals("Arthur Ramos"));
    }

    @Test
    public void atualizarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222");
        this.serviceAluno.save(aluno); // Salva a primeira vez

        // Modifica o nome e salva a atualização
        aluno.setNome("Carlos Silva Atualizado");
        this.serviceAluno.save(aluno);

        // Busca no banco e verifica se o nome mudou
        Aluno alunoAtualizado = this.serviceAluno.getById(aluno.getId());
        Assert.assertTrue(alunoAtualizado.getNome().equals("Carlos Silva Atualizado"));
    }

    @Test
    public void salvarSemMatricula() {
        Aluno aluno = new Aluno();
        aluno.setNome("João");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        // Propositalmente não definimos a matrícula

        // Verifica se o sistema barra o salvamento lançando a exceção
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarSemCurso() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333444");
        // Propositalmente não definimos o curso

        // Verifica se o sistema barra o salvamento lançando a exceção
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }
}