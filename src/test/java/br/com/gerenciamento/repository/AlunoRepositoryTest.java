package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ativo");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.DIREITO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("ATIVO1");
        alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Inativo");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("INATIVO1");
        alunoRepository.save(alunoInativo);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();

        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getNome().equals("Ativo")));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getNome().equals("Inativo")));
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Inativo Teste");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("INA123");
        alunoRepository.save(alunoInativo);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Inativo Teste")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernando da Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("FER123");
        alunoRepository.save(aluno);

        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("nando");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertEquals("Fernando da Silva", encontrados.get(0).getNome());
    }

    @Test
    public void saveAndFindById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Save");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("SAV123");

        Aluno salvo = alunoRepository.save(aluno);
        Assert.assertNotNull(salvo.getId());

        Aluno encontrado = alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Teste Save", encontrado.getNome());
    }
}