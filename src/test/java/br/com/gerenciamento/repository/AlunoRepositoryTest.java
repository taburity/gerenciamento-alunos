package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Aluno;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlunoRepositoryTest {

    @Test
    void findByStatusAtivoDeveDeclararQueryParaStatusAtivo() throws NoSuchMethodException {
        Method metodo = AlunoRepository.class.getMethod("findByStatusAtivo");
        Query query = metodo.getAnnotation(Query.class);

        org.junit.jupiter.api.Assertions.assertNotNull(query);
        assertTrue(query.value().contains("a.status = 'ATIVO'"));
    }

    @Test
    void findByStatusInativoDeveDeclararQueryParaStatusInativo() throws NoSuchMethodException {
        Method metodo = AlunoRepository.class.getMethod("findByStatusInativo");
        Query query = metodo.getAnnotation(Query.class);

        org.junit.jupiter.api.Assertions.assertNotNull(query);
        assertTrue(query.value().contains("i.status = 'INATIVO'"));
    }

    @Test
    void findByNomeContainingIgnoreCaseDeveReceberStringERetornarListaDeAluno() throws NoSuchMethodException {
        Method metodo = AlunoRepository.class.getMethod("findByNomeContainingIgnoreCase", String.class);

        assertEquals(String.class, metodo.getParameterTypes()[0]);
        assertEquals(List.class, metodo.getReturnType());
    }

    @Test
    void repositoryDeveEstenderJpaRepositoryDeAlunoComIdLong() {
        Type interfaceGenerica = AlunoRepository.class.getGenericInterfaces()[0];
        ParameterizedType tipo = (ParameterizedType) interfaceGenerica;

        assertEquals(JpaRepository.class, tipo.getRawType());
        assertEquals(Aluno.class, tipo.getActualTypeArguments()[0]);
        assertEquals(Long.class, tipo.getActualTypeArguments()[1]);
    }
}
