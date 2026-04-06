package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPO extends BasePO {

    @FindBy(id = "react-burger-menu-btn")
    public WebElement buttonMenu;

    @FindBy(css = "#logout_sidebar_link")
    public WebElement buttonLogout;

    public LogoutPO(WebDriver driver) {
        super(driver);
    }
    
    
}
