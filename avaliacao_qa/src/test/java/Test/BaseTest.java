package Test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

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

        // 1. Criar as opções do Chrome
        ChromeOptions options = new ChromeOptions();

        // 2. Desativar o preenchimento automático e o gerenciador de senhas do Google
        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // 3. Adicionar argumentos para evitar outros pop-ups de automação
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-notifications");

        // Remove a barra "O Chrome está sendo controlado por um software de teste"
        options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });

        // 4. Iniciar o driver passando as opções configuradas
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