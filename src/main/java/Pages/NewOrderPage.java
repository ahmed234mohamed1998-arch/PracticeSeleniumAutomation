package Pages;

import AbstractComponents.AbstractComponent;
import models.Item;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class NewOrderPage extends AbstractComponent {
    WebDriver driver;

    public NewOrderPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".empty-state p")
    private WebElement pageHeader;

    By itemNameLocator = By.cssSelector(".item-name");
    By submitButtonLocator= By.xpath("//div[contains(@class,'button-content') and contains(.,'تنفيذ الطلبية')]");
    By saveButtonLocator= By.xpath("//div[contains(@class,'button-content') and contains(.,'حفظ الطلبية')]");

    public String getPageText(){
        return pageHeader.getText();
    }
    private List<WebElement> getAddedItemsNames(){
        return driver.findElements(itemNameLocator);
    }
    private WebElement getAddedItemMaxQuantity(String itemName){
        return getAddedItemsNames().stream()
                .filter(item->item.getText().equalsIgnoreCase(itemName))
                .findFirst()
                .map(item-> item.findElement(By.xpath("./ancestor::mat-card//span[contains(@class,'max-qty)']")))
                .orElseThrow(() -> new java.util.NoSuchElementException("Item not found: " + itemName));
    }

    private WebElement getAddedItemQuantityInput(String itemName){
//        return getAddedItemsNames().stream()
//                .filter(item->item.getText().equalsIgnoreCase(itemName))
//                .findFirst()
//                .map(item-> item.findElement(By.xpath("./ancestor::mat-card//input[contains(@class,'quantity-input')]")))
//                .orElseThrow(() -> new java.util.NoSuchElementException("Item not found: " + itemName));
        String dynamicXPath = String.format(
                "//h4[contains(@class,'item-name') and normalize-space()='%s']/ancestor::mat-card//input[@class='quantity-input']",
                itemName
        );

        // Always grabs the newest state of the element
        return driver.findElement(By.xpath(dynamicXPath));
    }
    public void addItems(Item[] items){
        for(Item item:items){
            addSearchedItem(item.getName());
            getAddedItemQuantityInput(item.getName()).sendKeys(Keys.chord(Keys.CONTROL,"a"), item.getQuantity());
        }
    }
    public void finishOrder(String action){
        if(action.contains("submit")){
        waitForElementToBeClickable(submitButtonLocator);
        driver.findElement(submitButtonLocator).click();
        }
        else if(action.contains("save")){
            waitForElementToBeClickable(saveButtonLocator);
            driver.findElement(saveButtonLocator).click();
        }
    }

//    @FindBy(className = "action__submit")
//    WebElement placeOrderButton;
//    @FindBy(css = "[placeholder='Select Country']")
//    WebElement selectCountryInput;
//
//    By countryOptionLocator = By.cssSelector(".ta-results .ta-item");
//
//    private void searchForCountry(String countryName){
//        Actions a = new Actions(driver);
//        a.sendKeys(selectCountryInput,countryName).build().perform();
//
//    };
//    public WebElement getCountryOptionElement(String neededCountry){
//        searchForCountry(neededCountry);
//        waitForElementVisibility(countryOptionLocator);
//        return driver.findElements(By.cssSelector(".ta-results .ta-item")).stream()
//                .filter(country->country.getText().equalsIgnoreCase(neededCountry))
//                .findFirst().orElse(null);
//    }
//
//    public void selectCountry(WebElement countryEl){
//        countryEl.click();
//    }
//
//    public void placeOrder(){
//        placeOrderButton.click();
//    }


}
