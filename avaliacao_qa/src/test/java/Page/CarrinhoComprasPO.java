package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CarrinhoComprasPO extends BasePO {

    public CarrinhoComprasPO(WebDriver driver) {
        super(driver);
    }

    // #region WebElements

    // Botões de adicionar
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement buttonAdicionarMochila;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    public WebElement buttonAdicionarBicicleta;

    @FindBy(id = "add-to-cart-sauce-labs-onesie")
    public WebElement buttonAdicionarMacacao;

    // Botões de remover
    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement buttonRemoverMochila;

    @FindBy(id = "remove-sauce-labs-bike-light")
    public WebElement buttonRemoverBicicleta;

    @FindBy(id = "remove-sauce-labs-onesie")
    public WebElement buttonRemoverMacacao;

    // Botão do Carrinho
    @FindBy(css = ".shopping_cart_link")
    public WebElement buttonCarrinho;

    // Contador de Produtos no carrinho de compra no ícone do carrinho
    @FindBy(xpath = "//span[@class='shopping_cart_badge']")
    public WebElement numeroProdutosCarrinho;
   
    

// Nome dos Produtos no carrinho
    // Nome Mochila
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Backpack']")
    public WebElement textoNomeMochila;

    public String obterNomeMochila() {
        return textoNomeMochila.getText();
    }

    // Nome Bicicleta
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Bike Light']")
    public WebElement textoNomeBicicleta;

    public String obterNomeBicicleta() {
        return textoNomeBicicleta.getText();
    }

    // Nome Macacão
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Onesie']")
    public WebElement textoNomeMacacao;

    public String obterNomeMacacao() {
        return textoNomeMacacao.getText();
    }

    

    // #endregion WebElements

}
