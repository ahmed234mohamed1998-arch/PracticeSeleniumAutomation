package TestComponents;

import Pages.PageManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.Item;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public PageManager pageManager;

    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\GlobalData.properties");
        prop.load(fis);
        String browserName = System.getProperty("Browser")!= null ? System.getProperty("Browser"): prop.getProperty("Browser");
        if (browserName.contains("chrome")) {
            ChromeOptions options= new ChromeOptions();
            WebDriverManager.chromedriver().setup();

            // 2. The bulletproof way: Explicitly force-allow or force-block via experimental preferences
            Map<String, Object> prefs = new HashMap<>();
            // 1 = Allow, 2 = Block. Setting it to 2 prevents the execution freeze.
            prefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", prefs);

            if(browserName.contains("headless")){
                options.addArguments("headless");
            }
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        return driver;
    }
//    public WebDriver getDriver(){
//        return  driver;
//    }
public List<HashMap<String, Object>> getJsonDataToMap(String filePath) throws IOException {
//        Read Json to String
    String jsonContent= FileUtils.readFileToString(new File(filePath),
            StandardCharsets.UTF_8);
//        String to Hashmap  (Jackson Databind dep)
    ObjectMapper mappper = new ObjectMapper();
    List<HashMap<String,Object>> data = mappper.readValue(jsonContent, new TypeReference<List<HashMap<String, Object>>>(){});
    return data;
}

public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {
    TakesScreenshot ts = (TakesScreenshot) driver;
    File source = ts.getScreenshotAs(OutputType.FILE);
    File file = new File(System.getProperty("user.dir")+"//report//"+testCaseName+".png");
    FileUtils.copyFile(source,file);
    return System.getProperty("user.dir")+"//report//"+testCaseName+".png";
}



// Code for skipping login
    // Static variables to hold the fresh session token across tests
    protected static String dynamicAuthDataJson;
    protected static String alarModulesDetailsJson;
    @BeforeSuite
    public void generateFreshSession() {
        // Industry Standard: Fetch a real token via API instead of hardcoding it
        RestAssured.baseURI = "https://localhost:5001"; // Your application's API base

        Map<String, Object> loginPayload = new HashMap<>();
        loginPayload.put("username", "355015");
        loginPayload.put("password", "your_secret_password");

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(loginPayload)
                .post("/api/v1/auth/login"); // Your application's exact login endpoint

        // Extract the full response body containing token, refresh token, etc.
        dynamicAuthDataJson = response.getBody().asString();

        // Static configuration layout can remain hardcoded or fetched as well
        alarModulesDetailsJson = "[{\"screenId\":1,\"screenName\":\"External\",\"isActive\":true},{\"screenId\":2,\"screenName\":\"HomePage\",\"isActive\":true}]";
    }


    public void initLoggedInDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1. Establish domain context
        driver.get("https://your-app-domain.com");

        // 2. Inject dynamically generated data
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.localStorage.setItem('authData', arguments[0]);", dynamicAuthDataJson);
        js.executeScript("window.localStorage.setItem('alarModulesDetails', arguments[1]);", alarModulesDetailsJson);

        // 3. Refresh to apply state change
        driver.navigate().refresh();
    }

    public void initBlankDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }





    @BeforeMethod(alwaysRun = true)
    public void launchApp() throws IOException {
        driver= initializeDriver();
        pageManager = new PageManager(driver);
        pageManager.getLoginPage().goTo();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(){
        driver.quit();
    }
}
