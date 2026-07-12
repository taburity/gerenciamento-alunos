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
    public void findByStatusInativo() { // OBRIGATÓRIO #1 [cite: 30]
        Aluno ativo = new Aluno();
        ativo.setNome("Aluno Ativo");
        ativo.setTurno(Turno.NOTURNO);
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("111222");
        alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Aluno Inativo");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("333444");
        alunoRepository.save(inativo);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
    }

    @Test
    public void testSalvarEBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Augusto");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("777888");
        Aluno salvo = alunoRepository.save(aluno);

        Aluno encontrado = alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Pedro Augusto", encontrado.getNome());
    }

    @Test
    public void testDeletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucas Souza");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999000");
        Aluno salvo = alunoRepository.save(aluno);

        alunoRepository.deleteById(salvo.getId());
        boolean existe = alunoRepository.existsById(salvo.getId());
        Assert.assertFalse(existe);
    }

    @Test
    public void testAtualizarDadosAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Costa");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("555666");
        Aluno salvo = alunoRepository.save(aluno);

        salvo.setNome("Mariana Silva");
        alunoRepository.save(salvo);

        Aluno atualizado = alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(atualizado);
        Assert.assertEquals("Mariana Silva", atualizado.getNome());
    }
}