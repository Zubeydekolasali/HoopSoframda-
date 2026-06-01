package hoopsoframda.hop_soframda.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductRequest {

    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;
    private String description;
    @NotNull(message = "Fiyat boş olamaz")
    @Min(value = 1, message = "Fiyat 0'dan büyük olmalıdır")
    private Double price;
    private boolean available = true;

    @NotBlank(message = "Kategori boş olamaz")
    private String category;
    private String imageUrl;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}