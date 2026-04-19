package org.testing.configuration;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.ObjectInputFilter;
import java.util.HashMap;
import java.util.Map;

public class Configurations {
    private String urlValue;
    private String browserType;
    private int timeout;
    private String userName;
    private String passwordValue;


    public Configurations()
    {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File jsonFile = new File(System.getProperty("user.dir") + File.separator + "Input" +File.separator + "input.json");
            if (!jsonFile.exists()) {
                jsonFile = new File(System.getProperty("user.dir") + "/src/main/resources/Input/input.json");
            }
            Map<String, Object> dataMap = mapper.readValue(jsonFile, new TypeReference<HashMap<String, Object>>() {});
            this.urlValue = (String) dataMap.get("url");
            this.browserType = (String) dataMap.get("browser");
            this.timeout = (int) dataMap.get("timeout");
            this.userName = (String) dataMap.get("user");
            this.passwordValue = (String) dataMap.get("pass");

        } catch (Exception e) {
            System.out.println("Error: Could not find or read input.json");
        }
    }

    public String getUrlValue() {
        return urlValue;
    }

    public String getBrowserType() {
        return browserType;
    }

    public int getTimeout() {
        return timeout;
    }

    public String getUserName() {
        return userName;
    }

    public String getPasswordValue() {
        return passwordValue;
    }
}
