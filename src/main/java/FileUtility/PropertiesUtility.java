package FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {

	public String getDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/Prop");
		Properties prop=new Properties();
		prop.load(fis);
		String value=(String) prop.get(key);
		return value;
		
	}
}
