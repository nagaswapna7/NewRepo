package practice_json;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonTest {

	public static void main(String[] args) throws IOException, ParseException
	{
		//1.Parse json physical file into java object using JsonParse class
		JSONParser parseobj = new JSONParser();
		Object obj = parseobj.parse(new FileReader("./Data/Json_file/AppCommonData.json"));
		
		
		//2. Convert this java object to json object by performing the downcasting
		JSONObject map = (JSONObject) obj;
		
		
		//3. Get the values from json file using keys
		System.out.println(map.get("browser"));
		System.out.println(map.get("url"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
		

	}

}
