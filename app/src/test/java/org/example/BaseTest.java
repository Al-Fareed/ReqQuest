package org.example;

import io.restassured.response.Response;
import org.example.Exceptions.CouldNotLoadEnvException;
import org.example.config.ConfigLoader;
import org.example.models.builders.Auth;
import org.example.models.builders.ReqOTP;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.example.services.Login;

import java.lang.reflect.Method;

public class BaseTest {
    long execTime = 0;
    static String authToken;
    @BeforeSuite
    public void setup() throws CouldNotLoadEnvException {
        ReqOTP reqOTP = new ReqOTP();
        Auth auth = new Auth();
        Login login = new Login();
        try {
            String env = System.getProperty("env","test");
            ConfigLoader.loadEnv(env);
            login.requestOTP(reqOTP.getPayload());
            authToken = login.authorizeUser(auth.getAuthPayload());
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
