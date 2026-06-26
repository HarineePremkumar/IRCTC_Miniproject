package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtil;
import java.time.LocalDate;
import java.util.List;

public class TrainSearchPage {
    WebDriver driver;
    WaitUtil waitUtil;

    public TrainSearchPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver);
        PageFactory.initElements(driver, this);
    }


    @FindBy(css = "#origin > span > input") WebElement fromCityInput;
    @FindBy(css = "#pr_id_1_list > li:nth-child(2) > span") WebElement fromCityOption;
    @FindBy(css = "#destination > span > input") WebElement toCityInput;
    @FindBy(css = "#pr_id_2_list > li") WebElement toCityOption;
    @FindBy(xpath = "//*[@id='jDate']/span") WebElement datePicker;
    @FindBy(css = "#journeyClass > div") WebElement classDropdown;

    @FindBy(xpath = "//*[@id='journeyClass']/div/div[4]/div/ul/p-dropdownitem[12]/li")
    WebElement sleeperClass;
    @FindBy(xpath = "//*[@id='divMain']/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/div/form/div[5]/div/span[1]/label")
    WebElement pwdConcession;
    @FindBy(xpath = "//*[@id='divMain']/div/app-main-page/div/div/div[1]/div[1]/div/app-jp-input/p-confirmdialog/div/div/div[3]/button/span[2]")
    WebElement pwdConfirm;

    @FindBy(xpath = "//button[@type='submit']") WebElement searchButton;
    @FindBy(xpath = "//div[contains(@class,'train-heading')]") List<WebElement> trainResults;


    // Select origin city
    public void enterFromCity(String city) {
        waitUtil.waitForClick(fromCityInput).sendKeys(city);
        waitUtil.waitForVisible(fromCityOption).click();
    }

    // Select destination city
    public void enterToCity(String city) {
        waitUtil.waitForClick(toCityInput).sendKeys(city);
        waitUtil.waitForVisible(toCityOption).click();
    }

    // Select date (today + 4 days)
    public void selectFutureDate() {
        waitUtil.waitForClick(datePicker).click();
        LocalDate future = LocalDate.now().plusDays(4);
        String day = String.valueOf(future.getDayOfMonth());
        By futureDate = By.xpath(
                "//td[not(contains(@class,'ui-datepicker-other-month'))]/a[text()='"
                        + day + "']");
        waitUtil.waitForClick(futureDate).click();
    }

    // Select travel class
    public void selectClass() {
        waitUtil.waitForClick(classDropdown).click();
        waitUtil.waitForClick(sleeperClass).click();
    }

    // Select PWD concession
    public void selectPWDConcession() {
        waitUtil.waitForClick(pwdConcession).click();
        waitUtil.waitForClick(pwdConfirm).click();
    }

    // Click search button
    public void clickSearch() {
        waitUtil.waitForClick(searchButton).click();
    }

    // Get train results
    public List<WebElement> getTrains() {
        waitUtil.waitForVisibilityOfAll(trainResults);
        return trainResults;
    }
}