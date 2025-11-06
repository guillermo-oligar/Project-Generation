package org.motionmakers.demo.controller;


import org.motionmakers.demo.model.Products;
import org.motionmakers.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/api/products") //http://localhost:8080/api/products
public class productsController {
    //consumir product Service
    private final ProductService productService;

    @Autowired
    public productsController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping //http://localhost:8080/api/products
    public List<Products> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping(path = "{productId}")  // http://localhost:8080/api/products
    public Products getProductById(@PathVariable("productId") Long id){
        return productService.getProductById(id);
    }

    @PostMapping //http://localhost:8080/api/products
    public Products addProduct(@RequestBody Products product){
        return productService.addProduct(product);
    }

    @DeleteMapping(path = "{productId}")
    public Products deleteProductbyId(@PathVariable("productId")Long id){
        return productService.deleteProductsById(id);
    }

    @PutMapping("{productId}")
    public Products updateProduct(@PathVariable("productId") Long id, @RequestBody Products product){
        return productService.updatedProductbyId(id, product);
    }
}
