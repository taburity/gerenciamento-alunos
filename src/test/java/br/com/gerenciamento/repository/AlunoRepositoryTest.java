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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno novoAluno(String nome, String matricula, Status status, Turno turno, Curso curso) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setStatus(status);
        aluno.setTurno(turno);
        aluno.setCurso(curso);
        return aluno;
    }

    @Test
    public void findByStatusAtivoRetornaApenasAlunosAtivos() {
        Aluno ativo = alunoRepository.save(
                novoAluno("Pedro Henrique", "MAT001", Status.ATIVO, Turno.MATUTINO, Curso.INFORMATICA)
        );
        Aluno inativo = alunoRepository.save(
                novoAluno("Camila Rocha", "MAT002", Status.INATIVO, Turno.NOTURNO, Curso.ENFERMAGEM)
        );

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByStatusInativoRetornaApenasAlunosInativos() {
        Aluno ativo = alunoRepository.save(
                novoAluno("Thiago Alves", "MAT003", Status.ATIVO, Turno.MATUTINO, Curso.ADMINISTRACAO)
        );
        Aluno inativo = alunoRepository.save(
                novoAluno("Juliana Melo", "MAT004", Status.INATIVO, Turno.NOTURNO, Curso.BIOMEDICINA)
        );

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseBuscaSemDiferenciarMaiusculas() {
        alunoRepository.save(
                novoAluno("Fernanda Oliveira", "MAT005", Status.ATIVO, Turno.MATUTINO, Curso.DIREITO)
        );

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("fernanda");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Fernanda Oliveira", resultado.get(0).getNome());
    }

    @Test
    public void salvarERemoverAlunoNoRepositorio() {
        Aluno salvo = alunoRepository.save(
                novoAluno("Diego Martins", "MAT006", Status.ATIVO, Turno.NOTURNO, Curso.CONTABILIDADE)
        );
        Assert.assertNotNull(salvo.getId());

        alunoRepository.deleteById(salvo.getId());
        Optional<Aluno> buscado = alunoRepository.findById(salvo.getId());
        Assert.assertFalse(buscado.isPresent());
    }
}