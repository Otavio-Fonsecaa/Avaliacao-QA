package Page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
/*
 *	Classe base para criação das novas PagesObjects.
 *	Todas as pages devem ser herdadas dessa classe. 
 */
public abstract class BasePO {

    /**
     * Driver base que será usado pelas pages
     */
    protected WebDriver driver;

    /**
     * Construtor base para criação da fábrica de elementos (PageFactory).
     *
     * @param driver Driver da página atual.
     */
    public BasePO(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    /**
     * Método que retorna o título da página atual.
     * 
     * @return
     */
    public String obterTituloPagina() {
        return driver.getTitle();
    }

    /**
     * Método que sabe escrever em qualquer WebElement do tipo Input e dá um TAB ao
     * final.
     * 
     * @param input Input ao qual será escrito.
     * @param texto Texto que será escrito no Input.
     */
    public void escrever(WebElement input, String texto) {
        input.clear(); // Comando resposável por limpar as caixas de texto do site para evitar conflito
                       // entre os testes.
        input.sendKeys(texto + Keys.TAB);
    }
}
