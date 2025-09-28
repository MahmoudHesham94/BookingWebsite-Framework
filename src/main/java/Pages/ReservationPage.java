package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReservationPage {
    WebDriver driver;
    WebDriverWait wait;


    public ReservationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    By HotelName_TxT=By.xpath("//h1[contains(text(),'Tolip Hotel Alexandria')]");



    public String GetHotelName(){
       return wait.until(ExpectedConditions.visibilityOfElementLocated(HotelName_TxT)).getText();

    }







}
