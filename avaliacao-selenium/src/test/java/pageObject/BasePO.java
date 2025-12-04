package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Classe base para todos os Page Objects do projeto
 * Implementa o padrão Page Factory do Selenium WebDriver
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
public class BasePO {
    
    /** WebDriver compartilhado entre todos os Page Objects */
    protected WebDriver driver;

    /**
     * Construtor que inicializa o Page Object
     * Utiliza o PageFactory para inicializar os elementos mapeados com @FindBy
     * 
     * @param driver WebDriver para controle do navegador
     */
    public BasePO(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}
