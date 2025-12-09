package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDate;
import org.openqa.selenium.interactions.Actions;
import java.util.Date;


public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void waitForElementVisibility(ChromeDriver driver, WebElement element){
        try{
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.visibilityOf(element));
        }catch(Exception we){
                we.printStackTrace();
        }
    }

    // public static void loggerMethod(String log){

    //     long timestamp=System.currentTimeMillis();
    //     String logMessage=String.format("INFO :: %s :: %s", timestamp,log);
    //     System.out.println(logMessage);
    // }

    public static long epochTimeActivity(){

        long epoch = System.currentTimeMillis()/1000; 
        return epoch;
    }

    public static void pause(long time){

        try{
            Thread.sleep(time);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void clickOnElement(ChromeDriver driver,WebElement elementToClick){

        waitForElementVisibility(driver, elementToClick);
        elementToClick.click();
    }

    public static void enterText(ChromeDriver driver,WebElement element, String value){

        waitForElementVisibility(driver, element);
        clickOnElement(driver,element);
        element.clear();
        element.sendKeys(value);

    }

    public static void radiobtnsActivity(ChromeDriver driver,List<WebElement> radioBtns, String value){

        try{
            for(WebElement radioBtn : radioBtns){

                waitForElementVisibility(driver, radioBtn);

                if(radioBtn.getText().equals(value)){
                    radioBtn.click();
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void checkboxesActivity(ChromeDriver driver,List<WebElement> checkboxes){

        
        for(WebElement checkbox : checkboxes){

            waitForElementVisibility(driver, checkbox);

            String checkboxValue=checkbox.getText();
            if (checkboxValue.equals("Java") || checkboxValue.equals("Selenium") || checkboxValue.equals("TestNG") ) { // Example values
                if (!checkbox.isSelected()) {
                  waitForElementVisibility(driver, checkbox);
                  clickOnElement(driver,checkbox);
                }
            }
        }
    }

    public static void dropdownActivity(ChromeDriver driver,WebElement dropdownele,String optValue){

        dropdownele.click();
        pause(2000);
        WebElement optionEle=driver.findElement(By.xpath("//div[contains(@class,'ncFHed')]/child::div/span[text()='"+ optValue +"']"));
        waitForElementVisibility(null, optionEle);
        
        //System.out.println("************** "+optionEle.getText());

            if(optionEle.getText().equals(optValue)){
                optionEle.click();
            }

    }

    public static void datepickerActivity(ChromeDriver driver,WebElement element, int days){

        waitForElementVisibility(driver, element);
        LocalDate currentDate=LocalDate.now();
        System.out.println("Current Date :"+currentDate);;
        LocalDate previousDate=currentDate.minusDays(days);
        System.out.println("7 days previous Date :"+previousDate);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedPreviousDate = previousDate.format(formatter);
        System.out.println("Formatted previous date :"+formattedPreviousDate);
        element.sendKeys(formattedPreviousDate);

    }


}
