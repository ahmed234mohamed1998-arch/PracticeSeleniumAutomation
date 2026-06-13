package TestComponents;

import AbstractComponents.SessionContext;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;

public class BaseTest {
    public WebDriver driver;
    public PageManager pageManager;
    protected final String BASE_URL = "https://pharmacyapp-qa.ibnsina-pharma.com";

    // THREAD-SAFE CONTROL FLAG: Each thread gets its own independent boolean
    private static ThreadLocal<Boolean> requiresLoginScreen = ThreadLocal.withInitial(() -> false);

    // Helper methods to read/write the flag safely
    protected void setRequiresLoginScreen(boolean value) {
        requiresLoginScreen.set(value);
    }

    protected boolean getRequiresLoginScreen() {
        return requiresLoginScreen.get();
    }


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



    @BeforeSuite
    public void globalSetupLogin() {
        if (!SessionContext.isCaptured()) {
            ChromeOptions options= new ChromeOptions();
            // 2. The bulletproof way: Explicitly force-allow or force-block via experimental preferences
            Map<String, Object> prefs = new HashMap<>();
            // 1 = Allow, 2 = Block. Setting it to 2 prevents the execution freeze.
            prefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", prefs);


            WebDriver suiteDriver = new ChromeDriver(options);

            suiteDriver.manage().window().maximize();
            suiteDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(suiteDriver, Duration.ofSeconds(15));

            try {

                pageManager = new PageManager(suiteDriver);
                pageManager.getLoginPage().goTo();
                pageManager.getLoginPage().login("355015","Zxc@123456");

                // 3. Wait until login completes and target local storage items exist
                wait.until(ExpectedConditions.urlMatches("https://pharmacyapp-qa.ibnsina-pharma.com/"));
                wait.until(driver -> ((JavascriptExecutor) driver)
                        .executeScript("return localStorage.getItem('TOKEN_KEY');") != null);

                // 4. Extract target LocalStorage snapshot via JavascriptExecutor
                JavascriptExecutor js = (JavascriptExecutor) suiteDriver;
                Map<String, String> localStorageSnapshot = new HashMap<>();

                String ModulesDetails = (String) js.executeScript("return localStorage.getItem('ModulesDetails');");
                String authToken = (String) js.executeScript("return localStorage.getItem('TOKEN_KEY');"); // Add any other token keys here
                String aiinhbfoop_user_consent = (String) js.executeScript("return localStorage.getItem('aiinhbfoop_user_consent');");
                String authData = (String) js.executeScript("return localStorage.getItem('authData');"); // Add any other token keys here
                String customerPermissions = (String) js.executeScript("return localStorage.getItem('customerPermissions');");
                String device_id = (String) js.executeScript("return localStorage.getItem('device_id');"); // Add any other token keys here
                String fcm_token = (String) js.executeScript("return localStorage.getItem('fcm_token');"); // Add any other token keys here

                localStorageSnapshot.put("ModulesDetails", ModulesDetails);
                if (authToken != null) {
                    localStorageSnapshot.put("authToken", authToken);
                }
                localStorageSnapshot.put("aiinhbfoop_user_consent", aiinhbfoop_user_consent);
                localStorageSnapshot.put("authData", authData);
                localStorageSnapshot.put("customerPermissions", customerPermissions);
                localStorageSnapshot.put("device_id", device_id);
                localStorageSnapshot.put("fcm_token", fcm_token);

                // 5. Save the map to our central context
                SessionContext.saveSession(localStorageSnapshot);

            } finally {
                suiteDriver.quit(); // Immediately kill setup browser instance
            }
        }
    }


    @BeforeClass
    public void setTestRequirements() {
        // Safe for parallel execution! Only affects this specific thread execution.
        setRequiresLoginScreen(false);
    }

    @BeforeMethod(alwaysRun = true)
    public void launchApp() throws IOException {
        driver= initializeDriver();
        pageManager = new PageManager(driver);
        pageManager.getLoginPage().goTo();

        // Use the ThreadLocal getter here
        if (getRequiresLoginScreen()) {
            System.out.println(Thread.currentThread().getName() + ": Starting on raw login screen.");
        } else {
            System.out.println(Thread.currentThread().getName() + ": Injecting session tokens.");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            if (SessionContext.getLocalStorage() != null) {
                for (Map.Entry<String, String> entry : SessionContext.getLocalStorage().entrySet()) {
                    js.executeScript("localStorage.setItem(arguments[0], arguments[1]);", entry.getKey(), entry.getValue());
                }
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(){
        driver.quit();

        // Clean up the thread local variable to prevent memory leaks
        requiresLoginScreen.remove();
    }
}
