package org.innoit.task.config;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

public class ConfigReader {

    private static Config config;

    private static void readConfig() {
        if (config == null) {
            config = ConfigFactory.parseResources("default.conf");
        }
    }

    public static String getUrl() {
        readConfig();
        return config.getString("conf.url");
    }

}
