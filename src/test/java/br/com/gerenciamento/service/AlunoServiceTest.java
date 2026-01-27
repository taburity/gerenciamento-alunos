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

    @Test
    public void findAll() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        List<Aluno> listaAlunos = this.serviceAluno.findAll();
        Assert.assertFalse(listaAlunos.isEmpty()); // Verifica se a lista não está vazia
    }

    @Test
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Alcantara");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222");
        this.serviceAluno.save(aluno);

        // Busca o aluno para obter o ID gerado pelo banco HSQLDB
        Aluno alunoSalvo = this.serviceAluno.findByNomeContainingIgnoreCase("Pedro Alcantara").get(0);
        Long id = alunoSalvo.getId();

        this.serviceAluno.deleteById(id);

        // Verifica se o aluno foi removido com sucesso
        Assert.assertTrue(this.serviceAluno.findAll().stream().noneMatch(a -> a.getId().equals(id)));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ana Ativa");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.BIOMEDICINA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("888777");
        this.serviceAluno.save(alunoAtivo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();
        // Valida se o filtro retorna apenas alunos com status ATIVO
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus().equals(Status.ATIVO)));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("JOÃO DA SILVA");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999000");
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("joão");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("JOÃO DA SILVA", resultado.get(0).getNome());
    }
}
