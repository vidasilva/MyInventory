package senac.myinventory.gui;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import senac.myinventory.repository.InventoryJPA;
import senac.myinventory.dto.InventoryView;
import senac.myinventory.persistence.Inventory;
import senac.myinventory.persistence.Order;
import senac.myinventory.persistence.Price;
import senac.myinventory.persistence.Product;
import senac.myinventory.persistence.Supplier;
import senac.myinventory.repository.OrderJPA;
import senac.myinventory.persistence.User;
import senac.myinventory.repository.PriceJPA;
import senac.myinventory.repository.SupplierJPA;
import senac.myinventory.util.Screen;

public final class HomeView extends javax.swing.JFrame {

    private HomeView() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private User loggedUser;
    private boolean isFirstAction = true;

    public HomeView(User user) {
        initComponents();
        this.loggedUser = user;
        Screen.fullScreen(this);
        isPrivileged(user);
        refreshFrame();
        InventoryView.getStockLevel(lblStockNumber);
        setBoxActionListener();
        unableComponents();
        setReceiveSupply();
    }

    private void isPrivileged(User u) {
        String priv = String.valueOf(u.getPrivilege());
        if (!priv.equalsIgnoreCase("M")) {
            btnEmployee.setVisible(false);
            jSeparator1.setVisible(false);
            jSeparator2.setVisible(false);
            jSeparator3.setVisible(false);
            jSeparator4.setVisible(false);
            btnOrder.setVisible(false);
            btnReport.setVisible(false);
            btnSales.setVisible(false);
            btnDelete.setVisible(false);
            btnSave.setEnabled(false);
            lblDescription.setEnabled(false);
            txtDescription.setEnabled(false);
            lblProductName.setEnabled(false);
            txtProductName.setEnabled(false);
        }
    }

    private static DefaultTableModel listModel() {
        final String[] columns = {"ID", "Product", "Description", "Price", "Qnt."};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<InventoryView> tableView = InventoryJPA.getView();
        if (tableView == null) {
            JOptionPane.showMessageDialog(null, "Error: table is null.");
            return model;
        } else {
            for (InventoryView view : tableView) {
                Object[] rowData = {
                    view.getProductId() != null ? view.getProductId() : "",
                    view.getProductName() != null ? view.getProductName() : "",
                    view.getDescription() != null ? view.getDescription() : "",
                    view.getPrice(),
                    view.getStocklevels()};
                model.addRow(rowData);
            }
        }
        return model;
    }

    public static void centerCells(JTable table) {
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
    }

    private void listComboOrder() {
        comboOrder.removeAllItems();
        comboOrder.addItem("---------------------------------");
        List<Order> list = OrderJPA.getAllOrders();
        if (list != null) {
            for (Order order : list) {
                if (order.getStatus().equalsIgnoreCase("Order Placed")) {
                    String rowData = "Order ID: " + Long.toString(order.getId());
                    comboOrder.addItem(rowData);
                }
            }
        }
    }

    private void listComboSuppliers() {
        comboSupp.removeAllItems();
        comboSupp.addItem("---------------");
        List<Supplier> list = SupplierJPA.getSuppliers();
        for (Supplier supp : list) {
            String rowData = supp.getName();
            comboSupp.addItem(rowData);
        }
    }

    private void setBoxActionListener() {
        comboOrder.addActionListener((ActionEvent e) -> {
            getOrderDetails();
        });
    }

    private void getOrderDetails() {
        int idx = comboOrder.getSelectedIndex();
        if (idx > 0) {
            String[] boxItem = comboOrder.getSelectedItem().toString().split(":");
            long orderId = Long.parseLong(boxItem[1].trim());
            Order order = OrderJPA.getOrederById(orderId);
            txtOrderDetails.setText(order.getDetails());
        } else {
            txtOrderDetails.setText("");
        }
    }

    private void unableComponents() {
        comboOrder.setEditable(false);
        comboOrder.setEnabled(false);
        lblComboBox.setEnabled(false);
        lblOrderDetails.setEnabled(false);
        txtOrderDetails.setEnabled(false);
        btnStore.setVisible(false);
    }

    private void setReceiveSupply() {
        btnSupply.addActionListener((ActionEvent e) -> {
            toggleReceiveSupplyAction();
        });
    }

    private void toggleReceiveSupplyAction() {
        if (isFirstAction) {
            comboOrder.setEnabled(true);
            lblComboBox.setEnabled(false);
            lblOrderDetails.setEnabled(true);
            txtOrderDetails.setEnabled(true);
            btnStore.setVisible(true);
            btnSupply.setText("Cancel");
        } else {
            comboOrder.setSelectedIndex(0);
            comboOrder.setEnabled(false);
            lblComboBox.setEnabled(false);
            lblOrderDetails.setEnabled(false);
            txtOrderDetails.setText("");
            txtOrderDetails.setEnabled(false);
            btnStore.setVisible(false);
            btnSupply.setText("Receive");
        }
        isFirstAction = !isFirstAction;
    }

    public void refreshFrame() {
        table.setModel(listModel());
        centerCells(table);
        listComboOrder();
        listComboSuppliers();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMain = new senac.myinventory.util.GradientPanel();
        lblAppName = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblHome = new javax.swing.JLabel();
        roundPanel1 = new senac.myinventory.util.RoundPanel();
        comboOrder = new javax.swing.JComboBox<>();
        lblComboBox = new javax.swing.JLabel();
        btnStore = new senac.myinventory.util.MyButton2();
        btnSupply = new senac.myinventory.util.MyButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtOrderDetails = new javax.swing.JTextPane();
        lblOrderDetails = new javax.swing.JLabel();
        roundPanel2 = new senac.myinventory.util.RoundPanel();
        lblStockLevel = new javax.swing.JLabel();
        lblStockNumber = new javax.swing.JLabel();
        roundPanel3 = new senac.myinventory.util.RoundPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        txtSearch = new senac.myinventory.util.RoundTextField();
        btnSearch = new senac.myinventory.util.MyButton2();
        btnSell = new senac.myinventory.util.MyButton2();
        btnDelete = new senac.myinventory.util.MyButton2();
        btnEditPrice = new senac.myinventory.util.MyButton2();
        roundPanel4 = new senac.myinventory.util.RoundPanel();
        txtProductName = new senac.myinventory.util.RoundTextField();
        lblProductName = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextPane();
        lblDescription = new javax.swing.JLabel();
        btnSave = new senac.myinventory.util.MyButton2();
        comboSupp = new javax.swing.JComboBox<>();
        lblComboSupp = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnEmployee = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        btnOrder = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        btnReport = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JSeparator();
        btnSales = new javax.swing.JButton();
        btnLogOut = new senac.myinventory.util.MyButton2();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        lblAppName.setFont(new java.awt.Font("Caladea", 3, 36)); // NOI18N
        lblAppName.setForeground(new java.awt.Color(0, 0, 0));
        lblAppName.setText("MyInventory");
        lblAppName.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblAppName.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblAppName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAppNameMouseClicked(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(245, 245, 245));

        lblHome.setFont(new java.awt.Font("Cantarell", 1, 24)); // NOI18N
        lblHome.setForeground(new java.awt.Color(51, 51, 51));
        lblHome.setText("Home");

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        comboOrder.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblComboBox.setForeground(new java.awt.Color(51, 51, 51));
        lblComboBox.setText("Order ID:");

        btnStore.setText("Store");
        btnStore.setFocusPainted(false);
        btnStore.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnStore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStoreActionPerformed(evt);
            }
        });

        btnSupply.setForeground(new java.awt.Color(51, 51, 51));
        btnSupply.setText("Supply");
        btnSupply.setFocusPainted(false);
        btnSupply.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnSupply.setRadius(30);

        txtOrderDetails.setEditable(false);
        txtOrderDetails.setForeground(new java.awt.Color(51, 51, 51));
        jScrollPane2.setViewportView(txtOrderDetails);

        lblOrderDetails.setForeground(new java.awt.Color(51, 51, 51));
        lblOrderDetails.setText("Order details:");

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(comboOrder, javax.swing.GroupLayout.Alignment.LEADING, 0, 200, Short.MAX_VALUE)
                    .addComponent(lblComboBox, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnStore, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSupply, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblOrderDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addGap(25, 25, 25))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblComboBox)
                    .addComponent(lblOrderDetails))
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(roundPanel1Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(btnSupply, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(comboOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnStore, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2))
                .addGap(25, 25, 25))
        );

        roundPanel2.setBackground(new java.awt.Color(255, 255, 255));

        lblStockLevel.setFont(new java.awt.Font("Cantarell", 1, 24)); // NOI18N
        lblStockLevel.setForeground(new java.awt.Color(51, 51, 51));
        lblStockLevel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStockLevel.setText("StockLevel:");

        lblStockNumber.setFont(new java.awt.Font("Cantarell", 1, 24)); // NOI18N
        lblStockNumber.setForeground(new java.awt.Color(51, 51, 51));
        lblStockNumber.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStockNumber.setText("000000");

        javax.swing.GroupLayout roundPanel2Layout = new javax.swing.GroupLayout(roundPanel2);
        roundPanel2.setLayout(roundPanel2Layout);
        roundPanel2Layout.setHorizontalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblStockLevel, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(lblStockNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        roundPanel2Layout.setVerticalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblStockLevel)
                .addGap(60, 60, 60)
                .addComponent(lblStockNumber)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        roundPanel3.setBackground(new java.awt.Color(255, 255, 255));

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

        btnSearch.setText("Search");
        btnSearch.setFocusPainted(false);
        btnSearch.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnSell.setText("Sell");
        btnSell.setFocusPainted(false);
        btnSell.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnSell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSellActionPerformed(evt);
            }
        });

        btnDelete.setText("Delete");
        btnDelete.setFocusPainted(false);
        btnDelete.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnEditPrice.setText("Edit Price");
        btnEditPrice.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnEditPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPriceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout roundPanel3Layout = new javax.swing.GroupLayout(roundPanel3);
        roundPanel3.setLayout(roundPanel3Layout);
        roundPanel3Layout.setHorizontalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel3Layout.createSequentialGroup()
                .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(roundPanel3Layout.createSequentialGroup()
                        .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(roundPanel3Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnEditPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(btnSell, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel3Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(10, 10, 10)))
                .addContainerGap())
        );
        roundPanel3Layout.setVerticalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSell, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 323, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        roundPanel4.setBackground(new java.awt.Color(255, 255, 255));

        lblProductName.setForeground(new java.awt.Color(51, 51, 51));
        lblProductName.setText("Product name:");

        jScrollPane3.setViewportView(txtDescription);

        lblDescription.setForeground(new java.awt.Color(51, 51, 51));
        lblDescription.setText("Descritption");

        btnSave.setText("Save");
        btnSave.setFocusPainted(false);
        btnSave.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        comboSupp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblComboSupp.setForeground(new java.awt.Color(51, 51, 51));
        lblComboSupp.setText("Supplier:");

        javax.swing.GroupLayout roundPanel4Layout = new javax.swing.GroupLayout(roundPanel4);
        roundPanel4.setLayout(roundPanel4Layout);
        roundPanel4Layout.setHorizontalGroup(
            roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel4Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane3))
                .addGap(50, 50, 50)
                .addGroup(roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel4Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(btnSave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(lblProductName, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                    .addGroup(roundPanel4Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboSupp, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblComboSupp, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(txtProductName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        roundPanel4Layout.setVerticalGroup(
            roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProductName)
                    .addComponent(lblDescription))
                .addGap(0, 0, 0)
                .addGroup(roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel4Layout.createSequentialGroup()
                        .addComponent(txtProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblComboSupp)
                        .addGap(0, 0, 0)
                        .addComponent(comboSupp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15))
                    .addGroup(roundPanel4Layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(25, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(lblHome))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(roundPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(12, 12, 12)
                        .addComponent(roundPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(roundPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHome, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(roundPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roundPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roundPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnEmployee.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnEmployee.setText("Employees");
        btnEmployee.setBorder(null);
        btnEmployee.setBorderPainted(false);
        btnEmployee.setContentAreaFilled(false);
        btnEmployee.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEmployee.setFocusPainted(false);
        btnEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmployeeActionPerformed(evt);
            }
        });

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnOrder.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnOrder.setText("Order");
        btnOrder.setBorder(null);
        btnOrder.setBorderPainted(false);
        btnOrder.setContentAreaFilled(false);
        btnOrder.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnOrder.setFocusPainted(false);
        btnOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrderActionPerformed(evt);
            }
        });

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnReport.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnReport.setText("Report");
        btnReport.setBorder(null);
        btnReport.setBorderPainted(false);
        btnReport.setContentAreaFilled(false);
        btnReport.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnReport.setFocusPainted(false);
        btnReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportActionPerformed(evt);
            }
        });

        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnSales.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        btnSales.setText("Sales");
        btnSales.setBorder(null);
        btnSales.setBorderPainted(false);
        btnSales.setContentAreaFilled(false);
        btnSales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSales.setFocusPainted(false);
        btnSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalesActionPerformed(evt);
            }
        });

        btnLogOut.setText("Log out");
        btnLogOut.setFocusPainted(false);
        btnLogOut.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAppName)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSales, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnReport, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 359, Short.MAX_VALUE)
                .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblAppName, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                        .addComponent(jSeparator1)
                        .addComponent(btnEmployee, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator2)
                        .addComponent(btnOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator3)
                        .addComponent(jSeparator4)
                        .addComponent(btnSales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        getAccessibleContext().setAccessibleName("frame");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmployeeActionPerformed
        EmployeeView ev = new EmployeeView(loggedUser);
        ev.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnEmployeeActionPerformed

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        LoginView lv = new LoginView();
        lv.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogOutActionPerformed

    private void btnSellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSellActionPerformed
        SellView sellView = new SellView(loggedUser, this);
        sellView.setVisible(true);
    }//GEN-LAST:event_btnSellActionPerformed

    private void btnOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrderActionPerformed
        OrderView orderView = new OrderView(loggedUser);
        orderView.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnOrderActionPerformed

    private void btnSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalesActionPerformed
        SaleView view = new SaleView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnSalesActionPerformed

    private void btnStoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStoreActionPerformed
        String[] boxItem = comboOrder.getSelectedItem().toString().split(":");
        long orderId = Long.parseLong(boxItem[1].trim());
        Order order = OrderJPA.getOrederById(orderId);

        if (InventoryJPA.updateInventoryLevels(order)) {
            JOptionPane.showMessageDialog(null, "Order nº" + order.getId() + " was collected and stored in the inventory.", "Completed", 1);
            OrderJPA.updateOrderStatus(order);
            refreshFrame();
            listComboOrder();
            btnSupply.doClick();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to collect order nº" + order.getId(), "Error", 0);
        }
    }//GEN-LAST:event_btnStoreActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int idxx = table.getSelectedRow();
        long id = (long) table.getValueAt(idxx, 0);
        if (idxx < 0) {
            JOptionPane.showMessageDialog(null, "Select one row to delete.");
        } else {
            Object[] options = {"Yes", "No"};
            int confirmation = JOptionPane.showOptionDialog(null, "Are you sure you want to delete this?",
                    "WARNING", 2, 2, null, options, table);
            if (confirmation == 0) {
                if (InventoryJPA.deleteFromInventory(id)) {
                    JOptionPane.showMessageDialog(null, "Deleted successfully.", "Completed", 1);
                    refreshFrame();
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to delete from inventory.", "Error", 0);
                }
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        if (txtSearch.getText().isBlank() || txtSearch.getText().isEmpty()) {
            refreshFrame();
        } else {
            InventoryView result = InventoryJPA.searchProductView(txtSearch.getText().trim());
            final String[] columns = {"ID", "Product", "Description", "Price", "Qnt."};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            Object[] rowData = {
                result.getProductId(),
                result.getProductName(),
                result.getDescription(),
                result.getPrice(),
                result.getStocklevels()
            };
            model.addRow(rowData);
            table.setModel(model);
            centerCells(table);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void lblAppNameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAppNameMouseClicked
        HomeView view = new HomeView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_lblAppNameMouseClicked

    private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportActionPerformed
        ReportView view = new ReportView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnReportActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        if (txtDescription.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Inform a product description.");
        } else if (txtProductName.getText().isEmpty() || txtProductName.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "Inform the product's name.");
        } else {
            Product product = new Product();
            Inventory inventory = new Inventory();
            Price salePrice = new Price();
            Price supplyPrice = new Price();

            int comboIdx = comboSupp.getSelectedIndex();
            if (comboIdx > 0) {
                Supplier supplier = SupplierJPA.findSupplierByName(comboSupp.getSelectedItem().toString());
                product.setSupplier(supplier);
                product.setName(txtProductName.getText().trim());
                product.setDescription(txtDescription.getText());
                product.setOrderLevel(0);

                inventory.setProduct(product);
                inventory.setStocklevel(0);

                Double price = Double.valueOf(JOptionPane.showInputDialog(null, "Inform the seller's price of a unit."));
                if (price > 0.0) {
                    salePrice.setProduct(product);
                    salePrice.setPrice(0.00);
                    salePrice.setTypeSale();

                    supplyPrice.setProduct(product);
                    supplyPrice.setPrice(price);
                    supplyPrice.setTypeSupply();

                    if (InventoryJPA.addNewProduct(product, inventory)) {
                        if (PriceJPA.newPrice(salePrice) && PriceJPA.newPrice(supplyPrice)) {
                            JOptionPane.showMessageDialog(null, "New product registered.", "Completed", 1);
                            List<Price> prices = product.getPrices();
                            if (prices == null) {
                                prices = new ArrayList<>();
                                product.setPrices(prices);
                            }
                            prices.add(salePrice);
                            prices.add(supplyPrice);
                            table.setModel(listModel());
                            centerCells(table);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to register new product", "Error", 0);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid value.", "Error", 0);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Select the product's supplier.");
            }
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnEditPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditPriceActionPerformed
        EditPricesView view = new EditPricesView(this);
        view.setVisible(true);
    }//GEN-LAST:event_btnEditPriceActionPerformed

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
            java.util.logging.Logger.getLogger(HomeView.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomeView.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomeView.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomeView.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new HomeView().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private senac.myinventory.util.MyButton2 btnDelete;
    private senac.myinventory.util.MyButton2 btnEditPrice;
    private javax.swing.JButton btnEmployee;
    private senac.myinventory.util.MyButton2 btnLogOut;
    private javax.swing.JButton btnOrder;
    private javax.swing.JButton btnReport;
    private javax.swing.JButton btnSales;
    private senac.myinventory.util.MyButton2 btnSave;
    private senac.myinventory.util.MyButton2 btnSearch;
    private senac.myinventory.util.MyButton2 btnSell;
    private senac.myinventory.util.MyButton2 btnStore;
    private senac.myinventory.util.MyButton btnSupply;
    private javax.swing.JComboBox<String> comboOrder;
    private javax.swing.JComboBox<String> comboSupp;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel lblAppName;
    private javax.swing.JLabel lblComboBox;
    private javax.swing.JLabel lblComboSupp;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblHome;
    private javax.swing.JLabel lblOrderDetails;
    private javax.swing.JLabel lblProductName;
    private javax.swing.JLabel lblStockLevel;
    private javax.swing.JLabel lblStockNumber;
    private senac.myinventory.util.GradientPanel pnlMain;
    private senac.myinventory.util.RoundPanel roundPanel1;
    private senac.myinventory.util.RoundPanel roundPanel2;
    private senac.myinventory.util.RoundPanel roundPanel3;
    private senac.myinventory.util.RoundPanel roundPanel4;
    private javax.swing.JTable table;
    private javax.swing.JTextPane txtDescription;
    private javax.swing.JTextPane txtOrderDetails;
    private senac.myinventory.util.RoundTextField txtProductName;
    private senac.myinventory.util.RoundTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
