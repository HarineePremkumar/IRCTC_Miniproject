package tests;

import base.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

import pages.TrainSearchPage;
import utils.ScreenshotUtil;

import java.util.List;

public class TrainSearchTest {
    WebDriver driver;
    TrainSearchPage trainPage;


    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {
        driver = BrowserFactory.getDriver(browser);
        driver.get("https://www.irctc.co.in/");
        System.out.println("Site opened: " + driver.getTitle());
        trainPage = new TrainSearchPage(driver);
    }

    @Test
    public void trainSearchTest() {

        trainPage.enterFromCity("Hyd");
        System.out.println("Selected origin City: HYDERABAD DECAN - HYB");

        trainPage.enterToCity("Pune");
        System.out.println("Selected destination City: PUNE JN - PUNE");

        trainPage.selectFutureDate();
        System.out.println("Selected date (today + 4 days)");

        trainPage.selectClass();
        System.out.println("Selected class: Sleeper");

        trainPage.selectPWDConcession();
        System.out.println("Selected person with disability concession");

        trainPage.clickSearch();
        System.out.println("Clicked Search");

        // Get and print trains
        List<WebElement> trains = trainPage.getTrains();
        System.out.println("Available trains: " + trains.size());
        for (WebElement train : trains) {
            System.out.println(train.getText());
            System.out.println("---------------------");
        }
        // Capture screenshot
        ScreenshotUtil.captureScreenshot(driver,"./screenshots/IRCTC_Result.png");
    }

    @AfterMethod
    public void tearDown() {
       driver.quit();
    }
}