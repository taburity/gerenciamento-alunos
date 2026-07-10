package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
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
        aluno.setMatricula("112233");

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
        aluno.setNome("An");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("445566");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.alunoRepository.save(aluno);
        });
    }

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Aluno Ativo");
        ativo.setTurno(Turno.MATUTINO);
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("111111");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Aluno Inativo");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("222222");
        this.alunoRepository.save(inativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
        Assert.assertEquals("Aluno Inativo", inativos.get(0).getNome());
    }
}