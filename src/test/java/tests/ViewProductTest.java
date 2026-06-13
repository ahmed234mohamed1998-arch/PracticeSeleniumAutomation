//package tests;
//
//import TestComponents.BaseTest;
//import org.openqa.selenium.WebElement;
//import org.testng.Assert;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.List;
//
//
//public class ViewProductTest extends BaseTest {
//    String productName="ADIDAS ORIGINAl";
//    @Test(dataProvider = "getData")
//    public void checkoutTest(HashMap<String,String>input) throws InterruptedException {
//        pageManager.getLoginPage().login(input.get("email"),input.get("password"));
//        pageManager.getDashboardPage().viewProduct(input.get("productName"));
//        Assert.assertEquals(pageManager.getProductPage().getProductName(input.get("productName")),input.get("productName"));
//
//         }
//
////    @Test(dependsOnMethods = {"checkoutTest"})
////    public void OrderHistoryTest(){
////        pageManager.getLoginPage().login("ahmed234mohamed1996@gmail.com","Zxc@123456");
////        pageManager.getOrdersPage().goToOrders();
////        Assert.assertTrue(pageManager.getOrdersPage().verifyOrderDisplay(productName));
////    }
//
//    @DataProvider
//    public Object[][] getData() throws IOException {
//        List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\data\\SubmitOrderData.json");
//        return new Object[][]{{data.get(0)},{data.get(1)},{data.get(2)}};
//    }
//
//}
