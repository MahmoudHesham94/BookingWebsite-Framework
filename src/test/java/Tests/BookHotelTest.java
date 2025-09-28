package Tests;

import org.json.simple.parser.ParseException;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class BookHotelTest extends BaseTest {

@Test
    public void BookHotel() throws IOException, ParseException {
    RFJ.GetData();
    HP.EnterCity("Alexandria");
    HP.ClickDateField();
    HP.EnterArrivalDate(RFJ.CheckInDate);
    HP.EnterDepartureDate(RFJ.CheckOutDate);
    HP.ClickDateField();
    WTJ.writeTextToJson("CheckInDateAfterSelecting",HP.GetCheckInDateAfterSelect(),"src/main/resources/HotelData.json");
    WTJ.writeTextToJson("CheckOutDateAfterSelecting",HP.GetCheckOutDateAfterSelect(),"src/main/resources/HotelData.json");
    HP.ClickSearch();
    HP.ClickAvialalbilityButton(RFJ.HotelName);
    HP.SwitchToNewWindow();
    Assert.assertTrue(HHP.GetCheckInDate().contains(RFJ.CheckInDateAfterSelect));
    Assert.assertTrue(HHP.GetCheckOutDate().contains(RFJ.CheckOutDateAfterSelect));
    HHP.ClickTwinBeds();
    HHP.SelectQuantityMenu(RFJ.Quantity);
    HHP.ClickReserve();
    Assert.assertEquals(RFJ.HotelName.toLowerCase(),RP.GetHotelName().toLowerCase());




}



}
