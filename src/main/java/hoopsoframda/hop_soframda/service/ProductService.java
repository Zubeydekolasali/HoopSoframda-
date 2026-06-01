package hoopsoframda.hop_soframda.service;

import hoopsoframda.hop_soframda.dto.ProductRequest;
import hoopsoframda.hop_soframda.entity.Product;
import hoopsoframda.hop_soframda.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // YENİ HALİ: Kategori ve Resim eklendi
    public Product createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setAvailable(request.isAvailable());
        product.setCategory(request.getCategory());
        product.setImageUrl(request.getImageUrl());
        return productRepository.save(product);
    }

    // YENİ HALİ: Kategori ve Resim eklendi
    public Product updateProduct(Long id, ProductRequest request) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            Product product = optionalProduct.get();
            product.setName(request.getName());
            product.setDescription(request.getDescription());
            product.setPrice(request.getPrice());
            product.setAvailable(request.isAvailable());
            product.setCategory(request.getCategory());
            product.setImageUrl(request.getImageUrl());
            return productRepository.save(product);
        }
        return null;
    }

    // KAYBOLAN ESKİ METOTLARINI GERİ GETİRDİK
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Product> getProductsByAvailableStatus(boolean available) {
        return productRepository.findByAvailable(available);
    }

    public List<Product> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> filterProductsByNameAndAvailable(String name, boolean available) {
        return productRepository.findByNameContainingIgnoreCaseAndAvailable(name, available);
    }

    public long countProductsByAvailableStatus(boolean available) {
        return productRepository.countByAvailable(available);
    }

    public boolean existsProductByName(String name) {
        return productRepository.existsByNameIgnoreCase(name);
    }

    public List<Product> getLatestFiveProducts() {
        return productRepository.findTop5ByOrderByIdDesc();
    }

    public Product createProductWithRollbackTest(ProductRequest request) {
        Product product = createProduct(request);
        if (product.getName().contains("Hata")) {
            throw new RuntimeException("Rollback testi!");
        }
        return product;
    }
}