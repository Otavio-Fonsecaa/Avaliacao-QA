package Test;

import static org.junit.Assert.assertEquals;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import Builder.CheckoutBuilder;
import Page.CarrinhoComprasPO;
import Page.CheckoutPO;
import Page.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CheckoutTest extends BaseTest {

    private static LoginPO loginPage;
    private static CarrinhoComprasPO carrinhoComprasPage;
    private static CheckoutPO checkoutPage;

    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(driver);
        loginPage.executarAcaoDeLogar("standard_user", "secret_sauce");

        carrinhoComprasPage = new CarrinhoComprasPO(driver);
        carrinhoComprasPage.buttonAdicionarBicicleta.click();
        carrinhoComprasPage.buttonAdicionarMacacao.click();
        carrinhoComprasPage.buttonCarrinho.click();

        // Inicializa o checkoutPage **após clicar no carrinho**
        checkoutPage = new CheckoutPO(driver);
    }

    @Test
    public void TC009_deve_preencher_as_informacoes_de_endereco_e_finalizar_a_compra() {
        checkoutPage.buttonCheckout.click();

        Assert.assertEquals("Checkout: Your Information", checkoutPage.obterTextoCheckout());

        CheckoutBuilder checkoutBuilder = new CheckoutBuilder(checkoutPage);

        checkoutBuilder.builder();

        assertEquals("Sauce Labs Bike Light", carrinhoComprasPage.obterNomeBicicleta());
        assertEquals("Sauce Labs Onesie", carrinhoComprasPage.obterNomeMacacao());

        String texto = checkoutPage.finalizarCompra();

        assertEquals("Thank you for your order!", texto);
    }
    @Test
    public void TC010_nao_deve_preencher_as_informacoes_de_endereco_e_finalizacao_da_compra_deve_falhar() {
        
        driver.get("https://www.saucedemo.com/cart.html");
        checkoutPage.buttonCheckout.click();

        Assert.assertEquals("Checkout: Your Information", checkoutPage.obterTextoCheckout());

        CheckoutBuilder checkoutBuilder = new CheckoutBuilder(checkoutPage);

        checkoutBuilder
            .adicionarNome("")
            .adicionarSobrenome("")
            .adicionarZIP("")
            .builder();

        assertEquals("Error: First Name is required", checkoutPage.obterMensagemErroCheckout());
        
    }
}
