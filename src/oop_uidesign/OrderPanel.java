package oop_uidesign;

public class OrderPanel extends javax.swing.JPanel {


    public OrderPanel() {
        initComponents();
        
        
        
        //move the title in the table into the center 
        ((javax.swing.table.DefaultTableCellRenderer) tblOrders.getTableHeader()
        .getDefaultRenderer())
        .setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
   
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QtyFrame = new javax.swing.JFrame();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        lblOrderQty6 = new javax.swing.JLabel();
        lblProduct6 = new javax.swing.JLabel();
        qtySelect = new javax.swing.JSpinner();
        btnSave6 = new javax.swing.JButton();
        OrderAnalog = new javax.swing.JFrame();
        lblItemOrder = new javax.swing.JPanel();
        lblFrom = new javax.swing.JLabel();
        textFieldDate = new javax.swing.JTextField();
        lblTo = new javax.swing.JLabel();
        textFieldDateFrom = new javax.swing.JTextField();
        lblOrder = new javax.swing.JLabel();
        JtableList = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pnlGoBack = new javax.swing.JPanel();
        btnGoback = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        tableLists = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        pnlGrandTotal = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        pnlAdjustment = new javax.swing.JPanel();
        lblSearchProductName1 = new javax.swing.JLabel();
        txtFSearcg = new javax.swing.JTextField();
        txtFProduct = new javax.swing.JTextField();
        lblQauntity = new javax.swing.JLabel();
        txtQuantity = new javax.swing.JTextField();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnConfirmOrder = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        jPanel5.setBackground(new java.awt.Color(46, 63, 63));
        jPanel5.setForeground(new java.awt.Color(187, 165, 143));

        lblOrderQty6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblOrderQty6.setForeground(new java.awt.Color(187, 165, 143));
        lblOrderQty6.setText("Order Qty");

        lblProduct6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblProduct6.setForeground(new java.awt.Color(187, 165, 143));
        lblProduct6.setText("Product ");

        qtySelect.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N

        btnSave6.setBackground(new java.awt.Color(34, 48, 48));
        btnSave6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSave6.setForeground(new java.awt.Color(255, 255, 255));
        btnSave6.setText("Save");
        btnSave6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSave6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblOrderQty6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(qtySelect, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE))
                    .addComponent(lblProduct6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnSave6, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblProduct6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrderQty6)
                    .addComponent(qtySelect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnSave6)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout QtyFrameLayout = new javax.swing.GroupLayout(QtyFrame.getContentPane());
        QtyFrame.getContentPane().setLayout(QtyFrameLayout);
        QtyFrameLayout.setHorizontalGroup(
            QtyFrameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        QtyFrameLayout.setVerticalGroup(
            QtyFrameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        lblItemOrder.setBackground(new java.awt.Color(46, 63, 63));

        lblFrom.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFrom.setForeground(new java.awt.Color(187, 165, 143));
        lblFrom.setText("From");

        textFieldDate.setBackground(new java.awt.Color(34, 48, 48));
        textFieldDate.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblTo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTo.setForeground(new java.awt.Color(187, 165, 143));
        lblTo.setText("To");

        textFieldDateFrom.setBackground(new java.awt.Color(34, 48, 48));
        textFieldDateFrom.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblOrder.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOrder.setForeground(new java.awt.Color(187, 165, 143));
        lblOrder.setText("Orders");

        jTable1.setBackground(new java.awt.Color(34, 48, 48));
        jTable1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jTable1.setForeground(new java.awt.Color(187, 165, 143));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Date", "GrandTotal", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtableList.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
        }

        pnlGoBack.setBackground(new java.awt.Color(34, 48, 48));
        pnlGoBack.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnGoback.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGoback.setForeground(new java.awt.Color(187, 165, 143));
        btnGoback.setText("< Go Back to Order");
        btnGoback.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnGobackMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnlGoBackLayout = new javax.swing.GroupLayout(pnlGoBack);
        pnlGoBack.setLayout(pnlGoBackLayout);
        pnlGoBackLayout.setHorizontalGroup(
            pnlGoBackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlGoBackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnGoback, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlGoBackLayout.setVerticalGroup(
            pnlGoBackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlGoBackLayout.createSequentialGroup()
                .addComponent(btnGoback, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout lblItemOrderLayout = new javax.swing.GroupLayout(lblItemOrder);
        lblItemOrder.setLayout(lblItemOrderLayout);
        lblItemOrderLayout.setHorizontalGroup(
            lblItemOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblItemOrderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(lblItemOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JtableList, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(lblItemOrderLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(lblItemOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lblItemOrderLayout.createSequentialGroup()
                                .addComponent(lblFrom)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(textFieldDateFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(textFieldDate, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(lblItemOrderLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(pnlGoBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        lblItemOrderLayout.setVerticalGroup(
            lblItemOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblItemOrderLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(lblItemOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFrom)
                    .addComponent(textFieldDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTo)
                    .addComponent(textFieldDateFrom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblOrder)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtableList, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlGoBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        pnlGoBack.getAccessibleContext().setAccessibleName("");

        javax.swing.GroupLayout OrderAnalogLayout = new javax.swing.GroupLayout(OrderAnalog.getContentPane());
        OrderAnalog.getContentPane().setLayout(OrderAnalogLayout);
        OrderAnalogLayout.setHorizontalGroup(
            OrderAnalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OrderAnalogLayout.createSequentialGroup()
                .addComponent(lblItemOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        OrderAnalogLayout.setVerticalGroup(
            OrderAnalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblItemOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jLabel5.setText("jLabel5");

        setBackground(new java.awt.Color(46, 63, 63));
        setPreferredSize(new java.awt.Dimension(800, 510));

        tblOrders.setAutoCreateRowSorter(true);
        tblOrders.setBackground(new java.awt.Color(34, 48, 48));
        tblOrders.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblOrders.setForeground(new java.awt.Color(255, 51, 153));
        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Product Name", "Unit price", "Quantity", "Total price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrders.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblOrders.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                tblOrdersInputMethodTextChanged(evt);
            }
        });
        tableLists.setViewportView(tblOrders);
        if (tblOrders.getColumnModel().getColumnCount() > 0) {
            tblOrders.getColumnModel().getColumn(0).setPreferredWidth(250);
        }

        pnlGrandTotal.setBackground(new java.awt.Color(34, 48, 48));
        pnlGrandTotal.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(187, 165, 143));
        jLabel3.setText("Grand Total");

        javax.swing.GroupLayout pnlGrandTotalLayout = new javax.swing.GroupLayout(pnlGrandTotal);
        pnlGrandTotal.setLayout(pnlGrandTotalLayout);
        pnlGrandTotalLayout.setHorizontalGroup(
            pnlGrandTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlGrandTotalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlGrandTotalLayout.setVerticalGroup(
            pnlGrandTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlGrandTotalLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addContainerGap())
        );

        pnlAdjustment.setBackground(new java.awt.Color(34, 48, 48));
        pnlAdjustment.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblSearchProductName1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSearchProductName1.setForeground(new java.awt.Color(187, 165, 143));
        lblSearchProductName1.setText("Search Product ");

        txtFSearcg.setBackground(new java.awt.Color(255, 255, 255));
        txtFSearcg.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtFSearcg.setForeground(new java.awt.Color(46, 63, 63));

        txtFProduct.setBackground(new java.awt.Color(255, 255, 255));
        txtFProduct.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtFProduct.setForeground(new java.awt.Color(46, 63, 63));

        lblQauntity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblQauntity.setForeground(new java.awt.Color(187, 165, 143));
        lblQauntity.setText("Qty");

        txtQuantity.setBackground(new java.awt.Color(255, 255, 255));
        txtQuantity.setForeground(new java.awt.Color(46, 63, 63));
        txtQuantity.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtQuantity.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtQuantityMouseClicked(evt);
            }
        });

        jTextField1.setBackground(new java.awt.Color(255, 255, 255));
        jTextField1.setForeground(new java.awt.Color(46, 63, 63));
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jTextField2.setBackground(new java.awt.Color(255, 255, 255));
        jTextField2.setForeground(new java.awt.Color(46, 63, 63));
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(187, 165, 143));
        jLabel1.setText("Cost");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(187, 165, 143));
        jLabel2.setText("Line Total");

        btnSearch.setBackground(new java.awt.Color(255, 255, 255));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(46, 63, 63));
        btnSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/searchIcon_1.png"))); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSearchMouseClicked23(evt);
            }
        });

        javax.swing.GroupLayout pnlAdjustmentLayout = new javax.swing.GroupLayout(pnlAdjustment);
        pnlAdjustment.setLayout(pnlAdjustmentLayout);
        pnlAdjustmentLayout.setHorizontalGroup(
            pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                        .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtFSearcg, javax.swing.GroupLayout.DEFAULT_SIZE, 211, Short.MAX_VALUE)
                            .addComponent(txtFProduct))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                                .addComponent(lblQauntity)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblSearchProductName1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlAdjustmentLayout.setVerticalGroup(
            pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSearchProductName1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFSearcg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQauntity)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21))
        );

        btnConfirmOrder.setBackground(new java.awt.Color(34, 48, 48));
        btnConfirmOrder.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnConfirmOrder.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnConfirmOrderMouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(187, 165, 143));
        jLabel4.setText("Confirm Order");

        javax.swing.GroupLayout btnConfirmOrderLayout = new javax.swing.GroupLayout(btnConfirmOrder);
        btnConfirmOrder.setLayout(btnConfirmOrderLayout);
        btnConfirmOrderLayout.setHorizontalGroup(
            btnConfirmOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnConfirmOrderLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel4)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        btnConfirmOrderLayout.setVerticalGroup(
            btnConfirmOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnConfirmOrderLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tableLists, javax.swing.GroupLayout.PREFERRED_SIZE, 753, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(pnlGrandTotal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlAdjustment, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConfirmOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)))
                .addGap(27, 27, 27))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(tableLists, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlGrandTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnlAdjustment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(53, Short.MAX_VALUE))
        );

        getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents

    private void tblOrdersInputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_tblOrdersInputMethodTextChanged
       
    }//GEN-LAST:event_tblOrdersInputMethodTextChanged

    private void btnSearchMouseClicked23(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSearchMouseClicked23
        String searchText = txtFSearcg.getText();
        txtFProduct.setText(searchText);
    }//GEN-LAST:event_btnSearchMouseClicked23

    private void txtQuantityMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtQuantityMouseClicked
       QtyFrame.setSize(172, 158);
       QtyFrame.setLocationRelativeTo(null);
       QtyFrame.setAlwaysOnTop(true);
       QtyFrame.setVisible(true);
       QtyFrame.setResizable(false);
    }//GEN-LAST:event_txtQuantityMouseClicked

    private void btnSave6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSave6MouseClicked
       int qty = (int) qtySelect.getValue();
       txtQuantity.setText(String.valueOf(qty));
       QtyFrame.dispose();
    }//GEN-LAST:event_btnSave6MouseClicked

    private void btnConfirmOrderMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnConfirmOrderMouseClicked
        OrderAnalog.setSize(608, 350);
        OrderAnalog.setLocationRelativeTo(null);
        OrderAnalog.setAlwaysOnTop(true);
        OrderAnalog.setVisible(true);
        OrderAnalog.setResizable(false);
    }//GEN-LAST:event_btnConfirmOrderMouseClicked

    private void btnGobackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnGobackMouseClicked
        OrderAnalog.dispose();
    }//GEN-LAST:event_btnGobackMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JtableList;
    private javax.swing.JFrame OrderAnalog;
    private javax.swing.JFrame QtyFrame;
    private javax.swing.JPanel btnConfirmOrder;
    private javax.swing.JLabel btnGoback;
    private javax.swing.JButton btnSave6;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JPanel lblItemOrder;
    private javax.swing.JLabel lblOrder;
    private javax.swing.JLabel lblOrderQty6;
    private javax.swing.JLabel lblProduct6;
    private javax.swing.JLabel lblQauntity;
    private javax.swing.JLabel lblSearchProductName1;
    private javax.swing.JLabel lblTo;
    private javax.swing.JPanel pnlAdjustment;
    private javax.swing.JPanel pnlGoBack;
    private javax.swing.JPanel pnlGrandTotal;
    private javax.swing.JSpinner qtySelect;
    private javax.swing.JScrollPane tableLists;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTextField textFieldDate;
    private javax.swing.JTextField textFieldDateFrom;
    private javax.swing.JTextField txtFProduct;
    private javax.swing.JTextField txtFSearcg;
    private javax.swing.JTextField txtQuantity;
    // End of variables declaration//GEN-END:variables
}
