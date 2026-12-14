package com.example.product.server;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import com.example.product.repository.ProductRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;

import java.util.Optional;

/**
 * TODO: After defining product.proto and generating sources, extend the
 * generated ProductServiceGrpc.ProductServiceImplBase class.
 *
 * Implement the three RPC methods required by the lab handout:
 * - GetProduct: unary response; use NOT_FOUND for an unknown ID.
 * - GetAvailableProducts: return one response containing available products.
 * - StreamProducts: send available products individually to the observer.
 */
public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {

    private static final boolean SIMULATE_DELAY = false;

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

@Override
    public void getProduct(ProductRequest request, StreamObserver<Product> responseObserver) {
        Optional<Product> product = repository.findById(request.getProductId());

        if (product.isPresent()) {
            responseObserver.onNext(product.get());
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(
                Status.NOT_FOUND.withDescription("Product not found").asRuntimeException()
            );
        }
    }

    @Override
        public void getAvailableProducts(ProductListRequest request,
                                 StreamObserver<ProductListResponse> responseObserver) {
    if (SIMULATE_DELAY) {
        try {
            Thread.sleep(3000); // 3 sn > 2 sn deadline
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    ProductListResponse response = ProductListResponse.newBuilder()
            .addAllProducts(repository.findAvailable())
            .build();
    responseObserver.onNext(response);
    responseObserver.onCompleted();
}

@Override
public void streamProducts(ProductListRequest request, StreamObserver<Product> responseObserver) {
    try {
        for (Product product : repository.findAvailable()) {
            responseObserver.onNext(product);
        }
        responseObserver.onCompleted();
    } catch (Exception e) {
        responseObserver.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
    }
}

}
