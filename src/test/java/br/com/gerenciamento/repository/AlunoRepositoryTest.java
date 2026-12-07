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
class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("20260001");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    void findByStatusAtivo_retornaApenasAlunosAtivos() {
        Aluno ativo = alunoRepository.save(novoAluno("Ana Ativa", Status.ATIVO));
        Aluno inativo = alunoRepository.save(novoAluno("Bia Inativa", Status.INATIVO));

        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        assertTrue(resultado.stream().noneMatch(a -> a.getId().equals(inativo.getId())));
        assertTrue(resultado.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    void findByStatusInativo_retornaApenasAlunosInativos() {
        Aluno ativo = alunoRepository.save(novoAluno("Caio Ativo", Status.ATIVO));
        Aluno inativo = alunoRepository.save(novoAluno("Davi Inativo", Status.INATIVO));

        List<Aluno> resultado = alunoRepository.findByStatusInativo();

        assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        assertTrue(resultado.stream().noneMatch(a -> a.getId().equals(ativo.getId())));
        assertTrue(resultado.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
    }

    @Test
    void findByNomeContainingIgnoreCase_ignoraMaiusculasEMinusculas() {
        Aluno aluno = alunoRepository.save(novoAluno("Joaquim Zacarias", Status.ATIVO));

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("ZACAR");

        assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    void saveEFindById_retornaAlunoSalvo() {
        Aluno salvo = alunoRepository.save(novoAluno("Elisa Barbosa", Status.ATIVO));

        assertNotNull(salvo.getId());
        Aluno encontrado = alunoRepository.findById(salvo.getId()).orElseThrow();
        assertEquals("Elisa Barbosa", encontrado.getNome());
        assertEquals(Status.ATIVO, encontrado.getStatus());
    }

    @Test
    void deleteById_removeAluno() {
        Aluno salvo = alunoRepository.save(novoAluno("Fabio Nunes", Status.ATIVO));

        alunoRepository.deleteById(salvo.getId());

        assertTrue(alunoRepository.findById(salvo.getId()).isEmpty());
    }
}
