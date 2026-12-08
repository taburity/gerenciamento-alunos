package br.com.gerenciamento.repository;

import java.util.List;
import java.util.Optional;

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

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ana Beatriz");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("101010");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Bruno Santos");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("202020");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
        Assert.assertEquals("Ana Beatriz", alunosAtivos.get(0).getNome());
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Camila Rocha");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.ENFERMAGEM);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("303030");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Diego Lima");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("404040");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, alunosInativos.size());
        Assert.assertEquals(Status.INATIVO, alunosInativos.get(0).getStatus());
        Assert.assertEquals("Diego Lima", alunosInativos.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Fernanda Oliveira");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.BIOMEDICINA);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("505050");
        this.alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Gabriel Martins");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("606060");
        this.alunoRepository.save(aluno2);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("OLIVEIRA");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Fernanda Oliveira", resultado.get(0).getNome());
    }

    @Test
    public void salvarEBuscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Helena Ribeiro");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("707070");
        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        Optional<Aluno> encontrado = this.alunoRepository.findById(alunoSalvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Helena Ribeiro", encontrado.get().getNome());
    }
}