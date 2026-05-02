package senac.myinventory.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import senac.myinventory.repository.BalanceJPA;

@Entity
@Table(name = "Balance")
public class Balance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "amount")
    private double amount;

    private Balance() {
        this.amount = 0.0;
    }

    // Method to retrieve the singleton instance of Balance
    public static Balance getInstance() {
        return BalanceSingletonHolder.INSTANCE;
    }

    // Inner class to hold the singleton instance of Balance
    private static class BalanceSingletonHolder {

        private static final Balance INSTANCE = retrieveFromDatabase();

        // Method to retrieve Balance from the database
        private static Balance retrieveFromDatabase() {

            Balance balance = BalanceJPA.getBalance();
            if (balance == null) {
                balance = new Balance();
                balance.setAmount(0.00);
                BalanceJPA.insertBalance(balance);
            }
            return balance;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

}
