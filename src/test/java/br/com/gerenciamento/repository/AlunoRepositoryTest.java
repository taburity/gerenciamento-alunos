package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.*;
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

    @Test
    public void deveEncontrarAlunosAtivos() {
        criarAluno("Ativo 1", Status.ATIVO);
        criarAluno("Inativo 1", Status.INATIVO);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();

        Assert.assertTrue(ativos.size() > 0);
        for (Aluno aluno : ativos) {
            Assert.assertEquals(Status.ATIVO, aluno.getStatus());
        }
    }

    @Test
    public void deveEncontrarAlunosInativos() {
        criarAluno("Ativo 2", Status.ATIVO);
        criarAluno("Inativo 2", Status.INATIVO);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.size() > 0);
        for (Aluno aluno : inativos) {
            Assert.assertEquals(Status.INATIVO, aluno.getStatus());
        }
    }

    @Test
    public void deveEncontrarAlunoPorNomeContendo() {
        criarAluno("Roberto Carlos", Status.ATIVO);

        List<Aluno> encontrados = alunoRepository.findByNomeContainingIgnoreCase("rob");

        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Roberto Carlos", encontrados.get(0).getNome());
    }

    @Test
    public void deveBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste ID");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999");

        Aluno salvo = alunoRepository.save(aluno);
        Aluno encontrado = alunoRepository.findById(salvo.getId()).orElse(null);

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Teste ID", encontrado.getNome());
    }

    //metodo auxiliar para quando eu precisar criar mais de um aluno
    private void criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setMatricula("123");
        alunoRepository.save(aluno);
    }
}
