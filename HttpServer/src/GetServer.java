import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class GetServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/check", new AcceptHandler());
        server.start();
        System.out.println("Server started at http://localhost:8080/check");
    }

    static class AcceptHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "Method Not Allowed");
                return;
            }

            String acceptHeader = exchange.getRequestHeaders().get("Accept").toString();
            if (acceptHeader == null) {
                sendResponse(exchange, 400, "Missing Accept header");
                return;
            }

            if (acceptHeader.contains("text/plain")) {
                sendResponse(exchange, 200, "This is plain text.");
            } else if (acceptHeader.contains("application/json")) {
                    sendJsonResponse(exchange, 200, "{\"message\": \"Hello ji\"}");
            } else {
                sendResponse(exchange, 406, "Not Acceptable");
            }
        }

        private void sendResponse(HttpExchange exchange, int statusCode, String message) throws IOException {
            exchange.sendResponseHeaders(statusCode, message.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(message.getBytes());
            }
        }

        private void sendJsonResponse(HttpExchange exchange, int statusCode, String json) throws IOException {
            byte[] bytes = json.getBytes();
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(statusCode, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}

/*
Understand about headers like accept:Hey server, I prefer the response in this format. Its client way of saying that I accept these types of format
content-type: it tells the client what kind of data I am sending it's json, xml or text.
Understand status code like 400
,406: Not Acceptable for ex: if client makes a reuest for text and server only supports json then it may happen
415: The client sends data in a format the server doesn't know how to handle.
405:client used http method that not allowed like get instead of post

*/
