package demo;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;
import org.openqa.selenium.WebElement;


import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import static demo.wrappers.Wrappers.*;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
    @Test
    public void testCase01 () throws InterruptedException{
        
        System.out.println("Step 1:Navigate to Google form.");
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        WebElement formTitle=driver.findElement(By.xpath("//span[contains(text(),'QA Assignment')]"));
        String expectedformTitle="QA Assignment - Automate Google Forms";
        String actualFormtitle=driver.getTitle();
        Thread.sleep(1000);

        System.out.println("Step 2:Validating we are on correct google form.");
        Assert.assertEquals(expectedformTitle,actualFormtitle,"Form title mismatched");
        System.out.println("Step 3:Filling name field with: Crio Learner");
        WebElement nameField=driver.findElement(By.xpath("(//input[@class='whsOnd zHQkBf' and @type='text'])[1]"));
        enterText(driver,nameField,"Crio Learner");  
        Thread.sleep(1000);  

        System.out.println("Step 4:Filling value in the Why are you practicing Automation? Q.");
        WebElement autoParticipation=driver.findElement(By.xpath("//textarea[@class=\"KHxj8b tL9Q4c\"]"));
        enterText(driver,autoParticipation,"I want to be the best QA Engineer! "+epochTimeActivity());
        Thread.sleep(1000);

        System.out.println("Step 5: Dealing with Radio buttons.");
        List<WebElement> radiobtns=driver.findElements(By.xpath("//div[@class='nWQGrd zwllIb']"));
        radiobtnsActivity(driver,radiobtns,"0 - 2");
        Thread.sleep(1000);

        System.out.println("Step 6: Dealing with checkboxes.");
        List<WebElement> checkboxes=driver.findElements(By.xpath("//div[@class=\"eBFwI\"]"));
        checkboxesActivity(driver,checkboxes);
        Thread.sleep(1000);
 
        System.out.println("Step 7: Dealing with dropdown.");
        WebElement dropdownBtn=driver.findElement(By.xpath("//div[@class='MocG8c HZ3kWc mhLiyf LMgvRb KKjvXb DEh1R']"));
       // List<WebElement> options=driver.findElements(By.xpath("//div[contains(@class,'ncFHed')]/div"));
        dropdownActivity(driver,dropdownBtn,"Mrs");
        Thread.sleep(2000);

        System.out.println("Step 8: Dealing with date.");
        WebElement datePicker=driver.findElement(By.xpath("//input[@type=\"date\"]"));
        datepickerActivity(driver,datePicker,7);
        Thread.sleep(1000);

        System.out.println("Step 9: Dealing with time.");
        WebElement hours=driver.findElement(By.xpath("(//input[@class=\"whsOnd zHQkBf\"])[3]"));
        WebElement minutes=driver.findElement(By.xpath("(//input[@class=\"whsOnd zHQkBf\"])[4]"));
        enterText(driver,hours, "07");
        enterText(driver,minutes, "30");
        Thread.sleep(1000);

        System.out.println("Step 10:Submit the google form");
        WebElement submitBtn=driver.findElement(By.xpath("//span[text()=\"Submit\"]"));
        clickOnElement(driver,submitBtn);
        Thread.sleep(1000);

        System.out.println("Step 11:Print the success message");
        WebElement thanksElement=driver.findElement(By.xpath("//div[contains(text(),'Thanks')]"));
        System.out.println(thanksElement.getText());
        Thread.sleep(3000);


    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}