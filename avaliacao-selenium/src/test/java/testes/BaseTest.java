package testes;

import java.time.Duration;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Classe base para todos os testes do projeto
 * Usa WebDriverManager para gerenciar o ChromeDriver automaticamente
 * 
 * @author FábioMelo/JorgeDaniel
 * @version 1.0
 */
public class BaseTest {

    protected static WebDriver driver;

    private static final String URL_BASE = "file:///C://Users//36129382024.1n//Downloads//avaliacao-seleniumvalendo//avaliacao-selenium//sistema//login.html";

    @BeforeClass
    public static void iniciar() {
        // WebDriverManager baixa o ChromeDriver automaticamente
        WebDriverManager.chromedriver().setup();
        
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(URL_BASE);
    }

    @AfterClass
    public static void finalizar() {
        driver.quit();
    }
}