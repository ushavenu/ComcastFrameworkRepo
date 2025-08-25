 package genericUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class JsonUtility {

	@Test
	public String getdatafromJson(String key) throws FileNotFoundException, IOException, ParseException
	{
		JSONParser parser=new JSONParser();
		Object obj = parser.parse(new FileReader("./src/test/resources/TestData/commonjson.json"));
	         JSONObject map = (JSONObject)obj;
		 String data = (String)map.get("key");
	 return data;
		
	}
}
