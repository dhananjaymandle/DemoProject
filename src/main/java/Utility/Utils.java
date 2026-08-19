package Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Utils {

    public static String getProperty(String key) throws IOException {

        Properties property = new Properties();
        FileInputStream file = new FileInputStream("C:\\Users\\Dhananjay\\IdeaProjects\\16Aug2026\\src\\test\\java\\resources\\global.Properties");
        property.load(file);
        return property.getProperty(key);
    }

}
