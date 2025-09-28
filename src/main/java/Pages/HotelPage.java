package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HotelPage {
    WebDriver driver;
    WebDriverWait wait;


    public HotelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By TwinRoom_Text=By.xpath("//p[contains(text(),'This twin/double room features a balcony')]");
    By TwoBeds_RadioBtn=By.xpath("(//input[@type='radio'])[2]");
    By QuantityDropDown= By.xpath("//select[@data-room-id=\"78883120\"][1]");
    By Reserve_Button= By.xpath("//span[@class=\"bui-button__text js-reservation-button__text\"]");
    By CheckInDate_TxT=By.xpath("(//span[@class='be2db1c937'])[1]");
    By CheckOutDate_TxT=By.xpath("(//span[@class='be2db1c937'])[2]");



    public void ClickTwinBeds(){

        wait.until(ExpectedConditions.elementToBeClickable(TwoBeds_RadioBtn)).click();

    }
    public void SelectQuantityMenu(String quantity){
        driver.findElement(QuantityDropDown).click();
        Select Quantity = new Select(driver.findElement(QuantityDropDown));
        Quantity.selectByValue(quantity);
        driver.findElement(QuantityDropDown).click();


    }
    public void ClickReserve(){
        driver.findElement(Reserve_Button).click();
    }
    public String GetCheckInDate(){
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(TwinRoom_Text)).perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CheckInDate_TxT));
        System.out.println( driver.findElement(CheckInDate_TxT).getText());
        return driver.findElement(CheckInDate_TxT).getText();
    }public String GetCheckOutDate(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(CheckOutDate_TxT));
        System.out.println( driver.findElement(CheckOutDate_TxT).getText());
        return driver.findElement(CheckOutDate_TxT).getText();
    }




}
