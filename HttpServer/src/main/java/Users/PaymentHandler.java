package Users;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

class PaymentHandler implements HttpHandler {
    private final Map<String, Payment> idempotentStore= new HashMap<>();
    private final ObjectMapper jsonMapper = new ObjectMapper();

    @Override
    public void handle(HttpExchange exchange)throws IOException{
        if(!exchange.getRequestMethod().equalsIgnoreCase("POST"))
            exchange.sendResponseHeaders(405,-1);


        String idempotentKey= exchange.getRequestHeaders().getFirst("Idempotency-Key");
        if(idempotentKey==null|| idempotentKey.isEmpty())
        {
        sendJsonResponse(exchange,400,"Idempotency Header is needed");
        }

        if(idempotentStore.containsKey(idempotentKey))
        {
            sendJsonResponse(exchange,200,Map.of(
                    "status","already_processed",
                    "payment",idempotentStore.get(idempotentKey)
            ));
        }

        Payment payment = new Payment(UUID.randomUUID().toString(),100.50);
        idempotentStore.put(idempotentKey,payment);
        sendJsonResponse(exchange, 201,
                Map.of("status","created",
                "payment",payment));

    }

    private void sendJsonResponse(HttpExchange exchange, int statusCode, Object responseObject) throws IOException {
        String json =jsonMapper.writeValueAsString(responseObject);
        byte[] bytes = json.getBytes();

        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

}