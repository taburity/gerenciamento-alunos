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
	private Aluno criarAlunoTeste(String nome, String matricula, Status status) {
    Aluno aluno = new Aluno();
    aluno.setNome(nome);
    aluno.setMatricula(matricula);
    aluno.setTurno(Turno.NOTURNO);
    aluno.setCurso(Curso.ADMINISTRACAO);
    aluno.setStatus(status);
    return aluno;
}

@Test
public void consultarAlunoPorId() {
    Aluno aluno = criarAlunoTeste("Maria", "900001", Status.ATIVO);
    serviceAluno.save(aluno);

    Aluno retorno = serviceAluno.getById(aluno.getId());

    Assert.assertEquals(aluno.getId(), retorno.getId());
    Assert.assertEquals(aluno.getNome(), retorno.getNome());
}

@Test
public void listarAlunosAtivos() {
    Aluno aluno = criarAlunoTeste("Amanda", "900002", Status.ATIVO);
    serviceAluno.save(aluno);

    Assert.assertTrue(serviceAluno.findByStatusAtivo()
        .stream().anyMatch(a -> a.getId().equals(aluno.getId())));
}

@Test
public void listarAlunosInativos() {
    Aluno aluno = criarAlunoTeste("Pedro", "900003", Status.INATIVO);
    serviceAluno.save(aluno);

    Assert.assertTrue(serviceAluno.findByStatusInativo()
        .stream().anyMatch(a -> a.getId().equals(aluno.getId())));
}

@Test
public void buscarAlunoPorNome() {
    Aluno aluno = criarAlunoTeste("Gabrielly", "900004", Status.ATIVO);
    serviceAluno.save(aluno);

    Assert.assertTrue(serviceAluno.findByNomeContainingIgnoreCase("gabrielly")
        .stream().anyMatch(a -> a.getId().equals(aluno.getId())));
}
}
