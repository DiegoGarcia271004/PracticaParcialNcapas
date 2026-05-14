package org.example.practicaparcial.service;

import lombok.RequiredArgsConstructor;
import org.example.practicaparcial.domain.dto.request.CreateProductRequest;
import org.example.practicaparcial.domain.dto.request.DeleteProductRequest;
import org.example.practicaparcial.domain.dto.request.GetProductRequest;
import org.example.practicaparcial.domain.dto.request.UpdateProductRequest;
import org.example.practicaparcial.domain.entity.Product;
import org.example.practicaparcial.repository.ProductRepository;
import org.example.practicaparcial.shared.exception.ProductAlreadyExistsException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(CreateProductRequest createProductRequest) {
        //FIXME: Verificar lógica de negocio

        if (productRepository.existsByName(createProductRequest.name())){
            throw new ProductAlreadyExistsException("El producto con nombre '" + createProductRequest.name() + "' ya existe.");
        }

        Product p = new Product();
        p.setName(createProductRequest.name());
        p.setDescription(createProductRequest.description());
        p.setPrice(createProductRequest.price());
        p.setQuantity(createProductRequest.quantity());
        if (createProductRequest.quantity() == 0 && createProductRequest.available() != false) {
            p.setAvailable(false);
        }
        else p.setAvailable(createProductRequest.available());
        p.setCategory(createProductRequest.category());

        return productRepository.save(p);
    }

    public Product updateProduct(UpdateProductRequest req) {
        //FIXME: Agregar lógica de negocio

        Product p = productRepository.getReferenceById(req.id());
        p.setName(req.name());
        p.setDescription(req.description());
        p.setPrice(req.price());
        p.setQuantity(req.quantity());
        p.setAvailable(req.available());
        p.setCategory(req.category());

        return productRepository.save(p);
    }

    //TODO: verificar que cumpla la lógica de negocio
    public List<Product> getProductByCategoryAndAvailable(GetProductRequest req) {
        return productRepository.findByCategoryAndAvailable(req.category(), req.available());
    }

    //TODO: hacer verificaciones y agregar lógica de negocio
    public Product deleteProduct(DeleteProductRequest req){
        Product p = productRepository.getProductById(req.id());
        productRepository.deleteById(p.getId());
        return p;
    }
}
