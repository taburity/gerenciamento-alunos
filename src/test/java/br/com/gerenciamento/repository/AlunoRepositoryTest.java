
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
import java.util.UUID;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    //TESTE 1: Salvar um aluno
    @Test
    public void salvarAluno() {
        Aluno aluno = criarAluno("Joao Silva", Status.ATIVO);

        Aluno alunoSalvo = alunoRepository.save(aluno);

        Assert.assertNotNull(alunoSalvo.getId());
        Assert.assertEquals(aluno.getNome(), alunoSalvo.getNome());
    }

    //TESTE 2: Buscar somente alunos ativos
    @Test
    public void buscarAlunosAtivos() {
        Aluno alunoAtivo = criarAluno("Aluno Ativo", Status.ATIVO);
        Aluno alunoInativo = criarAluno("Aluno Inativo", Status.INATIVO);

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = alunoRepository.findByStatusAtivo();

        Assert.assertFalse(alunosAtivos.isEmpty());

        for (Aluno aluno : alunosAtivos) {
            Assert.assertEquals(Status.ATIVO, aluno.getStatus());
        }
    }

    //TESTE 3: Buscar alunos inativos
    @Test
    public void buscarAlunosInativos() {
        Aluno aluno = criarAluno("Aluno Inativo", Status.INATIVO);

        alunoRepository.save(aluno);

        List<Aluno> alunosInativos =
                alunoRepository.findByStatusInativo();

        Assert.assertFalse(alunosInativos.isEmpty());

        for (Aluno encontrado : alunosInativos) {
            Assert.assertEquals(Status.INATIVO, encontrado.getStatus());
        }
    }

    //TESTE 4: Buscar aluno pelo nome ignorando maiúsculas
    @Test
    public void buscarAlunoPorNome() {
        Aluno aluno = criarAluno("Carlos Silva", Status.ATIVO);

        alunoRepository.save(aluno);

        List<Aluno> encontrados =
                alunoRepository.findByNomeContainingIgnoreCase("carlos");

        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertTrue(
                encontrados.stream().anyMatch(
                        encontrado -> encontrado.getMatricula()
                                .equals(aluno.getMatricula())
                )
        );
    }

    //Método auxiliar para criar alunos
    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setMatricula(UUID.randomUUID().toString());
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.MATUTINO);

        return aluno;
    }
}
