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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno createAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula("MAT" + System.nanoTime());
        return aluno;
    }

    @Test
    public void getById() {
        Aluno aluno = createAluno("Vinicius", Status.ATIVO);
        serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(alunoRetorno);
        Assert.assertEquals("Vinicius", alunoRetorno.getNome());
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> this.serviceAluno.save(aluno));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        serviceAluno.save(createAluno("Ana Maria", Status.ATIVO));
        serviceAluno.save(createAluno("Joana", Status.ATIVO));
        serviceAluno.save(createAluno("Carlos", Status.ATIVO));

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("ana");
        Assert.assertEquals(2, resultado.size());
    }

    @Test
    public void findByStatusInativo() {
        serviceAluno.save(createAluno("Aluno Ativo", Status.ATIVO));
        serviceAluno.save(createAluno("Aluno Inativo", Status.INATIVO));

        List<Aluno> inativos = serviceAluno.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void deleteByIdRemovesAluno() {
        Aluno aluno = createAluno("Remover Aluno", Status.ATIVO);
        serviceAluno.save(aluno);

        serviceAluno.deleteById(aluno.getId());
        Assert.assertTrue(serviceAluno.findAll().stream().noneMatch(a -> a.getId().equals(aluno.getId())));
    }
}
