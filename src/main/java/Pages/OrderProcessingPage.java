package Pages;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderProcessingPage extends AbstractComponent {
    WebDriver driver;

    public OrderProcessingPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".processing-title")
    private WebElement successfulOrderTitleElement;

    @FindBy(css=".order-thanks")
    private WebElement orderThanksElement;
    @FindBy(css=".processing-content a")
    private WebElement ordersHistoryLink;


    By successfulOrderTitleLocator = By.cssSelector(".processing-title");

    public boolean isOrderProcessedSuccessfully(String expectedMessage){
        waitForAnyTextToAppear(successfulOrderTitleLocator);
        return successfulOrderTitleElement.getText().contains(expectedMessage);
    }


}
