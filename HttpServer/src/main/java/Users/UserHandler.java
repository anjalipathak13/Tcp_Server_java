package Users;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

class UserHandler implements HttpHandler {

    private final ObjectMapper jsonMapper = new ObjectMapper();
    private final XmlMapper xmlMapper = new XmlMapper();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        String acceptHeaders = exchange.getRequestHeaders().getFirst("Accept");
        List<UserData> users = Arrays.asList(
                new UserData(1, "Anjali"),
                new UserData(2, "Harsha")
        );
        System.out.println(Thread.currentThread().getName());
        String response;
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (acceptHeaders.contains("application/json")) {
            response = jsonMapper.writeValueAsString(users);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
        } else if (acceptHeaders.contains("application/xml")) {
            response = xmlMapper.writeValueAsString(users);
           exchange.getResponseHeaders().set("Content-Type", "application/xml");
        } else {
            String error = "Not Acceptable";
            exchange.sendResponseHeaders(406, error.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(error.getBytes());
            os.close();
            return;
        }

        System.out.println(Thread.currentThread().getName() + " done");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}

//    private String serializeToJSON(List<UserData> users) {
//        StringBuilder sb = new StringBuilder();
//        sb.append("[");
//        for (int i = 0; i < users.size(); i++) {
//            UserData u = users.get(i);
//            sb.append("{\"id\":").append(u.id)
//                    .append(",\"name\":\"").append(u.name).append("\"}");
//            if (i < users.size() - 1) sb.append(",");
//        }
//        sb.append("]");
//        return sb.toString();
//    }
//
//    private String serializeToXML(List<UserData> users) {
//        StringBuilder sb = new StringBuilder();
//        sb.append("<users>");
//        for (UserData u : users) {
//            sb.append("<user>")
//                    .append("<id>").append(u.id).append("</id>")
//                    .append("<name>").append(u.name).append("</name>")
//                    .append("</user>");
//        }
//        sb.append("</users>");
//        return sb.toString();
//    }





