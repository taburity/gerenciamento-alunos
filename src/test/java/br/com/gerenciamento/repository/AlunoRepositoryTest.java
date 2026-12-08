package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return alunoRepository.save(aluno);
    }

    @Test
    public void buscarAlunoPorId() {
        Aluno aluno = criarAluno("Maria Silva", Status.ATIVO);

        Aluno encontrado = alunoRepository.findById(aluno.getId()).orElse(null);

        assertNotNull(encontrado);
        assertEquals("Maria Silva", encontrado.getNome());
    }

    @Test
    public void buscarSomenteAlunosAtivos() {
        criarAluno("Maria Silva", Status.ATIVO);
        criarAluno("Joao Santos", Status.INATIVO);

        List<Aluno> alunos = alunoRepository.findByStatusAtivo();

        assertEquals(1, alunos.size());
        assertEquals(Status.ATIVO, alunos.get(0).getStatus());
    }

    @Test
    public void buscarSomenteAlunosInativos() {
        criarAluno("Maria Silva", Status.ATIVO);
        criarAluno("Joao Santos", Status.INATIVO);

        List<Aluno> alunos = alunoRepository.findByStatusInativo();

        assertEquals(1, alunos.size());
        assertEquals(Status.INATIVO, alunos.get(0).getStatus());
    }

    @Test
    public void buscarAlunoPorNomeIgnorandoMaiusculas() {
        criarAluno("Maria Silva", Status.ATIVO);

        List<Aluno> alunos =
                alunoRepository.findByNomeContainingIgnoreCase("maria");

        assertEquals(1, alunos.size());
        assertEquals("Maria Silva", alunos.get(0).getNome());
    }
}