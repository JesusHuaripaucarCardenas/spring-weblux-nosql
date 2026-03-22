package ap1.jesus.huaripaucar.service.impl;

import ap1.jesus.huaripaucar.model.Product;
import ap1.jesus.huaripaucar.repository.ProductRepository;
import ap1.jesus.huaripaucar.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private Mono<String> generarSiguienteId() {
        return productRepository.findAll()
                .map(p -> {
                    try {
                        return Integer.parseInt(p.getId().replace("PROD-", ""));
                    } catch (Exception e) {
                        return 0;
                    }
                })
                .reduce(0, Integer::max)    
                .map(max -> "PROD-" + (max + 1));  
    }

    @Override
    public Flux<Product> findAll() {
        log.info("Listando todos los productos");
        return productRepository.findAll();
    }

    @Override
    public Flux<Product> findActive() {
        log.info("Listando productos activos");
        return productRepository.findByEstado("A");
    }

    @Override
    public Flux<Product> findInactive() {
        log.info("Listando productos inactivos");
        return productRepository.findByEstado("I");
    }

    @Override
    public Mono<Product> findById(String id) {
        log.info("Buscando producto por ID: {}", id);
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con ID: " + id)));
    }

    @Override
    public Mono<Product> save(Product product) {
        log.info("Registrando nuevo producto: {}", product.getNombre());
        return generarSiguienteId()
                .flatMap(nextId -> {
                    product.setId(nextId);
                    product.setEstado("A");
                    return productRepository.save(product);
                });
    }

    @Override
    public Mono<Product> update(Product product) {
        log.info("Actualizando producto con ID: {}", product.getId());
        return productRepository.findById(product.getId())
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con ID: " + product.getId())))
                .flatMap(existing -> {
                    if ("I".equals(existing.getEstado())) {
                        return Mono.error(new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "No se puede actualizar un producto inactivo (ID: " + product.getId() + ")"));
                    }
                    existing.setNombre(product.getNombre());
                    existing.setDescripcion(product.getDescripcion());
                    existing.setCategoria(product.getCategoria());
                    existing.setMarca(product.getMarca());
                    existing.setSerie(product.getSerie());
                    existing.setPrecio(product.getPrecio());
                    existing.setStock(product.getStock());
                    return productRepository.save(existing);
                });
    }

    @Override
    public Mono<Product> delete(String id) {
        log.info("Deshabilitando (eliminado lógico) producto con ID: {}", id);
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con ID: " + id)))
                .flatMap(existing -> {
                    if ("I".equals(existing.getEstado())) {
                        return Mono.error(new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "El producto ya está inactivo (ID: " + id + ")"));
                    }
                    existing.setEstado("I");
                    return productRepository.save(existing);
                });
    }

    @Override
    public Mono<Product> restore(String id) {
        log.info("Restaurando producto con ID: {}", id);
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con ID: " + id)))
                .flatMap(existing -> {
                    if ("A".equals(existing.getEstado())) {
                        return Mono.error(new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "El producto ya está activo (ID: " + id + ")"));
                    }
                    existing.setEstado("A");
                    return productRepository.save(existing);
                });
    }
}