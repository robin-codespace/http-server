package com.github.robin.codespace.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpServerWokerThread extends Thread {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpServerWokerThread.class);

    private Socket socket;

    public HttpServerWokerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        InputStream inputStream = null;
        OutputStream outputStream = null;

        try {
            inputStream = socket.getInputStream();
            outputStream = this.socket.getOutputStream();

            // request.txt file content
            byte[] buffer = new byte[1024];
            int bytesRead = inputStream.read(buffer);
            System.out.print(new String(buffer, 0, bytesRead));

            // response.html file content
            String html = "<!DOCTYPE html><html><head><title>My First Web Page</title></head><body><h1>Hello World</h1><p>This is a simple web page.</p></body></html>";
            final String CRLF = "\r\n";
            String response = "HTTP/1.1 200 OK" + CRLF +
                    "Content-Length: " + html.getBytes().length + CRLF +
                    "Content-Type: text/html; charset=UTF-8" + CRLF +
                    CRLF + html;

            outputStream.write(response.getBytes());

            LOGGER.info("Processing complete. Closing connection");
        } catch (IOException e) {
            LOGGER.error("Problem with worker thread", e);
        } finally {
            try {
                if (socket != null) {
                    socket.close();
                }
            } catch (IOException e) {
                LOGGER.error("Problem closing socket", e);
            }
            ;

            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                LOGGER.error("Problem closing input stream", e);
            }

            try {
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                LOGGER.error("Problem closing output stream", e);
            }

        }
    }
}
