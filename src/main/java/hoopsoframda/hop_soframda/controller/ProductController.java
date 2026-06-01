package hoopsoframda.hop_soframda.controller;

import hoopsoframda.hop_soframda.dto.ProductRequest;
import hoopsoframda.hop_soframda.entity.Product;
import hoopsoframda.hop_soframda.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(productRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest productRequest
    ) {
        Product updatedProduct = productService.updateProduct(id, productRequest);
        return updatedProduct != null ? ResponseEntity.ok(updatedProduct) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id)
                ? ResponseEntity.ok("Ürün başarıyla silindi.")
                : ResponseEntity.notFound().build();
    }


    @GetMapping("/available/{available}")
    public List<Product> getProductsByAvailableStatus(@PathVariable boolean available) {
        return productService.getProductsByAvailableStatus(available);
    }
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping("/search")
    public List<Product> searchProductsByName(@RequestParam String name) {
        return productService.searchProductsByName(name);
    }

    @GetMapping("/filter")
    public List<Product> filterProducts(@RequestParam String name, @RequestParam boolean available) {
        return productService.filterProductsByNameAndAvailable(name, available);
    }

    @GetMapping("/count")
    public long countProductsByAvailableStatus(@RequestParam boolean available) {
        return productService.countProductsByAvailableStatus(available);
    }

    @GetMapping("/latest")
    public List<Product> getLatestFiveProducts() {
        return productService.getLatestFiveProducts();
    }

    @PostMapping("/rollback-test")
    public ResponseEntity<Product> createProductWithRollbackTest(@Valid @RequestBody ProductRequest productRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProductWithRollbackTest(productRequest));
    }
}