package org.example.models.builders;

public class ReqOTP {
    private String mobileNo;
    private String otpCheckToken ;
    ReqOTP reqOTP;

    public ReqOTP(String mobileNo, String otpCheckToken) {
        this.mobileNo = System.getProperty("MOBILE_NO");
        this.otpCheckToken = "0cea417d-6f45-4362-8165-290b5effb3f5" ;
    }

    public ReqOTP getPayload(){
        return reqOTP;
    }
}