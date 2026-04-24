package com.github.robin.codespace;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.github.robin.codespace.config.ConfigManager;
import com.github.robin.codespace.config.ServerConfig;
import com.github.robin.codespace.core.ServerListenerThread;

/**
 * Drive Class of the Http Server
 */
public class HttpServer {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpServer.class);

    public static void main(String[] args) {
        LOGGER.info("Start the HTTP server...");

        ConfigManager.getInstance().loadConfig("src/main/resources/properties.json");

        ServerConfig serverConfig = ConfigManager.getInstance().getServerConfig();

        LOGGER.info("Server started on " + serverConfig.getHost() + ":" + serverConfig.getPort());

        try {
            ServerListenerThread serverListenerThread = new ServerListenerThread(serverConfig.getPort(),
                    serverConfig.getHost());
            serverListenerThread.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
