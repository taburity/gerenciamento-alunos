package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UsuarioRepositoryTest {

    @Test
    void findByEmailDeveDeclararQueryComParametroEmail() throws NoSuchMethodException {
        Method metodo = UsuarioRepository.class.getMethod("findByEmail", String.class);
        Query query = metodo.getAnnotation(Query.class);

        org.junit.jupiter.api.Assertions.assertNotNull(query);
        assertTrue(query.value().contains("e.email = :email"));
    }

    @Test
    void buscarLoginDeveDeclararQueryComUsuarioESenha() throws NoSuchMethodException {
        Method metodo = UsuarioRepository.class.getMethod("buscarLogin", String.class, String.class);
        Query query = metodo.getAnnotation(Query.class);

        org.junit.jupiter.api.Assertions.assertNotNull(query);
        assertTrue(query.value().contains("l.user = :user and l.senha = :senha"));
    }

    @Test
    void findByEmailDeveReceberStringERetornarUsuario() throws NoSuchMethodException {
        Method metodo = UsuarioRepository.class.getMethod("findByEmail", String.class);

        assertEquals(String.class, metodo.getParameterTypes()[0]);
        assertEquals(Usuario.class, metodo.getReturnType());
    }

    @Test
    void repositoryDeveEstenderJpaRepositoryDeUsuarioComIdLong() {
        Type interfaceGenerica = UsuarioRepository.class.getGenericInterfaces()[0];
        ParameterizedType tipo = (ParameterizedType) interfaceGenerica;

        assertEquals(JpaRepository.class, tipo.getRawType());
        assertEquals(Usuario.class, tipo.getActualTypeArguments()[0]);
        assertEquals(Long.class, tipo.getActualTypeArguments()[1]);
    }
}
