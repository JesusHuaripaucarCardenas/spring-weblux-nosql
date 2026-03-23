package ap1.jesus.huaripaucar.repository;

import ap1.jesus.huaripaucar.model.Product;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

public interface ProductRepository extends R2dbcRepository<Product, String> {

    Flux<Product> findByEstado(String estado);

}