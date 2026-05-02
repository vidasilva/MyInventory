package senac.myinventory.service;

import java.util.ArrayList;
import java.util.List;
import senac.myinventory.persistence.CartItem;
import senac.myinventory.persistence.Price;
import senac.myinventory.persistence.Product;
import senac.myinventory.repository.PriceJPA;

public class ShoppingCart {

    private static List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public boolean addItem(Product product, int quantity) {
        CartItem cartItem = new CartItem();
        try {
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            items.add(cartItem);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<CartItem> getCartList() {
        return items;
    }

    public double getTotal() {
        List<CartItem> list = getCartList();
        double total = 0.0;
        for (CartItem item : list) {
            Price price = PriceJPA.findSalePrice(item.getProduct().getId());
            total += price.getPrice();
        }
        return total;
    }

    public String generateSaleDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Products:\n");
        for (CartItem item : items) {
            sb.append(item.getProduct().getName()).append("(")
                    .append(item.getQuantity()).append(")\n");
        }

        return sb.toString();
    }
}
