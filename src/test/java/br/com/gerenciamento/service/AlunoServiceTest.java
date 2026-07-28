package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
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
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setMatricula("123456");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setMatricula("123456");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void findByNomeContainingIgnoreCase() {

        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        serviceAluno.save(aluno);

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("Vinicius");

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Vinicius", resultado.get(0).getNome());
    }

    @Test
    public void retornarQuandoNomeNaoEncontrado() {
        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("nome inexistente");
        Assert.assertTrue(resultado.isEmpty());
    }
    
    @Test
    public void deleteById(){
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setMatricula("123456");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);
        long ID = aluno.getId();
        serviceAluno.deleteById(ID);

        Assert.assertFalse(serviceAluno.findAll().stream().anyMatch(a -> a.getId().equals(ID)));
    }
}