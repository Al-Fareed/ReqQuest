package org.example.models.builders;

import com.github.javafaker.Faker;

public class Auth {
    private String name;
    private String refreshOtpCheckToken;
    private String password;
    private String otpCheckToken;
    Faker faker = new Faker();
    Auth auth;
    public Auth() {
        this.name = System.getProperty("MOBILE_NO");
        this.refreshOtpCheckToken = faker.idNumber().toString();
        this.password = "1234";
        this.otpCheckToken = "0cea417d-6f45-4362-8165-290b5effb3f5" ;
    }

    public Auth getAuthPayload(){
        return auth;
    }

}
