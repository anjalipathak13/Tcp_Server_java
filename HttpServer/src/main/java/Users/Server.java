package Users;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    public static void main(String[] args)throws IOException{
        int port=8081;
        HttpServer server = HttpServer.create(new InetSocketAddress(port),0);
        ExecutorService threadPool = Executors.newFixedThreadPool(10);
        server.setExecutor(threadPool);
        server.createContext("/users", new UserHandler());
        server.createContext("/payment", new PaymentHandler());
        server.createContext("/set",new SetHandler());
        server.createContext("/get",new SetHandler.GetHandler());
        System.out.println("Server started on port " + port);
        server.start();
    }
}
