package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    void deveRetornarApenasAlunosInativos() {
        criarESalvarAluno("Aluno Ativo", "1001", Status.ATIVO);
        Aluno alunoInativo = criarESalvarAluno("Aluno Inativo", "1002", Status.INATIVO);

        List<Aluno> resultado = alunoRepository.findByStatusInativo();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getId()).isEqualTo(alunoInativo.getId());
        assertThat(resultado.get(0).getStatus()).isEqualTo(Status.INATIVO);
    }

    @Test
    void deveRetornarApenasAlunosAtivos() {
        Aluno alunoAtivo = criarESalvarAluno("Carlos Ativo", "1003", Status.ATIVO);
        criarESalvarAluno("Carlos Inativo", "1004", Status.INATIVO);

        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getId()).isEqualTo(alunoAtivo.getId());
        assertThat(resultado.get(0).getStatus()).isEqualTo(Status.ATIVO);
    }

    @Test
    void devePesquisarAlunoPorNomeIgnorandoMaiusculasEMinusculas() {
        Aluno aluno = criarESalvarAluno("Mariana Oliveira", "1005", Status.ATIVO);
        criarESalvarAluno("Pedro Santos", "1006", Status.ATIVO);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("mArIaNa");

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getId()).isEqualTo(aluno.getId());
        assertThat(resultado.get(0).getNome()).isEqualTo("Mariana Oliveira");
    }

    @Test
    void deveRetornarListaVaziaQuandoNomeNaoExistir() {
        criarESalvarAluno("Fernanda Lima", "1007", Status.ATIVO);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("Inexistente");

        assertThat(resultado).isEmpty();
    }

    private Aluno criarESalvarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setTurno(Turno.NOTURNO);
        return alunoRepository.saveAndFlush(aluno);
    }
}
