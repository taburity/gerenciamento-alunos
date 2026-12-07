package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno criarAlunoValido(String nome, String matricula, Status status, Turno turno, Curso curso) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setStatus(status);
        aluno.setTurno(turno);
        aluno.setCurso(curso);
        return aluno;
    }

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void buscarAlunoPorIdCadastrado() {
        Aluno aluno = criarAlunoValido("Gabriel Rocha", "202609", Status.ATIVO, Turno.MATUTINO, Curso.INFORMATICA);
        serviceAluno.save(aluno);

        List<Aluno> encontrados = serviceAluno.findByNomeContainingIgnoreCase("Gabriel Rocha");
        Assert.assertFalse(encontrados.isEmpty());
        Long idCadastrado = encontrados.get(0).getId();

        Aluno consultado = serviceAluno.getById(idCadastrado);
        Assert.assertEquals(idCadastrado, consultado.getId());
        Assert.assertEquals("Gabriel Rocha", consultado.getNome());
    }

    @Test
    public void salvarEBuscarPorStatusAtivo() {
        Aluno ativo = criarAlunoValido("Lucas Andrade", "202601", Status.ATIVO, Turno.MATUTINO, Curso.INFORMATICA);
        Aluno inativo = criarAlunoValido("Beatriz Lima", "202602", Status.INATIVO, Turno.NOTURNO, Curso.DIREITO);

        serviceAluno.save(ativo);
        serviceAluno.save(inativo);

        List<Aluno> ativos = serviceAluno.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> "Lucas Andrade".equals(a.getNome())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> "Beatriz Lima".equals(a.getNome())));
    }

    @Test
    public void pesquisarPorNomeIgnorandoMaiusculasEMinusculas() {
        Aluno aluno = criarAlunoValido("Mariana Silva", "202603", Status.ATIVO, Turno.MATUTINO, Curso.CONTABILIDADE);
        serviceAluno.save(aluno);

        List<Aluno> encontrados = serviceAluno.findByNomeContainingIgnoreCase("mariana");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertEquals("Mariana Silva", encontrados.get(0).getNome());
    }

    @Test
    public void removerAlunoPorId() {
        Aluno aluno = criarAlunoValido("Rafael Costa", "202604", Status.ATIVO, Turno.NOTURNO, Curso.ADMINISTRACAO);
        serviceAluno.save(aluno);

        Long idSalvo = serviceAluno.findByNomeContainingIgnoreCase("Rafael Costa").get(0).getId();
        serviceAluno.deleteById(idSalvo);

        List<Aluno> restantes = serviceAluno.findAll();
        Assert.assertFalse(restantes.stream().anyMatch(a -> a.getId().equals(idSalvo)));
    }
}