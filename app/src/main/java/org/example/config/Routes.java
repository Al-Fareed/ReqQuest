package org.example.config;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Routes {

    public static String getBaseURI(String service) {
        return switch (service) {
            case "idp-adapter-service" -> ConfigLoader.get("IDP_ADAPTER_URL");
            case "short-url-service" -> ConfigLoader.get("SHORT_URL");
            case "ui-config-service" -> ConfigLoader.get("UI_CONFIG_URL");
            case "base-url" -> ConfigLoader.get("KULU_GW");
            default -> "";
        };
    }
}