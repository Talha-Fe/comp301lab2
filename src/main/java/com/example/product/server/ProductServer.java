package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.util.concurrent.TimeUnit;

/** TODO: Create and start the gRPC server on port 9090. */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ProductRepository and ProductServiceImpl.
        ProductRepository productRepository = new ProductRepository();
        ProductServiceImpl productService = new ProductServiceImpl(productRepository);
        // TODO: Build the server, register the service and start it.
        Server server = ServerBuilder.forPort(PORT)
                .addService(productService)
                .build()
                .start();

        System.out.println("Server started on: " + PORT);
        // TODO: Keep the server running and add a shutdown hook.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("[server] Shutting down gRPC server...");
            try {
                server.shutdown().awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                server.shutdownNow();
                Thread.currentThread().interrupt();
            }
            System.out.println("[server] Server stopped.");
        }));

        server.awaitTermination();
    }
}
