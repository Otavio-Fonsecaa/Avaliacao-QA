package Test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import Page.CarrinhoComprasPO;
import Page.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CarrinhoComprasTest extends BaseTest {

    private static LoginPO loginPage;
    private static CarrinhoComprasPO carrinhoComprasPage;

    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(driver);
        loginPage.executarAcaoDeLogar("standard_user", "secret_sauce");

        carrinhoComprasPage = new CarrinhoComprasPO(driver);
        assertEquals(carrinhoComprasPage.obterTituloPagina(), "Swag Labs");
    }

    @Test
    public void TC005_deve_adicionar_um_produto_ao_carrinho_de_compras() {
        carrinhoComprasPage.buttonAdicionarMochila.click();

        assertEquals("1", carrinhoComprasPage.numeroProdutosCarrinho.getText());
        carrinhoComprasPage.buttonCarrinho.click();

        assertEquals("Sauce Labs Backpack", carrinhoComprasPage.obterNomeMochila());

    }

    @Test
    public void TC006_deve_adicionar_mais_de_um_produto_ao_carrinho_de_compras() {
        driver.get("https://www.saucedemo.com/inventory.html");

        carrinhoComprasPage.buttonAdicionarBicicleta.click();
        carrinhoComprasPage.buttonAdicionarMacacao.click();

        assertEquals("3", carrinhoComprasPage.numeroProdutosCarrinho.getText());
        carrinhoComprasPage.buttonCarrinho.click();

        assertEquals("Sauce Labs Backpack", carrinhoComprasPage.obterNomeMochila());
        assertEquals("Sauce Labs Bike Light", carrinhoComprasPage.obterNomeBicicleta());
        assertEquals("Sauce Labs Onesie", carrinhoComprasPage.obterNomeMacacao());
    }

    @Test
    public void TC007_deve_remover_um_produto_do_carrinho_de_compras() {
        driver.get("https://www.saucedemo.com/inventory.html");
        
        carrinhoComprasPage.buttonRemoverMochila.click();

        assertEquals("2",carrinhoComprasPage.numeroProdutosCarrinho.getText());
        carrinhoComprasPage.buttonCarrinho.click();

        assertEquals("Sauce Labs Bike Light", carrinhoComprasPage.obterNomeBicicleta());
        assertEquals("Sauce Labs Onesie", carrinhoComprasPage.obterNomeMacacao());
    }

}