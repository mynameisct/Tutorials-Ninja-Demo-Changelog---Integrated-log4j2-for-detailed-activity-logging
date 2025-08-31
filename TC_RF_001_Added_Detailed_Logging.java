package tutorials.ninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC_RF_001_Added_Detailed_Logging {

    WebDriver driver;
    WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(TC_RF_001_Added_Detailed_Logging.class);

    @BeforeMethod
    public void setup() {
        log.info("Setting up WebDriver and launching browser");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/");
        log.info("Navigated to TutorialsNinja demo site");
    }

    @Test
    public void registerAccountTest() {
        log.info("Starting registration test");

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        log.debug("Clicked on 'My Account'");

        driver.findElement(By.linkText("Register")).click();
        log.debug("Clicked on 'Register'");

        driver.findElement(By.id("input-firstname")).sendKeys("Chaitanya");
        log.debug("Entered First Name");

        driver.findElement(By.id("input-lastname")).sendKeys("Tribhuwan");
        log.debug("Entered Last Name");

        String email = "chaitanya" + System.currentTimeMillis() + "@gmail.com";
        driver.findElement(By.id("input-email")).sendKeys(email);
        log.debug("Entered Email: {}", email);

        driver.findElement(By.id("input-telephone")).sendKeys("7558380856");
        log.debug("Entered Telephone");

        driver.findElement(By.id("input-password")).sendKeys("Chaitanya@100");
        driver.findElement(By.id("input-confirm")).sendKeys("Chaitanya@100");
        log.debug("Entered and confirmed password");

        driver.findElement(By.cssSelector("input[name='newsletter'][value='1']")).click();
        log.debug("Selected newsletter subscription");

        driver.findElement(By.name("agree")).click();
        log.debug("Agreed to terms");

        driver.findElement(By.xpath("//input[@value='Continue']")).click();
        log.info("Submitted registration form");

        WebElement confirmationMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Your Account Has Been Created!']"))
        );
        log.info("Confirmation message found");

        Assert.assertTrue(confirmationMessage.isDisplayed(), "❌ Test Failed: Confirmation message not visible.");
        log.info("✅ Test Passed: Account successfully created");
    }

    @AfterMethod
    public void tearDown() { 
        log.info("Closing browser");
        if (driver != null) {
            driver.quit();
        }
    }
}
