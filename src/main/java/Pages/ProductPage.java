package Pages;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.sql.Driver;
import java.util.List;

public class ProductPage extends AbstractComponent {
    WebDriver driver;

    public ProductPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public String getProductName(String expectedProductName){
        // Dynamic XPath that looks for an h2 with the specific product text
        By productTitleLocator = By.xpath("//h2[text()='" + expectedProductName + "']");

        waitForElementVisibility(productTitleLocator);
        WebElement productNameEl = driver.findElement(productTitleLocator);

        String actualProductName = productNameEl.getText();
        System.out.println("Retrieved Product Name: " + actualProductName);
        return actualProductName;
    }


}
