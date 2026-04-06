package Test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import Page.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTest extends BaseTest {

    private static LoginPO loginPage;

    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(driver);
    }

    @Test
    public void TC001_deve_logar_no_sistema_com_usuario_e_senha_corretos() {
        loginPage.executarAcaoDeLogar("standard_user", "secret_sauce");

        loginPage.obterTituloPagina();

        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void TC002_deve_logar_no_sistema_com_segundo_usuario_e_senha() {
        loginPage.executarAcaoDeLogar("problem_user", "secret_sauce");

        loginPage.obterTituloPagina();
        
        driver.get("https://www.saucedemo.com/");
    }

    @Test
	public void TC003_nao_deve_logar_no_sistema_com_usuario_correto_e_senha_incorreta() {
		loginPage.executarAcaoDeLogar("standard_user", "teste00");
		String mensagem = loginPage.obterMensagem();

		assertEquals("Epic sadface: Username and password do not match any user in this service", mensagem);
	}
	@Test
	public void TC004_nao_deve_logar_no_sistema_com_usuario_incorreto_e_senha_correta() {
		loginPage.executarAcaoDeLogar("teste00", "secret_sauce");
		String mensagem = loginPage.obterMensagem();

		assertEquals("Epic sadface: Username and password do not match any user in this service", mensagem);
	}

}