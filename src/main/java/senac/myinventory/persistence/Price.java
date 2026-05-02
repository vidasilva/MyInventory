package senac.myinventory.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;

@NamedStoredProcedureQuery(name = "getProductSellPrice",
        procedureName = "getProductSellPrice",
        resultClasses = Price.class,
        parameters = {
            @StoredProcedureParameter(name = "p_id", type = Long.class, mode = ParameterMode.IN)
        }
)
@Entity
public class Price {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(name = "price_type")
    private PriceType priceType;

    @Column(name = "price")
    private double price;

    public Price() {
    }

    public Price(Long id, Product product, PriceType priceType, double price) {
        this.id = id;
        this.product = product;
        this.priceType = priceType;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public PriceType getPriceType() {
        return priceType;
    }

    public void setTypeSale() {
        this.priceType = PriceType.SALE;
    }

    public void setTypeSupply() {
        this.priceType = PriceType.SUPPLY;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}

enum PriceType {
    SALE,
    SUPPLY
}
