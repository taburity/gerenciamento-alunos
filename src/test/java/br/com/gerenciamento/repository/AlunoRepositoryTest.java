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
    public void buscarPorStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Felipe Aguiar");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA); // Corrigido
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2023015");
        alunoRepository.save(aluno);

        List<Aluno> listaAtivos = alunoRepository.findByStatusAtivo();
        Assert.assertFalse(listaAtivos.isEmpty());
    }

    @Test
    public void buscarPorStatusInativo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Debora Menezes");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("TRANCADO_09");
        alunoRepository.save(aluno);

        List<Aluno> listaInativos = alunoRepository.findByStatusInativo();
        Assert.assertFalse(listaInativos.isEmpty());
    }

    @Test
    public void buscarPorNomeContendo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Carlos");
        aluno.setTurno(Turno.NOTURNO); // Corrigido (Vespertino não existe)
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("RC1010");
        alunoRepository.save(aluno);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("Roberto");
        Assert.assertFalse(resultado.isEmpty());
    }

    @Test
    public void buscarTodos() {
        Aluno a1 = new Aluno();
        a1.setNome("Amanda Vieira");
        a1.setTurno(Turno.MATUTINO);
        a1.setCurso(Curso.BIOMEDICINA);
        a1.setStatus(Status.ATIVO);
        a1.setMatricula("BIO22");
        alunoRepository.save(a1);

        Aluno a2 = new Aluno();
        a2.setNome("Bruno Souza");
        a2.setTurno(Turno.NOTURNO);
        a2.setCurso(Curso.DIREITO);
        a2.setStatus(Status.ATIVO);
        a2.setMatricula("DIR99");
        alunoRepository.save(a2);

        List<Aluno> todos = alunoRepository.findAll();
        Assert.assertTrue(todos.size() >= 2);
    }
}