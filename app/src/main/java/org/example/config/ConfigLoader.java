package org.example.config;

import org.example.Exceptions.CouldNotLoadEnvException;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    static Properties properties = new Properties();

    public static void loadEnv(String env) throws CouldNotLoadEnvException{
        String filePath = "src/main/resources/environments/" + env + ".properties";
        try(FileInputStream fs = new FileInputStream(filePath)) {
            properties.load(fs);
        }catch (Exception e){
            throw new CouldNotLoadEnvException("Unable to load env : "+e.getLocalizedMessage());
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
