package hoopsoframda.hop_soframda.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public class OrderRequest {

    @NotBlank(message = "Adres boş bırakılamaz")
    private String customerAddress;

    @NotBlank(message = "Ödeme yöntemi seçilmelidir")
    private String paymentMethod;

    @NotNull(message = "Toplam tutar boş olamaz")
    @Min(value = 1, message = "Tutar 0'dan büyük olmalıdır")
    private Double totalAmount;

    @NotBlank(message = "Sipariş özeti boş olamaz")
    private String orderSummary;

    // Getter ve Setter metotları
    public String getCustomerAddress() { return customerAddress; }
    public void setCustomerAddress(String customerAddress) { this.customerAddress = customerAddress; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getOrderSummary() { return orderSummary; }
    public void setOrderSummary(String orderSummary) { this.orderSummary = orderSummary; }
}