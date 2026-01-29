package org.example.services;

import lombok.NoArgsConstructor;
import org.example.config.Routes;
import org.example.models.builders.Auth;
import org.example.models.builders.ReqOTP;
@NoArgsConstructor
public class Login {
    public void requestOTP(ReqOTP reqOTP){
        given().body(reqOTP).when().post(Routes.getBaseURI("base-url")+"/v1/auth/request-otp");
    }
    public String authorizeUser(Auth authPayload){
       return given()
               .body(authPayload)
               .when()
               .post(Routes.getBaseURI("base-url")+"/v1/auth")
               .jsonPath()
               .getString("body.access_token");
    }
}
