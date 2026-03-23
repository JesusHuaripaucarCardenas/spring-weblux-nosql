package ap1.jesus.huaripaucar.service;

import ap1.jesus.huaripaucar.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Flux<Product> findActive();

    Flux<Product> findInactive();

    Mono<Product> findById(String id);

    Mono<Product> save(Product product);

    Mono<Product> update(Product product);

    Mono<Product> disable(String id);

    Mono<Product> restore(String id);

}