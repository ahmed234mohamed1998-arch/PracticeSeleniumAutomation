package Pages;

import org.apache.commons.logging.Log;
import org.openqa.selenium.WebDriver;

public class PageManager {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private NewOrderPage newOrderPage;
    private OrderProcessingPage orderProcessingPage;
    private CartPage cartPage;
//    private CheckoutPage checkoutPage;
    private ConfirmatioPage confirmatioPage;
    private OrdersPage ordersPage;
    private ProductPage productPage;

    public PageManager(WebDriver driver){
        this.driver= driver;
        this.loginPage = new LoginPage(driver);
        this.homePage = new HomePage(driver);
        this.newOrderPage = new NewOrderPage(driver);
        this.orderProcessingPage = new OrderProcessingPage(driver);
        this.cartPage = new CartPage(driver);
//        this.checkoutPage = new CheckoutPage(driver);
        this.confirmatioPage = new ConfirmatioPage(driver);
        this.ordersPage = new OrdersPage(driver);
        this.productPage = new ProductPage(driver);
    }
    public LoginPage getLoginPage(){
        if(loginPage==null){
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }
    public HomePage getHomePage(){
        if(homePage == null){
            homePage = new HomePage(driver);
        }
        return homePage;
    }
    public NewOrderPage getNewOrderPage(){
        if(newOrderPage == null){
            newOrderPage = new NewOrderPage(driver);
        }
        return newOrderPage;
    }
    public OrderProcessingPage getOrderProcessingPage(){
        if(orderProcessingPage == null){
            orderProcessingPage = new OrderProcessingPage(driver);
        }
        return orderProcessingPage;
    }
    public CartPage getCartPage(){
        if(cartPage == null){
            cartPage = new CartPage(driver);
        }
        return cartPage;
    }
//    public CheckoutPage getCheckoutPage(){
//        if(checkoutPage == null){
//            checkoutPage = new CheckoutPage(driver);
//        }
//        return checkoutPage;
//    }
    public ConfirmatioPage getConfirmatioPage(){
        if(confirmatioPage == null){
            confirmatioPage = new ConfirmatioPage(driver);
        }
        return confirmatioPage;
    }
    public OrdersPage getOrdersPage(){
        if(ordersPage == null){
            ordersPage = new OrdersPage(driver);
        }
        return ordersPage;
    }
    public ProductPage getProductPage(){
        if(productPage == null){
            productPage = new ProductPage(driver);
        }
        return productPage;
    }
}
