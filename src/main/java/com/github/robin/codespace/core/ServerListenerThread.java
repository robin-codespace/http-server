package com.github.robin.codespace.core;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Listens for incoming client connections.
 */
public class ServerListenerThread extends Thread {
    private static final Logger LOGGER = LoggerFactory.getLogger(ServerListenerThread.class);

    private int port;
    private String host;
    private ServerSocket serverSocket;

    public ServerListenerThread(int port, String host) throws IOException {
        this.port = port;
        this.host = host;
        this.serverSocket = new ServerSocket(this.port);
    }

    @Override
    public void run() {
        try {
            while (serverSocket.isBound() && !serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                LOGGER.info("Client connected: " + socket.getInetAddress());

                HttpServerWokerThread workerThread = new HttpServerWokerThread(socket);
                workerThread.start();
            }
        } catch (IOException e) {
            LOGGER.error("Problem with server socket", e);
        } finally {
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    LOGGER.error("Problem closing server socket", e);
                }
            }
        }
    }
}
