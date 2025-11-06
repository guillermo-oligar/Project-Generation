package org.motionmakers.demo.service;

import org.motionmakers.demo.model.Products;
import org.motionmakers.demo.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductsRepository productsRepository;

    //inyeccion de dependencias
    @Autowired
    public ProductService(ProductsRepository productsRepository){
        this.productsRepository = productsRepository;
    }
    //read
    public List<Products> getAllProducts(){
        return productsRepository.findAll();
    }
    //read
    public Products getProductById(Long id){
        return productsRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("El producto con el id: " + id + " no existe")
        );
    }
    //create
    public Products addProduct(Products product){
        return productsRepository.save(product);
    }

    //update
    public Products updatedProductbyId(Long id, Products updatedProduct){
        Optional<Products> optionalProduct = productsRepository.findById(id);
        if (optionalProduct.isEmpty()) throw new IllegalArgumentException("El producto con el id: " + id + " no existe");
        //obteniendo el producto de la db
        Products productsDB = optionalProduct.get();
        if (updatedProduct.getName() != null)productsDB.setName(updatedProduct.getName());
        if (updatedProduct.getDescription() != null)productsDB.setDescription(updatedProduct.getDescription());
        if (updatedProduct.getQuantity() != null)productsDB.setQuantity(updatedProduct.getQuantity());
        return productsRepository.save(productsDB);
    }

    //delete
    public Products deleteProductsById(Long id){
        Products tmp = null;
        if (!productsRepository.existsById(id))return tmp;
        tmp = productsRepository.findById(id).get();
        productsRepository.deleteById(id);
        return tmp;
    }
}
