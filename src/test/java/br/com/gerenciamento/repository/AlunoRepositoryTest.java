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
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

   
    // TESTE #1 -   Buscar alunos inativos
    
    @Test
    public void buscarAlunosInativos() {
        // Cria e salva um aluno ATIVO
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Carlos Ativo");
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111111");
        this.alunoRepository.save(alunoAtivo);

        // Cria e salva um aluno INATIVO
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Maria Inativa");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("222222");
        this.alunoRepository.save(alunoInativo);

        // Executa o método obrigatório da atividade
        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        // Verifica se a lista encontrou alunos e se todos são INATIVOS
        Assert.assertFalse(inativos.isEmpty());
        for (Aluno aluno : inativos) {
            Assert.assertEquals(Status.INATIVO, aluno.getStatus());
        }
    }

    
    // TESTE #2 - Caminho Feliz (Salvar)
    
    @Test
    public void salvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("João Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333333");

        Aluno salvo = this.alunoRepository.save(aluno);

        // Verifica se foi salvo e recebeu um ID gerado pelo banco
        Assert.assertNotNull(salvo.getId());
    }

    
    // TESTE #3 - Buscar por ID
    
    @Test
    public void buscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Souza");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("444444");

        Aluno salvo = this.alunoRepository.save(aluno);

        // Busca pelo ID gerado
        Optional<Aluno> retornado = this.alunoRepository.findById(salvo.getId());

        // Verifica se o aluno existe no banco e se o nome está correto
        Assert.assertTrue(retornado.isPresent());
        Assert.assertEquals("Ana Souza", retornado.get().getNome());
    }

    
    // TESTE #4 - Deletar Aluno
    
    @Test
    public void deletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("555555");

        Aluno salvo = this.alunoRepository.save(aluno);
        Long id = salvo.getId();

        // Deleta o aluno do banco
        this.alunoRepository.deleteById(id);

        // Tenta buscar o aluno deletado
        Optional<Aluno> retornado = this.alunoRepository.findById(id);

        // Verifica se ele realmente não existe mais no banco
        Assert.assertFalse(retornado.isPresent());
    }
}