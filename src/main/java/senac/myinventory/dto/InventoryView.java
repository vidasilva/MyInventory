package senac.myinventory.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import javax.swing.JLabel;
import senac.myinventory.repository.InventoryJPA;

@Entity
@Table(name = "InventoryView")
public class InventoryView {

    @Id
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private Double price;

    @Column(name = "stocklevel")
    private Integer stocklevels;

    public InventoryView() {
    }

    public InventoryView(Long productId, String productName, String description, Double price, Integer stocklevels) {
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.stocklevels = stocklevels;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getStocklevels() {
        return stocklevels;
    }

    public void setStocklevels(Integer stocklevels) {
        this.stocklevels = stocklevels;
    }

    public static void getStockLevel(JLabel label) {
        Long totalStock = InventoryJPA.getTotalStock();
        label.setText(Long.toString(totalStock));
    }
}
