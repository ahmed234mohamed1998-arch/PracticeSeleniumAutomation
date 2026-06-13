package Pages;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class HomePage extends AbstractComponent {
    WebDriver driver;

    public HomePage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = ".user-profile-card .username")
    private WebElement usernameEl;

    public boolean isHomePageOpened(){
        return usernameEl.getText().contains("صيدلية الدكتور");
    }

//    By addToCartLocator = By.xpath(".//button[contains(text(),'Add To Cart')]");
//    By productTitlesLocator = By.tagName("h5");
//    By addedToCartToastLocator = By.xpath("//div[@id='toast-container' and contains(., 'Product Added To Cart')]");
//
//    private   WebElement getProductCardByName(String productName){
//        return products.stream().filter(product->
//                        product.findElement(productTitlesLocator).getText().equalsIgnoreCase(productName))
//                .findFirst()
//                .orElse(null);
//    }
//
//    public void addProductToCart(String productName){
//        WebElement matchingProduct = getProductCardByName(productName);
//
//        Assert.assertNotNull(matchingProduct);
//        WebElement addToCartButton = matchingProduct
//                .findElement(addToCartLocator);
//
//        addToCartButton.click();
//
//        WebElement toastEl = driver.findElement(addedToCartToastLocator);
//        waitForTextToAppear(toastEl,"Product Added To Cart");
//
//        Assert.assertEquals(toastEl.getText().toLowerCase(), "product added to cart");
//    }
//
//    public void viewProduct(String productName){
//        WebElement productCard = getProductCardByName(productName);
//        productCard.findElement(By.xpath(".//button[contains(text(), 'View')]")).click();
//    }

}
