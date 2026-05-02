package senac.myinventory.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import senac.myinventory.persistence.Order;
import senac.myinventory.persistence.OrderItem;
import senac.myinventory.persistence.Product;
import senac.myinventory.persistence.Supplier;

public class OrderCart {

    private List<OrderItem> orderList;

    public OrderCart() {
        this.orderList = new ArrayList<>();
    }

    public boolean addProduct(Order order, Product product, Integer quantity) {
        OrderItem orderItem = new OrderItem();
        try {
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderList.add(orderItem);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<OrderItem> getList() {
        return orderList;
    }

    public List<Product> getProductFromList() {
        List<OrderItem> cartList = getList();
        List<Product> list = new ArrayList<>();
        for (OrderItem item : cartList) {
            list.add(item.getProduct());
        }
        return list;
    }

    public List<Supplier> getProductSuppliers() {
        List<Product> productList = getProductFromList();
        List<Supplier> suppList = new ArrayList<>();
        for (Product p : productList) {
            suppList.add(p.getSupplier());
        }
        Set<Supplier> setList = new HashSet<>(suppList);
        List<Supplier> returnList = new ArrayList<>(setList);
        return returnList;
    }

    public String generateOrderDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order List:\n");
        for (OrderItem item : orderList) {
            sb.append("- ")
                    .append(item.getProduct().getName()).append("(")
                    .append(item.getQuantity()).append(")\n");
        }
        return sb.toString();
    }
}
