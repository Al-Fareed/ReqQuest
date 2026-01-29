package org.example.models.pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Users {
    public String firstName;
    public String lastName;
    public String birthdate;
    public String email;
    public long phone;
    public long street1;
    public long street2;
    public long city;
    public long stateProvince;
    public long postalCode;
    public long country;
}
