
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

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    // Teste 1: retorna somente alunos ativos
    @Test
    public void findByStatusAtivo() {
        alunoRepository.save(criarAluno("Aluno Ativo", "ATV01", Status.ATIVO));
        alunoRepository.save(criarAluno("Aluno Inativo", "INA01", Status.INATIVO));

        List<Aluno> alunosAtivos = alunoRepository.findByStatusAtivo();

        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals("Aluno Ativo", alunosAtivos.get(0).getNome());
    }

    // Teste 2: salva um aluno no banco
    @Test
    public void salvarAluno() {
        Aluno aluno = alunoRepository.save(
                criarAluno("Maria", "MAT02", Status.ATIVO));

        Assert.assertNotNull(aluno.getId());
    }

    // Teste 3: busca um aluno pelo ID
    @Test
    public void buscarAlunoPorId() {
        Aluno aluno = alunoRepository.save(
                criarAluno("Joao Guilherme", "MAT03", Status.ATIVO));

        Aluno encontrado = alunoRepository.findById(aluno.getId()).orElse(null);

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Joao Guilherme", encontrado.getNome());
    }

    // Teste 4: pesquisa alunos pelo nome
    @Test
    public void buscarAlunoPorNome() {
        alunoRepository.save(
                criarAluno("Ana Maria", "MAT04", Status.ATIVO));

        List<Aluno> encontrados =
                alunoRepository.findByNomeContainingIgnoreCase("ana");

        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Ana Maria", encontrados.get(0).getNome());
    }
}
