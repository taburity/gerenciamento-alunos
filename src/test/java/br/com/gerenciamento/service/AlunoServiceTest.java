package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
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


    @Autowired
    private JdbcTemplate jdbcTemplate;

    private void limparTabelaAluno() {
        this.jdbcTemplate.execute("TRUNCATE TABLE aluno RESTART IDENTITY AND COMMIT NO CHECK");
    }

    @Before
    public void antesDeCadaTeste() {
        limparTabelaAluno();
    }

    @After
    public void depoisDeCadaTeste() {
        limparTabelaAluno();
    }


    private static String nomeUnico(String prefixo) {
        return prefixo + " " + Long.toString(System.nanoTime(), 36);
    }

    private static Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setMatricula("M" + System.nanoTime());
        return aluno;
    }

    @Test
    public void getAByIdRetornaAlunoCadastrado() {
        Aluno aluno = novoAluno(nomeUnico("Maria"), Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();
        Assert.assertNotNull("save() deve atribuir o id gerado ao aluno novo", id);

        Aluno retornado = this.serviceAluno.getById(id);

        Assert.assertEquals(id, retornado.getId());
        Assert.assertEquals(aluno.getNome(), retornado.getNome());
        Assert.assertEquals(aluno.getMatricula(), retornado.getMatricula());
        Assert.assertEquals(aluno.getCurso(), retornado.getCurso());
        Assert.assertEquals(aluno.getStatus(), retornado.getStatus());
        Assert.assertEquals(aluno.getTurno(), retornado.getTurno());
    }

    @Test
    public void getByIdComIdInexistenteLancaNoSuchElementException() {
        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(Long.MAX_VALUE);
        });
    }

    @Test
    public void deleteByIdRemoveApenasOAlunoInformado() {
        Aluno mantido = novoAluno(nomeUnico("Mantido"), Status.ATIVO);
        Aluno removido = novoAluno(nomeUnico("Removido"), Status.ATIVO);
        this.serviceAluno.save(mantido);
        this.serviceAluno.save(removido);
        Long idRemovido = removido.getId();
        Long idMantido = mantido.getId();

        this.serviceAluno.deleteById(idRemovido);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(idRemovido);
        });
        Assert.assertEquals(mantido.getNome(), this.serviceAluno.getById(idMantido).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraMaiusculasEMinusculas() {
        String token = "zq" + Long.toString(System.nanoTime(), 36);
        Aluno aluno = novoAluno("Ana " + token, Status.ATIVO);
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase(token.toUpperCase(Locale.ROOT));

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(aluno.getId(), resultado.get(0).getId());
    }
}