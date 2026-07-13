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
        // Criando aluno ativo
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Thiago Silva");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("98765");
        this.alunoRepository.save(alunoAtivo);

        // Criando aluno inativo
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Beatriz Souza");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO); // Obrigatório: status INATIVO
        alunoInativo.setMatricula("54321");
        this.alunoRepository.save(alunoInativo);

        // Executa a busca pelos inativos
        List<Aluno> resultado = this.alunoRepository.findByStatusInativo();

        // Obrigatório: checar que apenas o aluno inativo é retornado
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
        Assert.assertEquals("Beatriz Souza", resultado.get(0).getNome());
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Marcos Oliveira");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.CONTABILIDADE);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("112233");
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> resultado = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(resultado.isEmpty());
    }

    @Test
    public void salvarEBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Paula Costa");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("445566");
        
        Aluno salvo = this.alunoRepository.save(aluno);
        Aluno buscado = this.alunoRepository.findById(salvo.getId()).orElse(null);

        Assert.assertNotNull(buscado);
        Assert.assertEquals("Paula Costa", buscado.getNome());
    }

    @Test
    public void deletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucas Rocha");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("778899");
        
        Aluno salvo = this.alunoRepository.save(aluno);
        this.alunoRepository.deleteById(salvo.getId());
        
        boolean existe = this.alunoRepository.existsById(salvo.getId());
        Assert.assertFalse(existe);
    }
}