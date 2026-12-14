package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        byte[] data = ProductRequest.newBuilder().setProductId(150).build().toByteArray();
        for (byte b : data) {
            System.out.printf("%02X ", b & 0xFF);
        }
        System.out.println("\nParsed: " + ProductRequest.parseFrom(data).getProductId());

        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();

        try {
            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

            // TODO: Test GetProduct and GetAvailableProducts.
            System.out.println(stub.getProduct(ProductRequest.newBuilder().setProductId(100).build()));
            System.out.println(stub.getProduct(ProductRequest.newBuilder().setProductId(102).build()));
            System.out.println(stub.getProduct(ProductRequest.newBuilder().setProductId(104).build()));

            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            try {
                stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Error: " + e.getStatus().getCode());
            }

            try {
                ProductListResponse list = stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getAvailableProducts(ProductListRequest.newBuilder().build());
                System.out.println(list);
            } catch (StatusRuntimeException e) {
                System.out.println("Error: " + e.getStatus().getCode());
            }

            // TODO: Consume StreamProducts and display products as they arrive.
            Iterator<Product> stream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (stream.hasNext()) {
                System.out.println(stream.next());
            }
        } finally {
            // TODO: Shut down the channel in a finally block.
            channel.shutdown();
        }
    }
}