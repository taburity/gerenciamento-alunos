package br.com.gerenciamento.controller;


import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.ModelAndView;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioControllerTest {

    @Autowired
    private UsuarioController usuarioController;

    @Test
    public void testeLoginComCredenciaisInvalidasNaoRedirecionaParaIndex() throws Exception {
        Usuario usuarioFake = new Usuario();
        usuarioFake.setUser("usuario_errado");
        usuarioFake.setSenha("senha_errada");

        BindingResult bindingResult = new BeanPropertyBindingResult(usuarioFake, "usuario");
        MockHttpSession session = new MockHttpSession();

        ModelAndView modelAndView = this.usuarioController.login(usuarioFake, bindingResult, session);

        Assert.assertNotEquals("home/index", modelAndView.getViewName()); //não volta para o inicio
    }

    @Test
    public void testeCarregamentoPaginaLogin() {
        ModelAndView modelAndView = this.usuarioController.login();

        Assert.assertNotNull(modelAndView.getModel().get("usuario"));
    }

    @Test
    public void testeCarregamentoPaginaCadastro() {
        ModelAndView modelAndView = this.usuarioController.cadastrar();
        
        Assert.assertNotNull(modelAndView.getModel().get("usuario"));
    }

    @Test
    public void testeCarregamentoPaginaIndex() {
        ModelAndView modelAndView = this.usuarioController.index();
        
        Assert.assertNotNull(modelAndView.getModel().get("aluno"));
    }
}
