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
import java.util.NoSuchElementException;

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

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    @Transactional
    public void getAByIdRetornaAlunoCadastrado() {
        Aluno aluno = criarAluno("Maria Clara", "2026001", Status.ATIVO);
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());

        Assert.assertNotNull(alunoRetorno);
        Assert.assertEquals(aluno.getId(), alunoRetorno.getId());
        Assert.assertEquals("Maria Clara", alunoRetorno.getNome());
        Assert.assertEquals("2026001", alunoRetorno.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunoRetorno.getCurso());
        Assert.assertEquals(Turno.MATUTINO, alunoRetorno.getTurno());
        Assert.assertEquals(Status.ATIVO, alunoRetorno.getStatus());
    }

    @Test
    @Transactional
    public void deleteByIdRemoveAluno() {
        Aluno aluno = criarAluno("Pedro Henrique", "2026002", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();

        this.serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }

    @Test
    @Transactional
    public void findByNomeContainingIgnoreCaseEncontraParteDoNome() {
        Aluno aluno = criarAluno("Joana Albuquerque", "2026003", Status.ATIVO);
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("albuq");

        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void salvarComNomeCurtoLancaExcecao() {
        Aluno aluno = criarAluno("Ana", "2026004", Status.ATIVO);

        Assert.assertThrows(ConstraintViolationException.class, () -> this.serviceAluno.save(aluno));
    }
}
