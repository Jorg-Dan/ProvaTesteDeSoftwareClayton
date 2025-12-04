package pageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object para a página de Login
 * Mapeia todos os elementos da tela de login e fornece métodos para interação
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
public class LoginPO extends BasePO {

    /**
     * Construtor que inicializa o Page Object com o WebDriver
     * @param driver WebDriver para controle do navegador
     */
    public LoginPO(WebDriver driver) {
        super(driver);
    }

    /** Campo de input para o e-mail do usuário */
    @FindBy(id = "email")
    public WebElement inputEmail;

    /** Campo de input para a senha do usuário */
    @FindBy(id = "senha")
    public WebElement inputSenha;

    /** Botão "Entrar" que submete o formulário de login */
    @FindBy(id = "btn-entrar")
    public WebElement buttonEntrar;

    /** Span que exibe mensagens de erro de validação */
    @FindBy(id = "mensagem")
    public WebElement spanMensagem;

    /**
     * Obtém a mensagem de erro exibida na tela
     * @return String com o texto da mensagem de erro
     */
    public String obterMensagem() {
        return this.spanMensagem.getText();
    }

    /**
     * Escreve texto em um campo de input, limpando o conteúdo anterior
     * @param input Elemento WebElement do campo
     * @param texto Texto a ser digitado
     */
    public void escrever(WebElement input, String texto) {
        input.clear();
        input.sendKeys(texto + Keys.TAB);
    }

    /**
     * Obtém o título da página atual
     * @return String com o título da página
     */
    public String obterTituloPagina() {
        return driver.getTitle();
    }

    /**
     * Executa a ação de login preenchendo os campos e clicando no botão
     * @param email E-mail do usuário
     * @param senha Senha do usuário
     */
    public void executarAcaoDeLogar(String email, String senha) {
        escrever(inputEmail, email);
        escrever(inputSenha, senha);
        buttonEntrar.click();
    }
}
