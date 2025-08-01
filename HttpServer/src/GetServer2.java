//import com.sun.net.httpserver.HttpExchange;
//import com.sun.net.httpserver.HttpHandler;
//import com.sun.net.httpserver.HttpServer;
//
//import java.io.IOException;
//import java.net.InetSocketAddress;
//import java.net.ServerSocket;
//
//public class GetServer2 {
//
//    public static void main(String args[]) throws IOException {
//        int port=8080;
//          HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
//          server.createContext("/check", new AcceptHandler());
//          server.start();
//    }
//
//    static class AcceptHandler implements HttpHandler{
//        @Override
//        public void handle(HttpExchange exchange) throws IOException{
//            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
//                sendResponse(exchange, 405, "Method Not Allowed");
//                return;
//            }
//        }
//    }
//}
