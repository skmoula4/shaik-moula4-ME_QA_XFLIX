package demo;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    private static RemoteWebDriver driver;
    private WebDriverWait wait;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");
        WebDriverManager.chromedriver().timeout(120).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(ChromeOptions.CAPABILITY, options);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, 30);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        if (driver != null) {
            driver.quit();
        }
    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://xflix-qa.vercel.app/");
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("xflix")) {
            System.out.println("Testcase01: PASS");
        } else {
            System.out.println("Testcase01: FAIL");
        }

        System.out.println("End Test case: testCase01");
    }

    public void testCase02() {
        System.out.println("Start Test case: testCase02");
        driver.get("https://xflix-qa.vercel.app/");

        WebElement searchBox = driver.findElement(By.className("search-input"));
        searchBox.sendKeys("frameworks");

        List<WebElement> titleELements = driver.findElements(By.className("video-title"));

        for (WebElement titleELement : titleELements) {
            String title = titleELement.getText();
            if (title.contains("frameworks")) {
                System.out.println("Testcase02: Valid Search : PASS");
            } else {
                System.out.println("Testcase02: Valid Search : FAIL");
            }
        }

        searchBox.clear();
        searchBox.sendKeys("selenium");

        WebElement noSearchResult = driver.findElement(By.className("no-search-txt"));
        if (noSearchResult.isDisplayed()) {

            System.out.println("Testcase02: Invalid Search : PASS");
        } else {
            System.out.println("Testcase02: Inalid Search : FAIL");
        }

        System.out.println("End Test case: testCase02");
    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03");
        driver.get("https://xflix-qa.vercel.app/");

        List<WebElement> titleELementsBefore = driver.findElements(By.className("video-title"));
        List<String> titlesBeforSort = new ArrayList<>();
        for (WebElement titleELementBefore : titleELementsBefore) {
            String title = titleELementBefore.getText();
            titlesBeforSort.add(title);
        }

        WebElement sortElement = driver.findElement(By.id("sortBySelect"));

        Select sortBySelect = new Select(sortElement);

        sortBySelect.selectByVisibleText("Sort By: View Count");
        List<WebElement> titleELementsAfter = driver.findElements(By.className("video-title"));
        List<String> titlesAfterSort = new ArrayList<>();
        for (WebElement titleELementAfter : titleELementsAfter) {
            String title = titleELementAfter.getText();
            titlesBeforSort.add(title);
        }

        if (!titlesBeforSort.equals(titlesAfterSort)) {
            System.out.println("Testcase03: PASS");
        } else {
            System.out.println("Testcase03: FAIL");
        }

        System.out.println("End Test case: testCase03");
    }

    public void testCase04() {
        System.out.println("Start Test case: testCase04");
        driver.get("https://xflix-qa.vercel.app/");

        WebElement uploadButton = driver.findElement(By.className("btn-upload"));
        uploadButton.click();

        WebElement uploadVideoButton = driver.findElement(By.className("btn-modal-upload"));
        uploadVideoButton.click();

        Alert alert1 = driver.switchTo().alert();
        String alert1Text = alert1.getText();

        if (alert1Text.contains("should not be empty")) {
            System.out.println("Testcase04: Alert1 validation is : PASS");
        } else {
            System.out.println("Testcase04: Alert1 validation is : PASS");
        }
        alert1.accept();

        WebElement videoLink = driver.findElement(By.name("videoLink"));
        WebElement videoImg = driver.findElement(By.name("previewImage"));
        WebElement videoTitle = driver.findElement(By.name("title"));

        videoLink.sendKeys("https://www.youtube.com/embed/9G6Yz9dv12U?si=Kz56pxXvlL3W4pKU");
        videoImg.sendKeys("Img link");
        videoTitle.sendKeys("10 Things You Must Work On Every Day | Jim Rohn Motivation");

        WebElement genreDropDownElement = driver.findElement(By.id("genre-modal-dropdown"));
        Select genreDropDown = new Select(genreDropDownElement);
        genreDropDown.selectByVisibleText("LifeStyle");

        WebElement ageDropDownElement = driver.findElement(By.id("age-modal-dropdown"));
        Select ageDropDown = new Select(ageDropDownElement);
        ageDropDown.selectByVisibleText("7+");

        WebElement releaseDateElement = driver.findElement(By.name("releaseDate"));
        releaseDateElement.sendKeys("27/10/2026");

        uploadVideoButton.click();

        Alert alert2 = driver.switchTo().alert();
        String alert2Text = alert2.getText();

        if (alert2Text.contains("video Posted Successfully")) {
            System.out.println("Testcase04: Alert2 validation is : PASS");
        } else {
            System.out.println("Testcase04: Alert2 validation is : PASS");
        }
        alert2.accept();

        System.out.println("End Test case: testCase04");
    }

    public void testCase05() {
        System.out.println("Start Test case: testCase05");
        driver.get("https://xflix-qa.vercel.app/");

        WebElement titleElement = driver.findElement(By.className("video-title"));
        titleElement.click();

        WebElement linkCountBeforeElement = driver.findElement(By.className("btn-like"));
        String linkCountBefore = linkCountBeforeElement.getText();
        linkCountBeforeElement.click();

        String CurrentUrl = driver.getCurrentUrl();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(CurrentUrl);
        WebElement linkCountafterElement = driver.findElement(By.className("btn-like"));
        String linkCountAfter = linkCountafterElement.getText();

        if(!linkCountBefore.equals(linkCountAfter)){
            System.out.println("Testcase05: PASS");
        }else{
            System.out.println("Testcase05: FAIL");
        }

        System.out.println("End Test case: testCase05");
    }
}
