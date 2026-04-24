package com.github.robin.codespace.http;

import java.io.InputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpParser {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpParser.class);
    private static final String CRLF = "\r\n";

    public HttpParser() {
    }

    public void parse(InputStream inputStream) {
        LOGGER.info("Starting to parse HTTP request...");

    }
}
