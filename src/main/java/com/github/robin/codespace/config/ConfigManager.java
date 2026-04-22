package com.github.robin.codespace.config;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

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
        try (FileReader reader = new FileReader(pathToConfig)) {
            StringBuffer sb = new StringBuffer();
            int i;
            while ((i = reader.read()) != -1) {
                sb.append((char) i);
            }
            JsonNode node = Json.parse(sb.toString());
            serverConfig = Json.fromJson(node, ServerConfig.class);

        } catch (FileNotFoundException e) {
            throw new HttpConfigurationException("No Configuration file been found");
        } catch (IOException e) {
            throw new HttpConfigurationException("Failed to read configuration file");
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
