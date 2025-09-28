package Utilites;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


// this class used to write data to json files , used in registration test
public class WriteToJson {

    public  void writeTextToJson(String key, String value, String filePath) {
        JSONObject jsonObject = new JSONObject();
        JSONParser parser = new JSONParser();

        File file = new File(filePath);

        // Read existing data if file exists
        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                Object obj = parser.parse(reader);
                jsonObject = (JSONObject) obj;
            } catch (IOException | ParseException e) {
                e.printStackTrace();
            }
        }

        // Add/Update the new key-value pair
        jsonObject.put(key, value);

        // Write updated data back to file
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(jsonObject.toJSONString());
            writer.flush();
            System.out.println("Successfully written to JSON file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
