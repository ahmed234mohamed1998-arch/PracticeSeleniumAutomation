package tests;

import Pages.PageManager;
import TestComponents.BaseTest;
import TestComponents.Retry;
import org.openqa.selenium.devtools.v146.page.Page;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class LoginTests extends BaseTest {
    @BeforeClass
    public void setTestRequirements() {
        // Safe for parallel execution! Only affects this specific thread execution.
        setRequiresLoginScreen(true);
    }

    @Test(groups = {"Regression"},retryAnalyzer = Retry.class)
    public void LoginWithValidCredentials() throws IOException {
        pageManager.getLoginPage().login("355015","Zxc@123456");
        Assert.assertTrue(pageManager.getHomePage().isHomePageOpened());
       }

    @Test(dataProvider="getData", retryAnalyzer = Retry.class)
    public void InvalidLogin(HashMap<String,String>input) throws IOException {
        pageManager.getLoginPage().login(input.get("pharmacyCode"),input.get("password"));
        Assert.assertEquals(pageManager.getLoginPage().getErrorMessage(), input.get("message"));
    }


    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, Object>> data = getJsonDataToMap(
                System.getProperty("user.dir") + "\\src\\test\\java\\data\\InvalidLogin.json"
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
