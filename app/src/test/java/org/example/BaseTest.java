package org.example;

import org.example.Exceptions.CouldNotLoadEnvException;
import org.example.config.ConfigLoader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class BaseTest {
    long execTime = 0;
    @BeforeSuite
    public void setup() throws CouldNotLoadEnvException {
        try {
            String env = System.getProperty("env","test");
            ConfigLoader.loadEnv(env);
        } catch (Exception e) {
            throw new CouldNotLoadEnvException("could not load env");
        }

    }
    @BeforeMethod
    public void beforeEach(Method method){
        System.out.println("==EXECUTING METHOD "+method.getName()+" ==");
        execTime = System.currentTimeMillis();
    }
    @AfterMethod
    public void afterEach(Method method){
        System.out.println("==FINISHED EXECUTION OF METHOD"+method.getName()+" in "+ (execTime - System.currentTimeMillis())+ "ms ==");
    }
}
