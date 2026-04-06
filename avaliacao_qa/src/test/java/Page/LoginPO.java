package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPO extends BasePO {

    // #region Região dos WebElements.
    @FindBy(id = "user-name")
    public WebElement inputUsuario;

    @FindBy(id = "password")
    public WebElement inputSenha;

    @FindBy(id = "login-button")
    public WebElement buttonLogin;

    @FindBy(xpath = "//h3[@data-test='error']")
    public WebElement spanMensagem;

    // #endregion Região dos WebElements.

    // #region Construtor.
    /**
     * Construtor padrão para criação de uma nova instância da página de login.
     * 
     * @param driver Driver da página de login.
     */
    public LoginPO(WebDriver driver) {
        super(driver);
    }

    // #endregion Construtor.

    // #region Métodos.
    /**
     * Método que obtem a mensagem disparada na tela.
     * 
     * @return Retorna texto da mensagem.
     */
    public String obterMensagem() {
        return this.spanMensagem.getText();
    }

    /**
     * Método que tenta executar a ação de logar no sistema.
     * 
     * @param usuario Usuário para tentativa de login.
     * @param senha   Senha para tentativa de login.
     */
    public void executarAcaoDeLogar(String usuario, String senha) {
        escrever(inputUsuario, usuario);
        escrever(inputSenha, senha);

        buttonLogin.click();
    }

    /**
     * Método que obtem o título que aparece na tela.
     * 
     * @return Retorna texto da mensagem.
     */
    public String obterTituloPagina() {
        return driver.getTitle();
    }

    // #endregion Métodos.
}
