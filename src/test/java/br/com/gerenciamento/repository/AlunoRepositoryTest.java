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
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Gabriel Medeiros");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("202601");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Beatriz Costa");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("202602");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Beatriz Costa")));
        Assert.assertTrue(inativos.stream().noneMatch(a -> a.getNome().equals("Gabriel Medeiros")));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Rafael");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("202603");
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Rodrigo Oliveira");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("202604");
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("dRiGo");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Rodrigo Oliveira", resultado.get(0).getNome());
    }

    @Test
    public void salvarEDeletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Larissa Fontes");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("202605");

        Aluno salvo = this.alunoRepository.save(aluno);
        Assert.assertNotNull(salvo.getId());

        this.alunoRepository.deleteById(salvo.getId());
        Assert.assertFalse(this.alunoRepository.findById(salvo.getId()).isPresent());
    }
}