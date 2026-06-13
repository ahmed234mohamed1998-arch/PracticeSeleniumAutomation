package Pages;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractComponent {
    WebDriver driver;

    public LoginPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(id="mat-input-0")
    private WebElement pharmacyCodeInput;
    @FindBy(id="mat-input-1")
    private WebElement passwordInput;
    @FindBy(css=".login-button[type='submit']")
    private WebElement loginButton;
    @FindBy(className = "forgot-password")
    private WebElement forgetPasswordLink;

    By alertLocator = By.className("alert-message");



    public void goTo() {
        driver.get("https://pharmacyapp-qa.ibnsina-pharma.com/");
    }

    public void login(String email, String password){
        pharmacyCodeInput.sendKeys(email);
        passwordInput.sendKeys(password);
        loginButton.click();
    }
    public String getErrorMessage(){
        WebElement alertEl = driver.findElement(alertLocator);
        waitForAnyTextToAppear(alertLocator);
        return alertEl.getText();
    }
    public void clickForgetPassword(){
        forgetPasswordLink.click();
    }
}
