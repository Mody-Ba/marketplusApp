package com.tradepro.marketplus.controller;

import com.tradepro.marketplus.entity.Category;
import com.tradepro.marketplus.entity.Product;
import com.tradepro.marketplus.entity.Shop;
import com.tradepro.marketplus.repository.CategoryRepository;
import com.tradepro.marketplus.repository.ProductRepository;
import com.tradepro.marketplus.repository.ShopRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final ShopRepository shopRepo;

    public ProductController(ProductRepository productRepo, CategoryRepository categoryRepo, ShopRepository shopRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.shopRepo = shopRepo;
    }

    @GetMapping
    public List<Product> list(@RequestParam(value = "q", required = false) String q,
                              @RequestParam(value = "categoryId", required = false) Long categoryId) {
        if (q != null && !q.isBlank()) return productRepo.searchByName(q);
        if (categoryId != null) return productRepo.findByCategoryId(categoryId);
        return productRepo.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody @Valid Product product, @RequestParam Long categoryId, @RequestParam Long shopId) {
        Category cat = categoryRepo.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("Catégorie introuvable"));
        Shop shop = shopRepo.findById(shopId).orElseThrow(() -> new IllegalArgumentException("Boutique introuvable"));
        product.setCategory(cat);
        product.setShop(shop);
        return productRepo.save(product);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
