package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void salvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("112233_" + System.currentTimeMillis());

        Aluno salvo = this.alunoRepository.save(aluno);
        Assert.assertNotNull(salvo.getId());
        Assert.assertEquals("Ana Silva", salvo.getNome());
    }

    @Test
    public void buscarPorNomeInexistente() {
        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("NomeQueNaoExisteNoBanco");
        Assert.assertTrue(resultado.isEmpty());
    }

    @Test
    public void salvarComNomeCurto() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("445566");
        
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.alunoRepository.save(aluno);
            this.alunoRepository.flush();
        });
    }

    @Test
    public void deveBuscarAlunosAtivos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Carolina");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("rep2_" + System.currentTimeMillis());
        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
    }

    @Test
    public void deveBuscarPorNomeContendo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriela");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("rep3_" + System.currentTimeMillis());
        alunoRepository.save(aluno);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("Gabriela");
        Assert.assertFalse(resultado.isEmpty());
    }
}