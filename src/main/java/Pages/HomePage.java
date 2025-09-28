package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HomePage {
    WebDriver driver;


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By Location_Field= By.cssSelector("input[placeholder='Where are you going?']");
    By Date_Field=By.xpath("//div[@class='ed9f289288']");
    By Search_Button=By.xpath("//button[@type='submit']");

    By AllHotelsNames=By.xpath("//div[@data-testid=\"title\"]");
    By CheckInDate_Field=By.xpath("//span[@data-testid=\"date-display-field-start\"]");
    By CheckOutDate_FIeld=By.xpath("//span[@data-testid=\"date-display-field-end\"]");





    public void EnterCity(String City){
        driver.findElement(Location_Field).sendKeys(City);
    }
    public void ClickDateField(){
        driver.findElement(Date_Field).click();
    }
    public void EnterArrivalDate(String date){
    By ArrivalDate= By.xpath("//td/span[@data-date=\""+date+"\"]");
    driver.findElement(ArrivalDate).click();
    }
    public void EnterDepartureDate(String date){
    By ArrivalDate= By.xpath("//td/span[@data-date=\""+date+"\"]");
    driver.findElement(ArrivalDate).click();
    }
    public String GetCheckInDateAfterSelect(){
        return driver.findElement(CheckInDate_Field).getText();
    }public String GetCheckOutDateAfterSelect(){
        return driver.findElement(CheckOutDate_FIeld).getText();
    }
    public void ClickSearch(){
        driver.findElement(Search_Button).click();
    }

    // this method loops through all the result until it finds the hotel name and
    // clicks the button related to this card
    public void ClickAvialalbilityButton(String HotelName){
            int index =1;
        List<WebElement> Hotels = driver.findElements(AllHotelsNames);
        for (WebElement SingleHotel : Hotels) {
            Actions action = new Actions(driver);
            action.moveToElement(SingleHotel).perform();
        if (SingleHotel.getText().equalsIgnoreCase(HotelName)){
            By CurrentAvailability_Button= By.xpath("(//a[@data-testid=\"availability-cta-btn\"])"+"["+index+"]");
            driver.findElement(CurrentAvailability_Button).click();
            break;

        }else index++;


        }


    }

    public void SwitchToNewWindow(){
        Set<String> windowHandles = driver.getWindowHandles();
        ArrayList<String> tabs = new ArrayList<>(windowHandles);

        driver.switchTo().window(tabs.get(1));

    }




}
