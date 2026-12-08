
package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula(matricula);
        return aluno;
    }

    // Teste 1: consulta um aluno pelo ID
    @Test
    public void getById() {
        Aluno aluno = criarAluno("Vinicius", "123456", Status.ATIVO);
        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(alunoSalvo.getId());

        Assert.assertEquals("Vinicius", alunoRetorno.getNome());
    }

    // Teste 2: verifica se o sistema impede o cadastro sem nome
    @Test
    public void salvarSemNome() {
        Aluno aluno = criarAluno(null, "123456", Status.ATIVO);

        Assert.assertThrows(ConstraintViolationException.class,
                () -> this.serviceAluno.save(aluno));
    }

    // Teste 3: verifica se um aluno válido pode ser cadastrado
    @Test
    public void salvarAlunoValido() {
        Aluno aluno = criarAluno("Maria Eduarda", "MAT100", Status.ATIVO);

        this.serviceAluno.save(aluno);

        Assert.assertEquals(1, this.alunoRepository.findAll().size());
        Assert.assertEquals("Maria Eduarda",
                this.alunoRepository.findAll().get(0).getNome());
    }

    // Teste 4: verifica se a consulta retorna somente alunos ativos
    @Test
    public void listarSomenteAlunosAtivos() {
        this.serviceAluno.save(
                criarAluno("Aluno Ativo", "ATV100", Status.ATIVO));

        this.serviceAluno.save(
                criarAluno("Aluno Inativo", "INA100", Status.INATIVO));

        Assert.assertEquals(1, this.serviceAluno.findByStatusAtivo().size());

        Assert.assertEquals("Aluno Ativo",
                this.serviceAluno.findByStatusAtivo().get(0).getNome());
    }
}
