package AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AbstractComponent {
    WebDriver driver;
    public AbstractComponent(WebDriver driver){
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(className = "money-btn")
    private WebElement newOrderButtonEl;
    @FindBy(css = ".search-container .search-input")
    private WebElement searchbarInputEl;
    @FindBy(className = "notification-button")
    private WebElement notificationButtonEl;
    @FindBy(css = ".cart-container .icon-button")
    private WebElement cartButtonEl;
    @FindBy(className = "user-profile-card")
    private WebElement userProfileCardEl;

    private final By searchResultItemLocator= By.cssSelector(".result-item .item-name");

    public void openNewOrderPage(){
        newOrderButtonEl.click();
    }
//
//    @FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
//    WebElement cartLink;
//    @FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
//    private WebElement ordersLink;
//
    public void waitForTextToAppear(WebElement el,String expectedText){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElement(el, expectedText));
    }
    public void waitForElementVisibility(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void waitForAnyTextToAppear(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver1 -> {
            WebElement element = driver1.findElement(locator);
            return element.isDisplayed() && !element.getText().trim().isEmpty();
        });
    }
    public void waitForElementToBeClickable(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private List<WebElement> searchForItems(String itemName){
        searchbarInputEl.sendKeys(itemName);
        waitForAnyTextToAppear(searchResultItemLocator);
        return driver.findElements(searchResultItemLocator);
    }
    public void addSearchedItem(String itemName){
        searchForItems(itemName).getFirst().click();
    }
//
//    public void goToCart(){
//        cartLink.click();
//    }
//    public void goToOrders(){
//        ordersLink.click();
//    }

}
