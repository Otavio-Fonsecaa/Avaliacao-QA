package Test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Classe base que serve de herança para todas as classes de teste.
 */
public abstract class BaseTest {

    /** Driver do navegador da página atual. */
    protected static WebDriver driver;

    /** Caminho base da URL do sistema a ser testado. */
    private static final String URL_BASE = "https://www.saucedemo.com";

    /** Caminho relativo do driver ao projeto referente ao path. */
    private static final String CAMINHO_DRIVER = "C:/workspace/vsCode/Avaliação_QA/avaliacao_qa/src/test/resources/drivers/chromedriver.exe";

    /**
     * Método para iniciar o driver do navegador antes de qualquer classe de teste.
     */
    @BeforeClass
    public static void iniciar() {
        System.setProperty("webdriver.chrome.driver", CAMINHO_DRIVER);

        // Cria as opções e adiciona o modo anônimo e bloqueio de pop-up
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--disable-save-password-bubble");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get(URL_BASE);
    }

    /**
     * Método para finalizar o driver do navegador depois de qualquer classe de
     * teste.
     */

    @AfterClass
    public static void finalizar() {
        if (driver != null) {
            driver.quit();
        }
    }

}