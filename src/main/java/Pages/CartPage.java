package Pages;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class CartPage extends AbstractComponent {
    WebDriver driver;

    public CartPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = ".cart h3")
    List<WebElement> productsTitles;
    @FindBy(css = ".totalRow .btn-primary")
    WebElement checkoutButton;

    By addToCartLocator = By.xpath(".//button[contains(text(),'Add To Cart')]");
    By productTitlesLocator = By.tagName("h5");
    By addedToCartToastLocator = By.xpath("//div[@id='toast-container' and contains(., 'Product Added To Cart')]");

    private  List<WebElement> getProductTitles(){
        return productsTitles;
    }
    public Boolean isProductAddedToCart(String productName){
        return getProductTitles().stream()
                .anyMatch(product-> product.getText().equalsIgnoreCase(productName));
    }
    public void checkout(){
        checkoutButton.click();
    }


}
