package com.github.robin.codespace;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.github.robin.codespace.config.ConfigManager;
import com.github.robin.codespace.config.ServerConfig;

/**
 * Drive Class of the Http Server
 */
public class HttpServer {

    public static void main(String[] args) {
        System.out.println("Start the HTTP server...");

        ConfigManager.getInstance().loadConfig("src/main/resources/properties.json");

        ServerConfig serverConfig = ConfigManager.getInstance().getServerConfig();

        System.out.println("Server started on " + serverConfig.getHost() + ":" + serverConfig.getPort());

        try (ServerSocket serverSocket = new ServerSocket(serverConfig.getPort())) {

            Socket socket = serverSocket.accept();
            System.out.println("Client connected: " + socket.getInetAddress());

            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();

            String html = "<!DOCTYPE html><html><head><title>My First Web Page</title></head><body><h1>Hello World</h1><p>This is a simple web page.</p></body></html>";
            final String CRLF = "\r\n";
            String response = "HTTP/1.1 200 OK" + CRLF +
                    "Content-Length: " + html.getBytes().length + CRLF +
                    "Content-Type: text/html; charset=UTF-8" + CRLF +
                    CRLF + html;

            outputStream.write(response.getBytes());

            // read
            // write

            inputStream.close();
            outputStream.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
