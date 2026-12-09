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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        this.alunoRepository.deleteAll();

        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Ferreira");
        alunoAtivo.setMatricula("2026201");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Marcos Souza");
        alunoInativo.setMatricula("2026202");
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals("Lucas Ferreira", ativos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
    }

    @Test
    public void findByStatusInativo() {
        this.alunoRepository.deleteAll();

        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Beatriz Costa");
        alunoAtivo.setMatricula("2026203");
        alunoAtivo.setCurso(Curso.BIOMEDICINA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Juliana Alves");
        alunoInativo.setMatricula("2026204");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals("Juliana Alves", inativos.get(0).getNome());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Henrique");
        aluno.setMatricula("2026205");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(aluno);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertEquals("Gabriel Henrique", encontrados.get(0).getNome());
    }

    @Test
    public void findByIdInexistente() {
        Optional<Aluno> resultado = this.alunoRepository.findById(999999L);
        Assert.assertFalse(resultado.isPresent());
    }
}