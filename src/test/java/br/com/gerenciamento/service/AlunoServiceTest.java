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


    private Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula("20260001");
        return aluno;
    }

    @Test
    @Transactional
    public void testGetByIdRetornaAlunoCadastrado() {
        Aluno aluno = novoAluno("Maria Souza", Status.ATIVO);
        this.serviceAluno.save(aluno);

        Assert.assertNotNull(aluno.getId());
        Aluno retorno = this.serviceAluno.getById(aluno.getId());

        Assert.assertEquals(aluno.getId(), retorno.getId());
        Assert.assertEquals("Maria Souza", retorno.getNome());
        Assert.assertEquals("20260001", retorno.getMatricula());
        Assert.assertEquals(Curso.ADMINISTRACAO, retorno.getCurso());
        Assert.assertEquals(Turno.NOTURNO, retorno.getTurno());
        Assert.assertEquals(Status.ATIVO, retorno.getStatus());
    }

    @Test
    @Transactional
    public void testFindAllRetornaAlunosSalvosOk() {
        Aluno a1 = novoAluno("Carlos Pereira", Status.ATIVO);
        Aluno a2 = novoAluno("Daniela Lima", Status.INATIVO);
        this.serviceAluno.save(a1);
        this.serviceAluno.save(a2);

        List<Aluno> alunos = this.serviceAluno.findAll();

        Assert.assertTrue(alunos.stream().anyMatch(a -> a.getId().equals(a1.getId())));
        Assert.assertTrue(alunos.stream().anyMatch(a -> a.getId().equals(a2.getId())));
    }

    @Test
    @Transactional
    public void testDeleteByIdRemoveAluno() {
        Aluno aluno = novoAluno("Eduardo Costa", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();

        this.serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }

    @Test
    @Transactional
    public void testFindByStatusInativoRetornaApenasInativos() {
        Aluno ativo = novoAluno("Fernanda Alves", Status.ATIVO);
        Aluno inativo = novoAluno("Gustavo Rocha", Status.INATIVO);
        this.serviceAluno.save(ativo);
        this.serviceAluno.save(inativo);

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();

        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertTrue(inativos.stream().noneMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertTrue(inativos.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
    }

    @Test
    @Transactional
    public void testSalvarComMatriculaCurtaLancaExcecaoOk() {
        Aluno aluno = novoAluno("Helena Martins", Status.ATIVO);
        aluno.setMatricula("12"); // @Size(min = 3)

        Assert.assertThrows(ConstraintViolationException.class, () -> this.serviceAluno.save(aluno));
    }
}