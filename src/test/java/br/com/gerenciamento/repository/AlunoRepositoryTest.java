package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository repository;

    private Aluno aluno1;
    private Aluno aluno2;

    @Before
    public void setUp() {
        aluno1 = new Aluno();
        aluno1.setNome("Vinicius");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("123456");

        aluno2 = new Aluno();
        aluno2.setNome("Vinicius 13");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("123456");
    }

    @Test
    public void findByStatusAtivo() {
        repository.save(aluno1);
        repository.save(aluno2);

        var list = this.repository.findByStatusAtivo();
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(aluno1.getNome(), list.get(0).getNome());
    }

    @Test
    public void findByStatusInativo() {
        repository.save(aluno1);
        repository.save(aluno2);

        var list = this.repository.findByStatusInativo();
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(aluno2.getNome(), list.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        repository.save(aluno1);

        var list = this.repository.findByNomeContainingIgnoreCase("ViNiCiuS");
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(aluno1.getNome(), list.get(0).getNome());
    }

    @Test
    public void dontShouldFindByNomeContainingIgnoreCase() {
        repository.save(aluno1);

        var list = this.repository.findByNomeContainingIgnoreCase("admin");
        Assert.assertEquals(0, list.size());
    }

}
