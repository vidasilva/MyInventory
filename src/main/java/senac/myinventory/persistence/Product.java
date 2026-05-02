package senac.myinventory.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Table;
import java.util.List;

@NamedStoredProcedureQuery(
        name = "getProductsBySupplier",
        procedureName = "getProductsBySupplier",
        resultClasses = Product.class,
        parameters = {
            @StoredProcedureParameter(name = "supp_id", type = Long.class, mode = ParameterMode.IN)
        }
)
@Entity
@Table(name = "Products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "reorder_level")
    private int orderLevel;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Price> prices;

    @OneToOne(mappedBy = "product", fetch = FetchType.EAGER, cascade = CascadeType.REMOVE)
    private Inventory stockLevel;

    public Product() {
    }

    public Product(Long id, Supplier supplier, String name, String description, List<Price> prices, int orderLevel, Inventory stockLevel) {
        this.id = id;
        this.supplier = supplier;
        this.name = name;
        this.description = description;
        this.prices = prices;
        this.orderLevel = orderLevel;
        this.stockLevel = stockLevel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Price> getPrices() {
        return prices;
    }

    public void setPrices(List<Price> prices) {
        this.prices = prices;
    }

    public int getOrderLevel() {
        return orderLevel;
    }

    public void setOrderLevel(int orderLevel) {
        this.orderLevel = orderLevel;
    }

    public Inventory getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(Inventory stockLevel) {
        this.stockLevel = stockLevel;
    }

}
