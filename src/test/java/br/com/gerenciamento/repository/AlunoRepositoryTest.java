package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivoDeveRetornarApenasAlunosAtivos() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("João Silva");
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setMatricula("2024001");

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Pedro Costa");
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setMatricula("2024002");

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = alunoRepository.findByStatusAtivo();

        assertEquals(1, alunosAtivos.size());
        assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
        assertEquals("João Silva", alunosAtivos.get(0).getNome());
    }

    @Test
    public void findByStatusInativoDeveRetornarApenasAlunosInativos() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Carlos Oliveira");
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setMatricula("2024003");

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Ana Paula");
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setMatricula("2024004");

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> alunosInativos = alunoRepository.findByStatusInativo();

        assertEquals(1, alunosInativos.size());
        assertEquals(Status.INATIVO, alunosInativos.get(0).getStatus());
        assertEquals("Ana Paula", alunosInativos.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCaseDeveEncontrarAlunosPorParteDoNome() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Roberto Silva Santos");
        aluno1.setStatus(Status.ATIVO);
        aluno1.setCurso(Curso.BIOMEDICINA);
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setMatricula("2024005");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("João Oliveira");
        aluno2.setStatus(Status.ATIVO);
        aluno2.setCurso(Curso.DIREITO);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setMatricula("2024006");

        alunoRepository.save(aluno1);
        alunoRepository.save(aluno2);

        List<Aluno> alunosComSilva = alunoRepository.findByNomeContainingIgnoreCase("Silva");

        assertEquals(1, alunosComSilva.size());
        assertTrue(alunosComSilva.get(0).getNome().contains("Silva"));
    }

    @Test
    public void findByNomeContainingIgnoreCaseDeveSerCaseInsensitive() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Mariana COSTA");
        aluno1.setStatus(Status.ATIVO);
        aluno1.setCurso(Curso.CONTABILIDADE);
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setMatricula("2024007");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Felipe Santos");
        aluno2.setStatus(Status.ATIVO);
        aluno2.setCurso(Curso.ENFERMAGEM);
        aluno2.setTurno(Turno.MATUTINO);
        aluno2.setMatricula("2024008");

        alunoRepository.save(aluno1);
        alunoRepository.save(aluno2);

        List<Aluno> resultadoMinusculo = alunoRepository.findByNomeContainingIgnoreCase("costa");
        List<Aluno> resultadoMaiusculo = alunoRepository.findByNomeContainingIgnoreCase("COSTA");

        assertEquals(1, resultadoMinusculo.size());
        assertEquals(1, resultadoMaiusculo.size());
        assertEquals("Mariana COSTA", resultadoMinusculo.get(0).getNome());
        assertEquals("Mariana COSTA", resultadoMaiusculo.get(0).getNome());
    }
}