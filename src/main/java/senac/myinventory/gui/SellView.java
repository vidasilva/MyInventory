package senac.myinventory.gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import senac.myinventory.persistence.CartItem;
import senac.myinventory.repository.InventoryJPA;
import senac.myinventory.dto.InventoryView;
import senac.myinventory.persistence.Balance;
import senac.myinventory.persistence.Product;
import senac.myinventory.persistence.Sale;
import senac.myinventory.persistence.Transaction;
import senac.myinventory.repository.SaleJPA;
import senac.myinventory.service.ShoppingCart;
import senac.myinventory.persistence.User;
import senac.myinventory.repository.BalanceJPA;
import senac.myinventory.repository.TransactionJPA;
import senac.myinventory.util.DateFormat;

public class SellView extends javax.swing.JFrame {

    private SellView() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private User loggedUser;
    private ShoppingCart cart = new ShoppingCart();

    public SellView(User u, HomeView hv) {
        initComponents();
        this.loggedUser = u;
        setLocationRelativeTo(null);
        updateDate();
        listStock();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent we) {
                hv.refreshFrame();
            }
        });
    }

    private void listStock() {
        comboBox.removeAllItems();
        List<InventoryView> view = InventoryJPA.getView();
        for (InventoryView item : view) {
            String rowData = item.getProductName() + " " + "-"
                    + " Qnt. " + Integer.toString(item.getStocklevels());
            comboBox.addItem(rowData);
        }
    }

    private void updateDate() {
        Date today = new Date();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        // Format the date as a string
        String formattedDate = format.format(today);
        lblDate.setText(formattedDate);
    }

    private static String javaToSql(String javaDate) {
        String[] chunks = javaDate.split("/");
        String sqlDate = chunks[2] + "-" + chunks[1] + "-" + chunks[0];
        return sqlDate;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMain = new senac.myinventory.util.GradientPanel();
        pnlCart = new senac.myinventory.util.RoundShadePanel();
        lblHeader = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        comboBox = new javax.swing.JComboBox<>();
        lblComboBox = new javax.swing.JLabel();
        btnSell = new senac.myinventory.util.MyButton();
        btnCancel = new senac.myinventory.util.MyButton();
        btnAdd = new senac.myinventory.util.MyButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        pnlCart.setBackground(new java.awt.Color(255, 255, 255));

        lblHeader.setFont(new java.awt.Font("Cantarell", 1, 36)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(51, 51, 51));
        lblHeader.setText("Shopping Cart");

        lblDate.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        lblDate.setForeground(new java.awt.Color(51, 51, 51));
        lblDate.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lblDate.setText("dd/MM//yyyy");

        comboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxActionPerformed(evt);
            }
        });

        lblComboBox.setForeground(new java.awt.Color(51, 51, 51));
        lblComboBox.setText("Choose an item:");

        btnSell.setForeground(new java.awt.Color(51, 51, 51));
        btnSell.setText("Sell");
        btnSell.setFocusPainted(false);
        btnSell.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnSell.setRadius(30);
        btnSell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSellActionPerformed(evt);
            }
        });

        btnCancel.setForeground(new java.awt.Color(51, 51, 51));
        btnCancel.setText("Cancel");
        btnCancel.setFocusPainted(false);
        btnCancel.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnCancel.setRadius(30);
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        btnAdd.setForeground(new java.awt.Color(51, 51, 51));
        btnAdd.setText("Add");
        btnAdd.setFocusPainted(false);
        btnAdd.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnAdd.setRadius(30);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCartLayout = new javax.swing.GroupLayout(pnlCart);
        pnlCart.setLayout(pnlCartLayout);
        pnlCartLayout.setHorizontalGroup(
            pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCartLayout.createSequentialGroup()
                .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlCartLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSell, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCartLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblComboBox, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlCartLayout.createSequentialGroup()
                                .addGap(0, 129, Short.MAX_VALUE)
                                .addComponent(lblDate, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCartLayout.createSequentialGroup()
                                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(25, 25, 25))
        );
        pnlCartLayout.setVerticalGroup(
            pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCartLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDate)
                    .addComponent(lblHeader))
                .addGap(69, 69, 69)
                .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCartLayout.createSequentialGroup()
                        .addComponent(lblComboBox)
                        .addGap(5, 5, 5)
                        .addComponent(comboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                        .addGroup(pnlCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSell, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30))
                    .addGroup(pnlCartLayout.createSequentialGroup()
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(pnlCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(150, 150, 150))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(pnlCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(100, 100, 100))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String selectedItem = (String) comboBox.getSelectedItem();
        String[] split = selectedItem.split("-");
        String itemName = split[0].trim();
        Product item = InventoryJPA.findProduct(itemName);

        if (item != null) {
            if (cart.addItem(item, 1)) {
                JOptionPane.showMessageDialog(null, "One '" + item.getName() + "' was added to the cart.");
            } else {
                JOptionPane.showMessageDialog(null, "Error: couldn't add item to the cart.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Error: Item \"" + itemName + "\" not found in inventory.");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSellActionPerformed
        Sale sale = new Sale();
        Transaction transaction = new Transaction();
        double total = cart.getTotal();

        transaction.setDate(DateFormat.javaToSql(lblDate.getText()));
        transaction.setEmployee(loggedUser.getEmployee());
        transaction.setTypeIncome();
        transaction.setAmount(total);
        if (TransactionJPA.newTransaction(transaction)) {

            sale.setEmployee(loggedUser.getEmployee());
            String strDate = javaToSql(lblDate.getText());
            sale.setDate(strDate);
            String details = cart.generateSaleDetails();
            sale.setDetails(details);
            sale.setTotal(total);

            if (SaleJPA.registerSale(sale, cart.getCartList())) {
                List<CartItem> cartList = cart.getCartList();
                Balance balance = Balance.getInstance();
                balance.setAmount(balance.getAmount() + total);
                BalanceJPA.updateBalance(balance);
                try {
                    for (CartItem item : cartList) {
                        long productId = item.getProduct().getId();
                        int stocklevel = InventoryJPA.getStockLevels(productId);
                        int updatedStockLevel = stocklevel - item.getQuantity();
                        InventoryJPA.updateStockLevels(productId, updatedStockLevel);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "ExceptionError", "Failed", 0);
                }
                JOptionPane.showMessageDialog(null, "Sale completed successfully.", "Completed", 1);
            } else {
                JOptionPane.showMessageDialog(null, "Failed to register this sale.", "Error", 0);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Transaction failed.", "Error", 0);
        }
        dispose();
    }//GEN-LAST:event_btnSellActionPerformed

    private void comboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboBoxActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SellView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SellView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SellView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SellView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SellView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private senac.myinventory.util.MyButton btnAdd;
    private senac.myinventory.util.MyButton btnCancel;
    private senac.myinventory.util.MyButton btnSell;
    private javax.swing.JComboBox<String> comboBox;
    private javax.swing.JLabel lblComboBox;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblHeader;
    private senac.myinventory.util.RoundShadePanel pnlCart;
    private senac.myinventory.util.GradientPanel pnlMain;
    // End of variables declaration//GEN-END:variables
}
