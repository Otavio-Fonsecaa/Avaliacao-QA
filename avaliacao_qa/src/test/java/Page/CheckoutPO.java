package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Builder.CheckoutBuilder;

public class CheckoutPO extends BasePO {

    // #region WebElements
    @FindBy(id = "checkout")
    public WebElement buttonCheckout;

    @FindBy(xpath = "//span[@class='title']")
    public WebElement textoCheckout;

    public String obterTextoCheckout() {
        return textoCheckout.getText();
    }

    @FindBy(css = "#first-name")
    public WebElement inputNome;

    @FindBy(css = "#last-name")
    public WebElement inputSobrenome;

    @FindBy(css = "#postal-code")
    public WebElement inputZIP;

    @FindBy(id = "continue")
    public WebElement buttonContinue;

    @FindBy(css = ".error-message-container.error")
    public WebElement mensagemErroCheckout;
    public String obterMensagemErroCheckout(){
        return mensagemErroCheckout.getText();
    } 

    @FindBy(id = "finish")
    public WebElement buttonFinalizar;

    /**
     * Finaliza a compra e retorna o texto da confirmação.
     * Usa espera explícita, porque o elemento só aparece depois do clique em Finish
     */
    public String finalizarCompra() {
        // Clica no botão Finish
        buttonFinalizar.click();

        // Cria uma espera explícita de até 10 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Localiza o header de confirmação de pedido que só aparece na página
        // /checkout-complete.html
        WebElement headerConfirmacao = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='complete-header']")));

        // Retorna o texto do header de confirmação
        return headerConfirmacao.getText();
    }

    // #endregion WebElements

    // #region Constructor
    public CheckoutPO(WebDriver driver) {
        super(driver);
    }
    // #endregion Constructor

    // #region Métodos
    public void adicionarInformacoes(
            String nome,
            String sobrenome,
            String zip) {
        escrever(inputNome, nome);
        escrever(inputSobrenome, sobrenome);
        escrever(inputZIP, zip);

        buttonContinue.click();
    }

    public void adicionarInformacoes(CheckoutBuilder checkoutBuilder) {
        checkoutBuilder.builder();
    }
    // #endregion Métodos
}
