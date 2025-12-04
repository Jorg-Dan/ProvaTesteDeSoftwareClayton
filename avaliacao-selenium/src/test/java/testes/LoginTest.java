package testes;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import pageObject.LoginPO;

/**
 * Classe de testes automatizados para o login do sistema
 * Implementa os casos de teste definidos na planilha de planejamento
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTest extends BaseTest {

    /** Page Object da página de login */
    private static LoginPO loginPage;

    /**
     * Método executado antes de todos os testes
     * Inicializa o Page Object de login
     */
    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(driver);
    }

    /**
     * TC001 - Não deve logar com e-mail e senha vazios
     */
    @Test
    public void TC001_naoDeveLogarNoSistemaComEmailESenhaVazios() {
        loginPage.executarAcaoDeLogar("", "");

        String mensagem = loginPage.obterMensagem();

        assertEquals(mensagem, "Informe usuário e senha, os campos não podem ser brancos.");
    }

    /**
     * TC002 - Não deve logar com e-mail incorreto e senha vazia
     */
    @Test
    public void TC002_naoDeveLogarNoSistemaComEmailIncorretoESenhaVazia() {
        loginPage.executarAcaoDeLogar("123@123", "");

        String mensagem = loginPage.obterMensagem();

        assertEquals(mensagem, "Informe usuário e senha, os campos não podem ser brancos.");
    }

    /**
     * TC009 - Deve logar com e-mail e senha corretos
     */
    @Test
    public void TC009_DeveLogarNoSistemaComEmailESenhaCorretos() {
        loginPage.executarAcaoDeLogar("admin@admin.com", "admin@123");

        assertEquals(loginPage.obterTituloPagina(), "Controle de Produtos");
    }
}
