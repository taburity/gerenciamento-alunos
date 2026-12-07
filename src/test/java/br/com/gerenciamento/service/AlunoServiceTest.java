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

    private Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setMatricula("987654");
        return aluno;
    }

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

    @Test
    public void getByIdRetornaAlunoCadastrado() {
        String nome = "Aluno GetById " + System.nanoTime();
        this.serviceAluno.save(novoAluno(nome, Status.ATIVO));

        Long id = this.serviceAluno.findByNomeContainingIgnoreCase(nome).get(0).getId();
        Aluno retorno = this.serviceAluno.getById(id);

        Assert.assertEquals(id, retorno.getId());
        Assert.assertEquals(nome, retorno.getNome());
        Assert.assertEquals(Curso.INFORMATICA, retorno.getCurso());
        Assert.assertEquals(Turno.MATUTINO, retorno.getTurno());
        Assert.assertEquals(Status.ATIVO, retorno.getStatus());
        Assert.assertEquals("987654", retorno.getMatricula());
    }

    @Test
    public void getByIdInexistenteLancaExcecao() {
        Assert.assertThrows(java.util.NoSuchElementException.class,
                () -> this.serviceAluno.getById(Long.MAX_VALUE));
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraCaixa() {
        String sufixo = String.valueOf(System.nanoTime());
        this.serviceAluno.save(novoAluno("Maria Busca " + sufixo, Status.ATIVO));

        java.util.List<Aluno> resultado =
                this.serviceAluno.findByNomeContainingIgnoreCase("MARIA busca " + sufixo);

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Maria Busca " + sufixo, resultado.get(0).getNome());
    }

    @Test
    public void findByStatusAtivoNaoRetornaInativos() {
        String nomeAtivo = "Aluno Ativo " + System.nanoTime();
        String nomeInativo = "Aluno Inativo " + System.nanoTime();
        this.serviceAluno.save(novoAluno(nomeAtivo, Status.ATIVO));
        this.serviceAluno.save(novoAluno(nomeInativo, Status.INATIVO));

        java.util.List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();

        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getNome().equals(nomeAtivo)));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getNome().equals(nomeInativo)));
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }
}
