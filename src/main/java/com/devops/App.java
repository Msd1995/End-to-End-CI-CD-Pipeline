package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class App {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0
        );

        server.createContext("/", exchange -> {

            String response = """
                <html>
                <body>
                    <h1>Welcome to DevOps CI/CD Pipeline Project!</h1>
                    <h2>Application is running successfully!</h2>
                    <p>Deployed using Docker and AWS EC2.</p>
                </body>
                </html>
                """;

            byte[] responseBytes =
                response.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                "Content-Type", "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, responseBytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        });

        server.start();

        System.out.println("Java Web Server started on port 8081");
    }
}