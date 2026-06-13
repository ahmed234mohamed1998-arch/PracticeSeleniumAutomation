//package tests;
//
//import Pages.PageManager;
//import TestComponents.BaseTest;
//import TestComponents.Retry;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.testng.Assert;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.List;
//
//public class ErrorValidationsTest extends BaseTest {
//    @Test(groups = {"group1"},retryAnalyzer = Retry.class)
//    public void LoginWrongPasswordValidationTest() throws IOException {
//        pageManager.getLoginPage().login("ahmed234mohamed1996@gmail.com","Zxc@12345");
//
//        System.out.println(pageManager.getLoginPage().getErrorToast().getText());
//  }
//
//    @Test(dataProvider="getData", retryAnalyzer = Retry.class)
//    public void CorrectProductAddedToCartTest(HashMap<String,String>input) throws IOException {
//        String productName=input.get("productName");
//
//        pageManager.getLoginPage().login(input.get("email"),input.get("password"));
//        pageManager.getDashboardPage().addProductToCart(productName);
//        pageManager.getDashboardPage().goToCart();
//
//        Assert.assertTrue(pageManager.getCartPage().isProductAddedToCart(productName),"Product not added to cart");
//
//    }
//
//    @DataProvider
//    public Object[][] getData() throws IOException {
//        List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\data\\SubmitOrderData.json");
//        return new Object[][]{{data.get(0)},{data.get(1)},{data.get(2)}};
//    }
//}
