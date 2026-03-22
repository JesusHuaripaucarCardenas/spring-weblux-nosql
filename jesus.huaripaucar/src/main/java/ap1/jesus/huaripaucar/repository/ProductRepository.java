package ap1.jesus.huaripaucar.repository;

import ap1.jesus.huaripaucar.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    Flux<Product> findByEstado(String estado);

}