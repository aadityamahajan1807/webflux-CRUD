package com.WebfluxCURDPST.handler;

import com.WebfluxCURDPST.service.ProductService;
import com.WebfluxCURDPST.wrapper.ProductDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class ProductHandler {

    private final ProductService productService;

    public ProductHandler(ProductService productService) {
        this.productService = productService;
    }

    public Mono<ServerResponse> create(ServerRequest request){
        return request.bodyToMono(ProductDTO.class)
                .flatMap(productService::create)
                .flatMap(e->ServerResponse.status(HttpStatus.CREATED).bodyValue(e))
                .onErrorResume(p->ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(p.getMessage()));

    }
    public Mono<ServerResponse> getAll(ServerRequest request) {
        int page = Integer.parseInt(request.queryParam("page").orElse("0"));
        int size = Integer.parseInt(request.queryParam("size").orElse("10"));
        String sortField = request.queryParam("sortField").orElse("name");
        String direction = request.queryParam("direction").orElse("asc");

        return ServerResponse.ok()
                .body(productService.getAllProducts(page, size, sortField, direction), ProductDTO.class)
                .onErrorResume(e -> ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> getById(ServerRequest request){
        String id = request.pathVariable("id");
        return productService.getProductById(id)
                .flatMap(p->ServerResponse.status(HttpStatus.OK).bodyValue(p))
                .onErrorResume(e->ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(e.getMessage()));

    }

    public Mono<ServerResponse> update(ServerRequest request){
        String id = request.pathVariable("id");
        return request.bodyToMono(ProductDTO.class)
                .flatMap(body->productService.updateProduct(id,body))
                .flatMap(e->ServerResponse.ok().bodyValue(e))
                .onErrorResume(p->ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(p.getMessage()));

    }

    public Mono<ServerResponse> delete(ServerRequest request){
        String id = request.pathVariable("id");
        return productService.deleteProduct(id)
                .then(ServerResponse.noContent().build())
                .onErrorResume(e->ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(e.getMessage()));
    }

}
