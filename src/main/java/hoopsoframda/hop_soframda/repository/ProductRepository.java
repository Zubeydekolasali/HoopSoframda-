package hoopsoframda.hop_soframda.repository;

import hoopsoframda.hop_soframda.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByAvailable(boolean available);

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByNameContainingIgnoreCaseAndAvailable(String name, boolean available);

    long countByAvailable(boolean available);

    boolean existsByNameIgnoreCase(String name);

    List<Product> findTop5ByOrderByIdDesc();
}