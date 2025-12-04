package pageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object para a página de Cadastro de Produtos
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
public class ProdutoPO extends BasePO {

    public ProdutoPO(WebDriver driver) {
        super(driver);
    }

    // ==================== ELEMENTOS DA PÁGINA ====================

    @FindBy(id = "btn-adicionar")
    public WebElement buttonCriar;

    @FindBy(css = "table.table tbody")
    public WebElement tabelaProdutos;

    @FindBy(id = "codigo")
    public WebElement inputCodigo;

    @FindBy(id = "nome")
    public WebElement inputNome;

    @FindBy(id = "quantidade")
    public WebElement inputQuantidade;

    @FindBy(id = "valor")
    public WebElement inputValor;

    @FindBy(id = "data")
    public WebElement inputData;

    @FindBy(id = "btn-salvar")
    public WebElement buttonSalvar;

    @FindBy(id = "btn-sair")
    public WebElement buttonSair;

    @FindBy(id = "mensagem")
    public WebElement spanMensagem;

    @FindBy(id = "cadastro-produto")
    public WebElement modalCadastro;

    // ==================== MÉTODOS ====================

    public String obterMensagem() {
        return this.spanMensagem.getText();
    }

    public void escrever(WebElement input, String texto) {
        input.clear();
        input.sendKeys(texto + Keys.TAB);
    }

    public String obterTituloPagina() {
        return driver.getTitle();
    }

    /**
     * Abre o modal usando JavaScript (mais confiável)
     */
    public void clicarBotaoCriar() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("$('#cadastro-produto').modal('show');");
    }

    public void clicarBotaoSalvar() {
        buttonSalvar.click();
    }

    /**
     * Fecha o modal usando JavaScript
     */
    public void clicarBotaoSair() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("$('#cadastro-produto').modal('hide');");
    }

    public void preencherFormulario(String codigo, String nome, String quantidade, String valor, String data) {
        escrever(inputCodigo, codigo);
        escrever(inputNome, nome);
        escrever(inputQuantidade, quantidade);
        escrever(inputValor, valor);
        escrever(inputData, data);
    }

    public void executarAcaoDeCadastrar(String codigo, String nome, String quantidade, String valor, String data) {
        clicarBotaoCriar();
        preencherFormulario(codigo, nome, quantidade, valor, data);
        clicarBotaoSalvar();
    }

    public boolean modalEstaVisivel() {
        try {
            return modalCadastro.isDisplayed() && 
                   modalCadastro.getAttribute("class").contains("show");
        } catch (Exception e) {
            return false;
        }
    }

    public String obterConteudoTabela() {
        return tabelaProdutos.getAttribute("innerHTML");
    }

    public boolean produtoEstaNaTabela(String codigo) {
        String conteudo = obterConteudoTabela();
        return conteudo.contains(codigo);
    }
}