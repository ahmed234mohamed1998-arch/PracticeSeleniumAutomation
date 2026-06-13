package tests;

import AbstractComponents.DataUtils;
import TestComponents.BaseTest;
import models.Item;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class OnlineOrderTests extends BaseTest {

    @BeforeClass
    public void setTestRequirements() {
        // Safe for parallel execution! Only affects this specific thread execution.
        setRequiresLoginScreen(false);
    }
    @Test(dataProvider = "getOrderProcessingData")
    public void orderProcessingTest(HashMap<String,String>input) throws InterruptedException {
        Item[] items= DataUtils.convertToModelArray(input.get("items"),Item.class,Item::new);

        pageManager.getLoginPage().goTo();
        pageManager.getHomePage().openNewOrderPage();
//        pageManager.getNewOrderPage().addSearchedItem("BRUFEN 100MG 150ML SUSP");
        pageManager.getNewOrderPage().addItems(items);
        pageManager.getNewOrderPage().finishOrder(input.get("action"));
        Assert.assertTrue(pageManager.getOrderProcessingPage().isOrderProcessedSuccessfully(input.get("expectedMessage")));

    }

    @Test(dataProvider = "getData")
    public void itemValidationsTest(HashMap<String,String>input){
        Item[] items= DataUtils.convertToModelArray(input.get("items"),Item.class,Item::new);

        pageManager.getLoginPage().login(input.get("pharmacyCode"),input.get("password"));
        pageManager.getHomePage().openNewOrderPage();
  }


@DataProvider
public Object[][] getOrderProcessingData() throws IOException {
    List<HashMap<String, Object>> data = getJsonDataToMap(
            System.getProperty("user.dir") + "\\src\\test\\java\\data\\SubmitOrderData.json"
    );

    // 1. Initialize the 2D array with the dynamic size of the list
    Object[][] dataArray = new Object[data.size()][1];
    // 2. Loop through the list and map each HashMap to the array
    for (int i = 0; i < data.size(); i++) {
        dataArray[i][0] = data.get(i);
    }
    return dataArray;
}

}
