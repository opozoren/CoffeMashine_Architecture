package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DbProperties {
    private final Properties properties;

    public DbProperties(){
        properties = new Properties();
    }

    public String getPathToIngridientsDb(String property) throws IOException {
        try(var fileInputStream = new FileInputStream("config.properties")){
            properties.load(fileInputStream);
            return properties.getProperty(property);
        }catch (IOException e){
            throw new IOException("Cannot load property from config");
        }

    }
}
