package org.example.config;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Routes {

    public static String BASE_PATH = ConfigLoader.get("BASE_URL");

}