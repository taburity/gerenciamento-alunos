package br.com.gerenciamento.service;

import java.util.List;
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

@RunWith(SpringRunner.class)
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
        serviceAluno.save(aluno);

        Aluno alunoRetorno = serviceAluno.getById(aluno.getId());
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        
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

        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");

        serviceAluno.save(aluno);

        List<Aluno> alunos =
                serviceAluno.findByNomeContainingIgnoreCase("vin");

        Assert.assertFalse(alunos.isEmpty());

        Assert.assertTrue(
                alunos.stream()
                        .anyMatch(a -> a.getNome().equals("Vinicius"))
        ); 
        
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();

        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");

        serviceAluno.save(aluno);

        List<Aluno> alunosAtivos = serviceAluno.findByStatusAtivo();

        Assert.assertFalse(alunosAtivos.isEmpty());

        Assert.assertTrue(
            alunosAtivos.stream()
                .anyMatch(a -> a.getMatricula().equals("654321"))
        );
    }
}
    
