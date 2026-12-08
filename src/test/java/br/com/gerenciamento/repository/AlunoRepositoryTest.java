package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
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
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Almeida");
        alunoAtivo.setMatricula("2026101");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Beatriz Costa");
        alunoInativo.setMatricula("2026102");
        alunoInativo.setCurso(Curso.BIOMEDICINA);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals("Lucas Almeida", alunosAtivos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Rafael Mendes");
        alunoAtivo.setMatricula("2026103");
        alunoAtivo.setCurso(Curso.DIREITO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Camila Rocha");
        alunoInativo.setMatricula("2026104");
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, alunosInativos.size());
        Assert.assertEquals("Camila Rocha", alunosInativos.get(0).getNome());
        Assert.assertEquals(Status.INATIVO, alunosInativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Helena Martins");
        aluno.setMatricula("2026105");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("MARTINS");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Helena Martins", resultado.get(0).getNome());
    }

    @Test
    public void atualizarDadosDoAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Diego Ferreira");
        aluno.setMatricula("2026106");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        Aluno salvo = this.alunoRepository.save(aluno);

        salvo.setStatus(Status.INATIVO);
        this.alunoRepository.save(salvo);

        Aluno atualizado = this.alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(atualizado);
        Assert.assertEquals(Status.INATIVO, atualizado.getStatus());
    }
}