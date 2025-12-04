package testes;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import pageObject.LoginPO;
import pageObject.ProdutoPO;

/**
 * Classe de testes automatizados para o cadastro de produtos
 * Implementa os casos de teste definidos na planilha de planejamento
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ProdutoTest extends BaseTest {

    private static ProdutoPO produtoPage;
    private static LoginPO loginPage;

    /**
     * Método executado antes de todos os testes
     * Faz login no sistema e inicializa o Page Object de produtos
     */
    @BeforeClass
    public static void prepararTestes() {
        // Primeiro faz login no sistema
        loginPage = new LoginPO(driver);
        loginPage.executarAcaoDeLogar("admin@admin.com", "admin@123");
        
        // Aguarda carregar a página de produtos
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Inicializa o Page Object de produtos
        produtoPage = new ProdutoPO(driver);
    }

    /**
     * TC006 - Não deve cadastrar produto com todos os campos vazios
     */
    @Test
    public void TC006_naoDeveCadastrarProdutoComTodosOsCamposVazios() {
        // Abre o modal de cadastro
        produtoPage.clicarBotaoCriar();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Tenta salvar sem preencher nenhum campo
        produtoPage.clicarBotaoSalvar();
        
        // Obtém a mensagem de erro exibida
        String mensagem = produtoPage.obterMensagem();
        
        // Verifica se a mensagem de erro está correta
        assertEquals("Todos os campos são obrigatórios para o cadastro!", mensagem);
        
        // Fecha o modal para o próximo teste
        produtoPage.clicarBotaoSair();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * TC007 - Não deve cadastrar produto com apenas o campo Código preenchido
     */
    @Test
    public void TC007_naoDeveCadastrarProdutoComApenasCampoCodigoPreenchido() {
        // Abre o modal de cadastro
        produtoPage.clicarBotaoCriar();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Preenche apenas o campo código
        produtoPage.preencherFormulario("001", "", "", "", "");
        
        // Tenta salvar o produto
        produtoPage.clicarBotaoSalvar();
        
        // Obtém a mensagem de erro exibida
        String mensagem = produtoPage.obterMensagem();
        
        // Verifica se a mensagem de erro está correta
        assertEquals("Todos os campos são obrigatórios para o cadastro!", mensagem);
        
        // Fecha o modal
        produtoPage.clicarBotaoSair();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * TC009 - Deve cadastrar produto com sucesso quando todos os campos preenchidos
     */
    @Test
    public void TC009_deveCadastrarProdutoComTodosOsCamposPreenchidos() {
        // Abre o modal de cadastro
        produtoPage.clicarBotaoCriar();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Preenche todos os campos com dados válidos
        produtoPage.preencherFormulario(
            "PROD001",
            "Notebook Dell",
            "10",
            "3500.00",
            "03/12/2025"
        );
        
        // Clica em salvar
        produtoPage.clicarBotaoSalvar();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verifica se o produto foi adicionado na tabela
        assertTrue("O produto deveria aparecer na tabela após o cadastro", 
                   produtoPage.produtoEstaNaTabela("PROD001"));
    }
}