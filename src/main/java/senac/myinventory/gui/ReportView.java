package senac.myinventory.gui;

import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import senac.myinventory.persistence.Balance;
import senac.myinventory.persistence.Report;
import senac.myinventory.persistence.Transaction;
import senac.myinventory.persistence.User;
import senac.myinventory.repository.BalanceJPA;
import senac.myinventory.repository.ReportJPA;
import senac.myinventory.repository.TransactionJPA;
import senac.myinventory.util.DateFormat;
import senac.myinventory.util.Screen;

public class ReportView extends javax.swing.JFrame {

    private ReportView() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private User loggedUser;
    private boolean isFirstAction = true;

    public ReportView(User user) {
        initComponents();
        this.loggedUser = user;
        Screen.fullScreen(this);
        unableComponents();
        setComponentsSwitch();
        refreshInterface();
        comboBox.addActionListener((ActionEvent ev) -> {
            if (comboBox.isVisible()) {

                final String[] columns = {"ID", "Date", "Amount", "Type", "Employee"};
                DefaultTableModel model = new DefaultTableModel(columns, 0) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

                String startDate = DateFormat.javaToSql(comboBox.getSelectedItem().toString());
                String endDate = DateFormat.javaToSql(lblDate.getText());

                List<Transaction> list = TransactionJPA.getTransactionsWithinPeriod(startDate, endDate);
                for (Transaction t : list) {
                    Object[] rowData = {
                        t.getId(),
                        DateFormat.sqlToJava(t.getDate()),
                        t.getAmount(),
                        t.getType(),
                        t.getEmployee().getName()
                    };
                    model.addRow(rowData);
                }
                table.setModel(model);
                centerCells(table);

            } else {
                refreshInterface();
            }
        });
    }

    private DefaultTableModel transactionModel() {
        final String[] columns = {"ID", "Date", "Amount", "Type", "Employee"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<Transaction> transactionList = TransactionJPA.transactionList();
        for (Transaction t : transactionList) {
            Object[] rowData = {
                t.getId(),
                DateFormat.sqlToJava(t.getDate()),
                t.getAmount(),
                t.getType(),
                t.getEmployee().getName()
            };
            model.addRow(rowData);
        }
        return model;
    }

    private DefaultTableModel reportModel() {
        final String[] columns = {"ID", "Date", "Income", "Expense", "Details"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<Report> reportList = ReportJPA.reportList();
        for (Report r : reportList) {
            Object[] rowData = {
                r.getId(),
                DateFormat.sqlToJava(r.getDate()),
                r.getTotalIncome(),
                r.getTotalExpenses(),
                r.getDetails()
            };
            model.addRow(rowData);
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

    private void refreshInterface() {
        table.setModel(transactionModel());
        reportTable.setModel(reportModel());
        centerCells(table);
        centerCells(reportTable);
        lblBalance.setText(String.valueOf(BalanceJPA.getBalance().getAmount()));
        listDates();
        Date today = new Date();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        String formattedDate = format.format(today);
        lblDate.setText(formattedDate);
    }

    private void unableComponents() {
        lblTextPane.setVisible(false);
        txtPane.setEnabled(false);
        txtPane.setText(ReportJPA.getLatestReportDetails());
        btnRegister.setVisible(false);
        comboBox.setVisible(false);
    }

    private void setComponentsSwitch() {
        btnNewReport.addActionListener((ActionEvent e) -> {
            toggleNewReport();
        });
    }

    private void toggleNewReport() {
        if (isFirstAction) {
            lblTextPane.setVisible(true);
            txtPane.setText("");
            txtPane.setEnabled(true);
            btnRegister.setVisible(true);
            comboBox.setVisible(true);
            btnNewReport.setText("Cancel");
        } else {
            unableComponents();
            btnNewReport.setText("New Report");
            refreshInterface();
        }
        isFirstAction = !isFirstAction;
    }

    private void listDates() {
        comboBox.removeAllItems();
        comboBox.addItem("-------------------");
        List<String> dates = TransactionJPA.getDates();
        for (String date : dates) {
            String rowData = DateFormat.sqlToJava(date);
            comboBox.addItem(rowData);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMain = new senac.myinventory.util.GradientPanel();
        lblAppName = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblHome = new javax.swing.JLabel();
        roundPanel1 = new senac.myinventory.util.RoundPanel();
        btnNewReport = new senac.myinventory.util.MyButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtPane = new javax.swing.JTextPane();
        lblTextPane = new javax.swing.JLabel();
        btnRegister = new senac.myinventory.util.MyButton2();
        comboBox = new javax.swing.JComboBox<>();
        roundPanel2 = new senac.myinventory.util.RoundPanel();
        lblAccountBalance = new javax.swing.JLabel();
        lblBalance = new javax.swing.JLabel();
        roundPanel3 = new senac.myinventory.util.RoundPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        btnDeposit = new senac.myinventory.util.MyButton2();
        btnWithdraw = new senac.myinventory.util.MyButton2();
        jScrollPane3 = new javax.swing.JScrollPane();
        reportTable = new javax.swing.JTable();
        lblDate = new javax.swing.JLabel();
        roundPanel4 = new senac.myinventory.util.RoundPanel();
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
        lblHome.setText("Dashboard");

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));

        btnNewReport.setForeground(new java.awt.Color(51, 51, 51));
        btnNewReport.setText("New Report");
        btnNewReport.setFocusPainted(false);
        btnNewReport.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnNewReport.setRadius(30);

        jScrollPane2.setViewportView(txtPane);

        lblTextPane.setForeground(new java.awt.Color(51, 51, 51));
        lblTextPane.setText("Write details:");

        btnRegister.setText("Register");
        btnRegister.setFocusPainted(false);
        btnRegister.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });

        comboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnNewReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRegister, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(comboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(46, 46, 46)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(lblTextPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(12, 12, 12))
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(btnNewReport, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblTextPane)))
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(comboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10))
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE)
                        .addGap(18, 18, 18))))
        );

        roundPanel2.setBackground(new java.awt.Color(255, 255, 255));

        lblAccountBalance.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        lblAccountBalance.setForeground(new java.awt.Color(51, 51, 51));
        lblAccountBalance.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAccountBalance.setText("Account Balance:");

        lblBalance.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        lblBalance.setForeground(new java.awt.Color(51, 51, 51));
        lblBalance.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBalance.setText("000000");

        javax.swing.GroupLayout roundPanel2Layout = new javax.swing.GroupLayout(roundPanel2);
        roundPanel2.setLayout(roundPanel2Layout);
        roundPanel2Layout.setHorizontalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAccountBalance, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(lblBalance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        roundPanel2Layout.setVerticalGroup(
            roundPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAccountBalance)
                .addGap(42, 42, 42)
                .addComponent(lblBalance)
                .addContainerGap(70, Short.MAX_VALUE))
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

        btnDeposit.setText("Deposit");
        btnDeposit.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnDeposit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepositActionPerformed(evt);
            }
        });

        btnWithdraw.setText("Withdraw");
        btnWithdraw.setFont(new java.awt.Font("Cantarell", 1, 15)); // NOI18N
        btnWithdraw.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWithdrawActionPerformed(evt);
            }
        });

        reportTable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(reportTable);

        javax.swing.GroupLayout roundPanel3Layout = new javax.swing.GroupLayout(roundPanel3);
        roundPanel3.setLayout(roundPanel3Layout);
        roundPanel3Layout.setHorizontalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(roundPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE))
                    .addGroup(roundPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnWithdraw, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        roundPanel3Layout.setVerticalGroup(
            roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel3Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnWithdraw, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(roundPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 418, Short.MAX_VALUE))
                .addGap(14, 14, 14))
        );

        lblDate.setFont(new java.awt.Font("Cantarell", 1, 18)); // NOI18N
        lblDate.setForeground(new java.awt.Color(51, 51, 51));
        lblDate.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lblDate.setText("dd/MM/yyyy");

        roundPanel4.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout roundPanel4Layout = new javax.swing.GroupLayout(roundPanel4);
        roundPanel4.setLayout(roundPanel4Layout);
        roundPanel4Layout.setHorizontalGroup(
            roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 341, Short.MAX_VALUE)
        );
        roundPanel4Layout.setVerticalGroup(
            roundPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(roundPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblHome))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(roundPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(roundPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHome, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        btnSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalesActionPerformed(evt);
            }
        });

        btnLogOut.setText("Log out");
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblAppNameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAppNameMouseClicked
        HomeView view = new HomeView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_lblAppNameMouseClicked

    private void btnEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmployeeActionPerformed
        EmployeeView ev = new EmployeeView(loggedUser);
        ev.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnEmployeeActionPerformed

    private void btnOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrderActionPerformed
        OrderView orderView = new OrderView(loggedUser);
        orderView.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnOrderActionPerformed

    private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportActionPerformed
        ReportView view = new ReportView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnReportActionPerformed

    private void btnSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalesActionPerformed
        SaleView view = new SaleView(loggedUser);
        view.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnSalesActionPerformed

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        LoginView lv = new LoginView();
        lv.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogOutActionPerformed

    private void btnWithdrawActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWithdrawActionPerformed
        float amount = Float.parseFloat(JOptionPane.showInputDialog(null, "Inform the amount you would like to withdraw"));
        Transaction transaction = new Transaction();
        transaction.setDate(DateFormat.javaToSql(lblDate.getText()));
        transaction.setEmployee(loggedUser.getEmployee());
        transaction.setAmount(amount);
        transaction.setTypeExpense();
        if (TransactionJPA.newTransaction(transaction)) {
            JOptionPane.showMessageDialog(null, "Withdraw completed successfully.", "Success", 1);
            Balance balance = Balance.getInstance();
            balance.setAmount(balance.getAmount() - amount);
            BalanceJPA.updateBalance(balance);
            refreshInterface();

        } else {
            JOptionPane.showMessageDialog(null, "Failed to withdraw your money.", "Error", 0);
        }
    }//GEN-LAST:event_btnWithdrawActionPerformed

    private void btnDepositActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepositActionPerformed
        float amount = Float.parseFloat(JOptionPane.showInputDialog(null, "Inform the amount you would like to deposit"));
        Transaction transaction = new Transaction();
        transaction.setDate(DateFormat.javaToSql(lblDate.getText()));
        transaction.setEmployee(loggedUser.getEmployee());
        transaction.setAmount(amount);
        transaction.setTypeIncome();
        if (TransactionJPA.newTransaction(transaction)) {
            JOptionPane.showMessageDialog(null, "Deposit completed successfully.", "Success", 1);

            Balance balance = Balance.getInstance();
            balance.setAmount(balance.getAmount() + amount);
            BalanceJPA.updateBalance(balance);
            refreshInterface();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to deposit your money.", "Error", 0);
        }
    }//GEN-LAST:event_btnDepositActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        if (comboBox.getSelectedIndex() > 0) {
            Report report = new Report();

            String endDate = DateFormat.javaToSql(lblDate.getText());
            String startDate = DateFormat.javaToSql(comboBox.getSelectedItem().toString());

            report.setDate(endDate);
            report.setDetails(txtPane.getText());
            Double totalIncome = TransactionJPA.getAllIncome(startDate, endDate);

            if (totalIncome == null) {
                report.setTotalIncome(0.00);
            } else {
                report.setTotalIncome(totalIncome);
            }
            Double totalExpenses = TransactionJPA.getAllExpenses(startDate, endDate);
            if (totalExpenses == null) {
                report.setTotalExpenses(0.00);
            } else {
                report.setTotalExpenses(totalExpenses);
            }
            List<Transaction> list = TransactionJPA.getTransactionsWithinPeriod(startDate, endDate);
            if (list == null) {
                JOptionPane.showMessageDialog(null, "No transactions were found.", "Empty", 1);
            } else {
                if (ReportJPA.writeReport(report, list)) {
                    JOptionPane.showMessageDialog(null, "New report just dropped.", "Completed", 1);
                    btnNewReport.doClick();
                    refreshInterface();
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Inform a start date.");
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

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
            java.util.logging.Logger.getLogger(ReportView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReportView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReportView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReportView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReportView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private senac.myinventory.util.MyButton2 btnDeposit;
    private javax.swing.JButton btnEmployee;
    private senac.myinventory.util.MyButton2 btnLogOut;
    private senac.myinventory.util.MyButton btnNewReport;
    private javax.swing.JButton btnOrder;
    private senac.myinventory.util.MyButton2 btnRegister;
    private javax.swing.JButton btnReport;
    private javax.swing.JButton btnSales;
    private senac.myinventory.util.MyButton2 btnWithdraw;
    private javax.swing.JComboBox<String> comboBox;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel lblAccountBalance;
    private javax.swing.JLabel lblAppName;
    private javax.swing.JLabel lblBalance;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblHome;
    private javax.swing.JLabel lblTextPane;
    private senac.myinventory.util.GradientPanel pnlMain;
    private javax.swing.JTable reportTable;
    private senac.myinventory.util.RoundPanel roundPanel1;
    private senac.myinventory.util.RoundPanel roundPanel2;
    private senac.myinventory.util.RoundPanel roundPanel3;
    private senac.myinventory.util.RoundPanel roundPanel4;
    private javax.swing.JTable table;
    private javax.swing.JTextPane txtPane;
    // End of variables declaration//GEN-END:variables
}
