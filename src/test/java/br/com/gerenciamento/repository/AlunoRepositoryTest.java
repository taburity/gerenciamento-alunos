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

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno alunoAtivo;
    private Aluno alunoInativo;

    @Before
    public void setup() {
        // aluno ativo
        alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Silva");
        alunoAtivo.setMatricula("123");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoRepository.save(alunoAtivo);

        // aluno inativo
        alunoInativo = new Aluno();
        alunoInativo.setNome("Ana Souza");
        alunoInativo.setMatricula("456");
        alunoInativo.setCurso(Curso.INFORMATICA);
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoRepository.save(alunoInativo);
    }

    @Test
    public void testFindByStatusAtivo() {
        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.contains(alunoAtivo));
        Assert.assertFalse(ativos.contains(alunoInativo));
    }

    @Test
    public void testFindByStatusInativo() {
        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.contains(alunoInativo));
        Assert.assertFalse(inativos.contains(alunoAtivo));
    }

    @Test
    public void testFindByNomeContainingIgnoreCase() {
        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("lucas");
        Assert.assertTrue(encontrados.contains(alunoAtivo));
        Assert.assertFalse(encontrados.contains(alunoInativo));
    }

    @Test
    public void testSaveAndFindById() {
        Aluno novo = new Aluno();
        novo.setNome("Pedro Oliveira");
        novo.setMatricula("789");
        novo.setCurso(Curso.INFORMATICA);
        novo.setStatus(Status.ATIVO);
        novo.setTurno(Turno.NOTURNO);
        alunoRepository.save(novo);

        Aluno buscado = alunoRepository.findById(novo.getId()).orElse(null);
        Assert.assertNotNull(buscado);
        Assert.assertEquals("Pedro Oliveira", buscado.getNome());
    }
}
