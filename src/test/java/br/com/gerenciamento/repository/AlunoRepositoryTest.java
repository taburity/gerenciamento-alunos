package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    void deveRetornarApenasAlunosInativos() {
        Aluno ativo = criarAluno("Vinicius", Status.ATIVO);
        Aluno inativo = criarAluno("Mariana", Status.INATIVO);
        alunoRepository.save(ativo);
        alunoRepository.save(inativo);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();

        assertEquals(1, inativos.size());
        assertEquals(Status.INATIVO, inativos.get(0).getStatus());
        assertEquals("Mariana", inativos.get(0).getNome());
    }

    @Test
    void deveSalvarAluno() {
        Aluno aluno = criarAluno("Vinicius", Status.ATIVO);

        Aluno salvo = alunoRepository.save(aluno);

        assertNotNull(salvo.getId());
        assertTrue(alunoRepository.findById(salvo.getId()).isPresent());
    }

    @Test
    void deveBuscarAlunoPorNomeIgnoreCase() {
        Aluno aluno = criarAluno("Vinicius Silva", Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("silva");

        assertEquals(1, resultado.size());
        assertEquals("Vinicius Silva", resultado.get(0).getNome());
    }

    @Test
    void deveDeletarAlunoPorId() {
        Aluno aluno = criarAluno("Vinicius", Status.ATIVO);
        Aluno salvo = alunoRepository.save(aluno);

        alunoRepository.deleteById(salvo.getId());

        assertFalse(alunoRepository.findById(salvo.getId()).isPresent());
    }

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.DIURNO);
        return aluno;
    }
}
