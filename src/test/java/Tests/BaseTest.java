package Tests;

import Pages.HomePage;
import Pages.HotelPage;
import Pages.ReservationPage;
import Utilites.ReadFromJson;
import Utilites.WriteToJson;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    WebDriver driver;
    HomePage HP ;
    HotelPage HHP;
    ReservationPage RP;
    ReadFromJson RFJ;
    WriteToJson WTJ;





    @BeforeMethod
    public void SetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        HP= new HomePage(driver);
        HHP=new HotelPage(driver);
        RP=new ReservationPage(driver);
        RFJ=new ReadFromJson();
        WTJ= new WriteToJson();


        driver.get("https://booking.com/");

    }


    @AfterMethod
    public void TearDown(){

        driver.quit();

    }



}
