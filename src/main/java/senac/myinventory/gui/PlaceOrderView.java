package senac.myinventory.gui;

import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import senac.myinventory.persistence.Balance;
import senac.myinventory.repository.InventoryJPA;
import senac.myinventory.persistence.Order;
import senac.myinventory.service.OrderCart;
import senac.myinventory.repository.OrderJPA;
import senac.myinventory.persistence.Product;
import senac.myinventory.persistence.Supplier;
import senac.myinventory.persistence.Transaction;
import senac.myinventory.repository.SupplierJPA;
import senac.myinventory.persistence.User;
import senac.myinventory.repository.BalanceJPA;
import senac.myinventory.repository.TransactionJPA;
import senac.myinventory.util.DateFormat;

public class PlaceOrderView extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    private PlaceOrderView() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private User loggedUser;
    private OrderCart cart = new OrderCart();
    private Order order = new Order();

    public PlaceOrderView(User user, OrderView ov) {
        initComponents();
        this.loggedUser = user;
        setLocationRelativeTo(null);
        updateDate();
        listSuppliers();
        setActionListener();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent ev) {
                ov.updateTable();
            }
        });
    }

    private void setActionListener() {
        comboBox.addActionListener((ActionEvent ev) -> {
            String suppName = comboBox.getSelectedItem().toString().trim();
            table.setModel(listModel(suppName));
            centerTableCells(table);
        });
    }

    private void listSuppliers() {
        comboBox.removeAllItems();
        comboBox.addItem("---------------");
        List<Supplier> list = SupplierJPA.getSuppliers();
        for (Supplier supp : list) {
            String rowData = supp.getName();
            comboBox.addItem(rowData);
        }
    }

    private DefaultTableModel listModel(String suppName) {
        final String[] columns = {"ID", "Supplier", "Product"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        Supplier supp = SupplierJPA.findSupplierByName(suppName);
        List<Product> view = SupplierJPA.getProductsBySupplier(supp.getId());
        for (Product product : view) {
            Object[] rowData = {
                product.getId(),
                supp.getName(),
                product.getName()
            };
            model.addRow(rowData);
        }
        return model;
    }

    private void centerTableCells(JTable table) {
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
    }

    private void updateDate() {
        Date today = new Date();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        String formattedDate = format.format(today);
        lblDate.setText(formattedDate);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        pnlMain = new senac.myinventory.util.GradientPanel();
        pnlOrder = new senac.myinventory.util.RoundShadePanel();
        lblHeader = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        comboBox = new javax.swing.JComboBox<>();
        btnAdd = new senac.myinventory.util.MyButton();
        btnOrder = new senac.myinventory.util.MyButton2();
        btnCancel = new senac.myinventory.util.MyButton2();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        pnlOrder.setBackground(new java.awt.Color(255, 255, 255));

        lblHeader.setFont(new java.awt.Font("Cantarell", 1, 30)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(51, 51, 51));
        lblHeader.setText("Place new order");

        lblDate.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        lblDate.setForeground(new java.awt.Color(51, 51, 51));
        lblDate.setText("dd/MM/yyyy");

        comboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnAdd.setForeground(new java.awt.Color(51, 51, 51));
        btnAdd.setText("Add");
        btnAdd.setFocusPainted(false);
        btnAdd.setFont(new java.awt.Font("Cantarell", 1, 13)); // NOI18N
        btnAdd.setRadius(30);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnOrder.setText("Order");
        btnOrder.setFocusPainted(false);
        btnOrder.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrderActionPerformed(evt);
            }
        });

        btnCancel.setText("Cancel");
        btnCancel.setFocusPainted(false);
        btnCancel.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(table);

        javax.swing.GroupLayout pnlOrderLayout = new javax.swing.GroupLayout(pnlOrder);
        pnlOrder.setLayout(pnlOrderLayout);
        pnlOrderLayout.setHorizontalGroup(
            pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlOrderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlOrderLayout.createSequentialGroup()
                        .addComponent(lblHeader)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblDate))
                    .addGroup(pnlOrderLayout.createSequentialGroup()
                        .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlOrderLayout.createSequentialGroup()
                                .addComponent(comboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlOrderLayout.createSequentialGroup()
                                        .addGap(117, 117, 117)
                                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlOrderLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        pnlOrderLayout.setVerticalGroup(
            pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlOrderLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlOrderLayout.createSequentialGroup()
                        .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDate)
                            .addComponent(lblHeader))
                        .addGap(64, 64, 64)
                        .addComponent(comboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(pnlOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(pnlOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(150, 150, 150))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(pnlOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        int rowIdx = table.getSelectedRow();
        long productId = (long) table.getValueAt(rowIdx, 0);
        if (rowIdx < 0) {
            JOptionPane.showMessageDialog(null, "Select one product from the table that you want to add to your order.");
        } else {

            Product product = InventoryJPA.findProductById(productId);
            Integer units = Integer.valueOf(JOptionPane.showInputDialog(null, "How many units?"));

            if (units <= 0) {
                JOptionPane.showMessageDialog(null, "Insert a valid integer.");
            } else {
                if (product != null) {
                    if (cart.addProduct(order, product, units)) {
                        JOptionPane.showMessageDialog(null, units + " units of '" + product.getName() + "' added to your order.");

                    } else {
                        JOptionPane.showMessageDialog(null, "Error: couldn't add item to the order.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error: Item \"" + product.getName() + "\" not found.");
                }
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrderActionPerformed
        Float total = Float.valueOf(JOptionPane.showInputDialog(null, "What was the deal's price?"));

        Transaction transaction = new Transaction();
        transaction.setEmployee(loggedUser.getEmployee());
        transaction.setDate(DateFormat.javaToSql(lblDate.getText()));
        transaction.setTypeExpense();
        transaction.setAmount(total);

        if (TransactionJPA.newTransaction(transaction)) {
            JOptionPane.showMessageDialog(null, "Transaction successfully registered.");

            Balance balance = Balance.getInstance();

            double currentBalance = balance.getAmount();
            double updatedBalance = currentBalance - total;
            balance.setAmount(updatedBalance);
            BalanceJPA.updateBalance(balance);

            order.setDate(DateFormat.javaToSql(lblDate.getText()));
            order.setEmployee(loggedUser.getEmployee());
            order.setTotal(total);
            order.setDetails(cart.generateOrderDetails());
            order.setStatus("Order placed");

            if (OrderJPA.placeOrder(order, cart.getList())) {
                JOptionPane.showMessageDialog(null, "Order successfully placed.", "Completed", 1);
            } else {
                JOptionPane.showMessageDialog(null, "Couldn't place order.", "Error", 0);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Couldn't register this transaction", "Error", 0);
        }
        dispose();
    }//GEN-LAST:event_btnOrderActionPerformed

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
            java.util.logging.Logger.getLogger(PlaceOrderView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlaceOrderView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlaceOrderView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlaceOrderView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlaceOrderView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private senac.myinventory.util.MyButton btnAdd;
    private senac.myinventory.util.MyButton2 btnCancel;
    private senac.myinventory.util.MyButton2 btnOrder;
    private javax.swing.JComboBox<String> comboBox;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblHeader;
    private senac.myinventory.util.GradientPanel pnlMain;
    private senac.myinventory.util.RoundShadePanel pnlOrder;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
