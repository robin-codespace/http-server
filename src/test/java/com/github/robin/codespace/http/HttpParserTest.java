package com.github.robin.codespace.http;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HttpParserTest {
    private HttpParser httpParser;

    @BeforeEach
    void setUp() {
        httpParser = new HttpParser();
    }

    @Test
    void testParse() {
        InputStream inputStream = createValidGetRequestStream();
        httpParser.parse(inputStream);
    }

    private InputStream createValidGetRequestStream() {
        String rawData = "GET / HTTP/1.1\r\n" + //
                "Host: localhost:8080\r\n" + //
                "Connection: keep-alive\r\n" + //
                "Cache-Control: max-age=0\n" + //
                "sec-ch-ua: \"Chromium\";v=\"146\", \"Not-A.Brand\";v=\"24\", \"Google Chrome\";v=\"146\"\n" + //
                "sec-ch-ua-mobile: ?0\n" + //
                "sec-ch-ua-platform: \"macOS\"\n" + //
                "Upgrade-Insecure-Requests: 1\n" + //
                "User-Agent: Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko)11:17:32.682 [Thread-1] INFO com.github.robin.codespace.core.HttpServerWokerThread -- Processing complete. Closing connection\n"
                + //
                " Chrome/146.0.0.0 Safari/537.36\n" + //
                "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7\n"
                + //
                "Sec-Fetch-Site: none\n" + //
                "Sec-Fetch-Mode: navigate\n" + //
                "Sec-Fetch-User: ?1\n" + //
                "Sec-Fetch-Dest: document\n" + //
                "Accept-Encoding: gzip, deflate, br, zstd\n" + //
                "Accept-Language: en-GB,en;q=0.9,en-US;q=0.8,zh-CN;q=0.7,zh;q=0.6,de;q=0.5,zh-TW;q=0.4";
        return new ByteArrayInputStream(rawData.getBytes(StandardCharsets.US_ASCII));
    }
}
