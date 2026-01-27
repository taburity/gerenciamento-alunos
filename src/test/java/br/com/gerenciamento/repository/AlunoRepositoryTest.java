package br.com.gerenciamento.repository;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ativo");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setMatricula("ATI001");
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getNome().equals("Ativo")));
    }

    @Test
    public void findByStatusInativo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Inativo");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setMatricula("INA001");
        aluno.setStatus(Status.INATIVO);
        alunoRepository.save(aluno);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Inativo")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Silva");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setMatricula("MAR001");
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("maria");
        Assert.assertFalse(encontrados.isEmpty());
    }
    
    @Test
    public void buscarPorNomeInexistente() {
        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("XyzWk");
        Assert.assertTrue(encontrados.isEmpty());
    }
}