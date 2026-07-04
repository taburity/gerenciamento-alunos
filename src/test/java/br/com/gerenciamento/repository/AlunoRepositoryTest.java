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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Aluno Ativo Teste");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setMatricula("111222");
        alunoAtivo.setStatus(Status.ATIVO);
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Aluno Inativo Teste");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setMatricula("333444");
        alunoInativo.setStatus(Status.INATIVO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> resultado = this.alunoRepository.findByStatusInativo();

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Aluno Inativo Teste", resultado.get(0).getNome());
        
        boolean contemAtivo = resultado.stream().anyMatch(a -> a.getNome().equals("Aluno Ativo Teste"));
        Assert.assertFalse(contemAtivo);
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Mariana Silva");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.BIOMEDICINA);
        alunoAtivo.setMatricula("555666");
        alunoAtivo.setStatus(Status.ATIVO);
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> resultado = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(resultado.isEmpty());
    }

    @Test
    public void salvarEBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setMatricula("777888");
        aluno.setStatus(Status.ATIVO);
        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        Aluno alunoBuscado = this.alunoRepository.findById(alunoSalvo.getId()).orElse(null);
        Assert.assertNotNull(alunoBuscado);
        Assert.assertEquals("Carlos Eduardo", alunoBuscado.getNome());
    }

    @Test
    public void deletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Para Deletar");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setMatricula("999000");
        aluno.setStatus(Status.ATIVO);
        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        this.alunoRepository.deleteById(alunoSalvo.getId());

        Aluno alunoBuscado = this.alunoRepository.findById(alunoSalvo.getId()).orElse(null);
        Assert.assertNull(alunoBuscado);
    }
}