package com.github.robin.codespace.config;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.robin.codespace.Exception.HttpConfigurationException;
import com.github.robin.codespace.util.Json;

/**
 * ConfigManager for the application, singleton pattern.
 */
public class ConfigManager {
    private static ConfigManager instance;
    private static ServerConfig serverConfig;

    private ConfigManager() {

    }

    /**
     * Get the singleton instance of ConfigManager.
     * 
     * @return the singleton instance
     */
    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    /**
     * Load the configuration from the specified path.
     * 
     * @param pathToConfig path to the configuration file
     */
    public void loadConfig(String pathToConfig) {
        try (Scanner scanner = new Scanner(new File(pathToConfig))) {
            StringBuffer sb = new StringBuffer();
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine());
            }
            JsonNode node = Json.parse(sb.toString());
            serverConfig = Json.fromJson(node, ServerConfig.class);

        } catch (FileNotFoundException e) {
            throw new HttpConfigurationException("No Configuration file been found");
        }
    }

    /**
     * Get the server configuration.
     * 
     * @return the server configuration
     */
    public ServerConfig getServerConfig() {
        if (serverConfig == null) {
            throw new HttpConfigurationException("No Configurations found");
        }
        return serverConfig;
    }
}
