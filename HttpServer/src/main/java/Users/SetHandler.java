package Users;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

class SetHandler implements HttpHandler {
    private static Map<String, String> store = new HashMap<>();
    @Override
    public void handle(HttpExchange exchange)throws IOException {
        if (!"GET".equals(exchange.getRequestMethod())) {
           sendResponse(exchange, 405, "Method Not Allowed");
        }
        URI requestURI = exchange.getRequestURI();
        String query = requestURI.getQuery();
        String key = null;
        String value = null;
        for (String param : query.split("&")) {
            String[] parts = param.split("=");
            if (parts.length == 2) {
                if ("key".equals(parts[0])) {
                    key = parts[1];
                } else if ("value".equals(parts[0])) {
                    value = parts[1];
                }
            }
        }

        store.put(key, value);
        sendResponse(exchange, 200, "Set key '" + key + "' to value '" + value + "'");
    }
    static class GetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
                       if (!"GET".equals(exchange.getRequestMethod())) {
                    sendResponse(exchange, 405, "Method Not Allowed");
                    return;
                }

                String path = exchange.getRequestURI().getPath();
                String[] parts = path.split("/");
                String key = parts[2];
                String value = store.get(key);

                if (value != null) {
                    sendResponse(exchange, 200, value);
                } else {
                    sendResponse(exchange, 404, " not found");
                }
            }
    }


    private static void sendResponse(HttpExchange exchange, int statusCode, String responseText) throws IOException {
        exchange.sendResponseHeaders(statusCode, responseText.getBytes().length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseText.getBytes());
        }

}}
