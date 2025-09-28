package Utilites;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;


public class ReadFromJson {
    public String CheckInDate;
    public String CheckOutDate;
    public String HotelName;
    public String CheckInDateAfterSelect;
    public String CheckOutDateAfterSelect;
    public String Quantity;




    public void GetData() throws IOException, ParseException {

        JSONParser jsonparse=new JSONParser();
        JSONObject jsonobject= (JSONObject) jsonparse.parse(new FileReader("src/main/resources/HotelData.json"));

        CheckInDate= (String)jsonobject.get("CheckInDate");
        CheckOutDate= (String)jsonobject.get("CheckOutDate");
        HotelName= (String)jsonobject.get("HotelName");
        CheckInDateAfterSelect= (String)jsonobject.get("CheckInDateAfterSelecting");
        CheckOutDateAfterSelect= (String)jsonobject.get("CheckOutDateAfterSelecting");
        Quantity= (String)jsonobject.get("Quantity");


    }



}
