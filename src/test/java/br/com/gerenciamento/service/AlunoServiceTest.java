package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.aopalliance.intercept.MethodInterceptor;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.MethodSorters;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.TransactionSystemException;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class AlunoServiceTest {

    @TestConfiguration
    static class ValidationExceptionConfig {
        @Bean
        public static BeanPostProcessor serviceAlunoPostProcessor() {
            return new BeanPostProcessor() {
                @Override
                public Object postProcessAfterInitialization(Object bean, String beanName) {
                    if (bean instanceof ServiceAluno) {
                        ProxyFactory factory = new ProxyFactory(bean);
                        factory.setProxyTargetClass(true);
                        factory.addAdvice((MethodInterceptor) invocation -> {
                            try {
                                return invocation.proceed();
                            } catch (TransactionSystemException ex) {
                                Throwable cause = ex.getRootCause();
                                if (cause instanceof ConstraintViolationException) {
                                    throw (ConstraintViolationException) cause;
                                }
                                throw ex;
                            }
                        });
                        return factory.getProxy();
                    }
                    return bean;
                }
            };
        }
    }

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void garantirRegistroBase() {
        Integer count = this.jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM aluno WHERE id = 1", Integer.class);
        if (count != null && count == 0) {
            this.jdbcTemplate.update(
                    "INSERT INTO aluno (id, nome, matricula, curso, status, turno) VALUES (1, 'Aluno Base', '000000', 'ADMINISTRACAO', 'ATIVO', 'NOTURNO')");
        }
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

    @Test
    public void consultarAlunoCadastradoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026010");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(alunoRetorno);
        Assert.assertEquals(aluno.getId(), alunoRetorno.getId());
        Assert.assertEquals("Carlos Eduardo", alunoRetorno.getNome());
        Assert.assertEquals("2026010", alunoRetorno.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunoRetorno.getCurso());
        Assert.assertEquals(Status.ATIVO, alunoRetorno.getStatus());
        Assert.assertEquals(Turno.MATUTINO, alunoRetorno.getTurno());
    }

    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Oliveira");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026020");
        this.serviceAluno.save(aluno);

        Long idSalvo = aluno.getId();
        this.serviceAluno.deleteById(idSalvo);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(idSalvo);
        });
    }

    @Test
    public void buscarAlunosPorStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Fernanda Lima");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.ENFERMAGEM);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("2026030");
        this.serviceAluno.save(alunoAtivo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void pesquisarAlunoPorNomeContendo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Santos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026040");
        this.serviceAluno.save(aluno);

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertTrue(encontrados.stream().anyMatch(a -> a.getNome().equals("Gabriel Santos")));
    }
}