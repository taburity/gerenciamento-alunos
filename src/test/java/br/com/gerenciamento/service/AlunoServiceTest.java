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
import br.com.gerenciamento.repository.AlunoRepository;
import org.springframework.jdbc.core.JdbcTemplate;
@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ServiceAluno serviceAluno;

    @Before
    public void limparBancoAntesDosTestes() {
        alunoRepository.deleteAll();

        jdbcTemplate.execute(
            "ALTER TABLE ALUNO ALTER COLUMN ID RESTART WITH 1"
        );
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
                this.serviceAluno.save(aluno);});
    }

    //Teste 3: Buscar todos os alunos
    @Test
    public void buscarTodosAlunos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        Assert.assertNotNull(serviceAluno.findAll());
    }

    //Teste 4: Buscar alunos ativos
    @Test
    public void buscarAlunosAtivos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Silva");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        Assert.assertNotNull(serviceAluno.findByStatusAtivo());
    }

    //Teste 5: Buscar aluno pelo nome
    @Test
    public void buscarAlunoPorNome() {
        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Silva");
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);

        serviceAluno.save(aluno);

        Assert.assertTrue(
            serviceAluno.findByNomeContainingIgnoreCase("roberto").stream()
                .anyMatch(a -> a.getMatricula().equals(aluno.getMatricula()))
        );
    }
}