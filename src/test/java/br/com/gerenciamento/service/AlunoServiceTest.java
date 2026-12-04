package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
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
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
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
    
    private Aluno criarAluno(String nome, String matricula) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        return aluno;
    }

    @Test
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
    public void consultarAlunoPorId() {
        Aluno aluno = criarAluno("Mariana Silva", "100001");

        serviceAluno.save(aluno);

        Aluno resultado = serviceAluno.getById(aluno.getId());

        Assert.assertNotNull(resultado);
        Assert.assertEquals(aluno.getId(), resultado.getId());
        Assert.assertEquals(aluno.getNome(), resultado.getNome());
        Assert.assertEquals(aluno.getMatricula(), resultado.getMatricula());
        Assert.assertEquals(aluno.getCurso(), resultado.getCurso());
        Assert.assertEquals(aluno.getTurno(), resultado.getTurno());
        Assert.assertEquals(aluno.getStatus(), resultado.getStatus());
    }

    @Test
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
    public void listarTodosAlunos() {
        Aluno aluno1 = criarAluno("Carlos Silva", "100002");
        Aluno aluno2 = criarAluno("Fernanda Souza", "100003");

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);

        var alunos = serviceAluno.findAll();

        Assert.assertTrue(alunos.stream().anyMatch(
            aluno -> aluno.getId().equals(aluno1.getId())
        ));

        Assert.assertTrue(alunos.stream().anyMatch(
            aluno -> aluno.getId().equals(aluno2.getId())
        ));
    }

    @Test
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
    public void excluirAlunoPorId() {
        Aluno aluno = criarAluno("Roberto Lima", "100004");

        serviceAluno.save(aluno);

        Long id = aluno.getId();

        Assert.assertNotNull(serviceAluno.getById(id));

        serviceAluno.deleteById(id);

        Assert.assertThrows(
            java.util.NoSuchElementException.class,
            () -> serviceAluno.getById(id)
        );
    }
    
    @Test
    @DirtiesContext(
    methodMode = DirtiesContext.MethodMode.AFTER_METHOD
    )
    public void buscarAlunoPorNomeIgnorandoMaiusculas() {
        Aluno aluno = criarAluno("Patricia Almeida", "100005");

        serviceAluno.save(aluno);

        var resultado =
            serviceAluno.findByNomeContainingIgnoreCase("PATRICIA");

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(resultado.stream().anyMatch(
            encontrado -> encontrado.getId().equals(aluno.getId())
        ));
    }
}