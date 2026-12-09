package oop_uidesign;

import Functions.OrderList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class OrderPanel extends javax.swing.JPanel {

    private OrderList currentProduct;
    private DefaultTableModel tableModel;

    public OrderPanel() {
        initComponents();
        tblHistory.setModel(Functions.HistoryStore.model);
        tableModel = (DefaultTableModel) tblOrder.getModel();
        tableModel.setRowCount(0);

        //move the title in the table into the center 
        ((javax.swing.table.DefaultTableCellRenderer) tblOrder.getTableHeader()
                .getDefaultRenderer())
                .setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        tableModel = Functions.OrderCart.model;
        tblOrder.setModel(tableModel);
        tableModel.addTableModelListener(e -> updateGrandTotal());
        updateGrandTotal();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QtyFrame = new javax.swing.JFrame();
        pnlOrderQty = new javax.swing.JPanel();
        pnlProductQty = new javax.swing.JPanel();
        lblOrderQty6 = new javax.swing.JLabel();
        lblProduct6 = new javax.swing.JLabel();
        qtySelect = new javax.swing.JSpinner();
        btnSave6 = new javax.swing.JButton();
        OrderAnalog = new javax.swing.JFrame();
        lblItemOrder = new javax.swing.JPanel();
        lblFrom = new javax.swing.JLabel();
        txtTo = new javax.swing.JTextField();
        lblTo = new javax.swing.JLabel();
        txtFrom = new javax.swing.JTextField();
        lblOrder = new javax.swing.JLabel();
        JtableList = new javax.swing.JScrollPane();
        tblHistory = new javax.swing.JTable();
        pnlGoBack = new javax.swing.JPanel();
        btnGoback = new javax.swing.JLabel();
        tableLists = new javax.swing.JScrollPane();
        tblOrder = new javax.swing.JTable();
        pnlGrandTotal = new javax.swing.JPanel();
        lblGrandTotal = new javax.swing.JLabel();
        pnlAdjustment = new javax.swing.JPanel();
        txtSearch = new javax.swing.JTextField();
        txtProductName = new javax.swing.JTextField();
        lblQauntity = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        txtCost = new javax.swing.JTextField();
        txtLineTotal = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnConfirm = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        pnlOrderQty.setLayout(new java.awt.BorderLayout());

        pnlProductQty.setBackground(new java.awt.Color(46, 63, 63));
        pnlProductQty.setForeground(new java.awt.Color(187, 165, 143));

        lblOrderQty6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblOrderQty6.setForeground(new java.awt.Color(187, 165, 143));
        lblOrderQty6.setText("Order Qty");

        lblProduct6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblProduct6.setForeground(new java.awt.Color(187, 165, 143));
        lblProduct6.setText("Product ");

        qtySelect.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        qtySelect.setModel(new javax.swing.SpinnerNumberModel(1, 1, 1000, 1));

        btnSave6.setBackground(new java.awt.Color(34, 48, 48));
        btnSave6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSave6.setForeground(new java.awt.Color(255, 255, 255));
        btnSave6.setText("Save");
        btnSave6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSave6MouseClicked(evt);
            }
        });
        btnSave6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSave6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlProductQtyLayout = new javax.swing.GroupLayout(pnlProductQty);
        pnlProductQty.setLayout(pnlProductQtyLayout);
        pnlProductQtyLayout.setHorizontalGroup(
            pnlProductQtyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProductQtyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlProductQtyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlProductQtyLayout.createSequentialGroup()
                        .addComponent(lblOrderQty6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(qtySelect))
                    .addComponent(lblProduct6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addGroup(pnlProductQtyLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnSave6, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlProductQtyLayout.setVerticalGroup(
            pnlProductQtyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProductQtyLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblProduct6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlProductQtyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrderQty6)
                    .addComponent(qtySelect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnSave6)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlOrderQty.add(pnlProductQty, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout QtyFrameLayout = new javax.swing.GroupLayout(QtyFrame.getContentPane());
        QtyFrame.getContentPane().setLayout(QtyFrameLayout);
        QtyFrameLayout.setHorizontalGroup(
            QtyFrameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlOrderQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        QtyFrameLayout.setVerticalGroup(
            QtyFrameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlOrderQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        lblItemOrder.setBackground(new java.awt.Color(46, 63, 63));

        lblFrom.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFrom.setForeground(new java.awt.Color(187, 165, 143));
        lblFrom.setText("From");

        txtTo.setBackground(new java.awt.Color(34, 48, 48));
        txtTo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblTo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTo.setForeground(new java.awt.Color(187, 165, 143));
        lblTo.setText("To");

        txtFrom.setBackground(new java.awt.Color(34, 48, 48));
        txtFrom.setForeground(new java.awt.Color(255, 255, 255));
        txtFrom.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        txtFrom.setCaretColor(new java.awt.Color(255, 255, 255));
        txtFrom.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        txtFrom.setSelectionColor(new java.awt.Color(255, 255, 255));
        txtFrom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFromActionPerformed(evt);
            }
        });

        lblOrder.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOrder.setForeground(new java.awt.Color(187, 165, 143));
        lblOrder.setText("Orders");

        tblHistory.setBackground(new java.awt.Color(34, 48, 48));
        tblHistory.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        tblHistory.setForeground(new java.awt.Color(187, 165, 143));
        tblHistory.setModel(new javax.swing.table.DefaultTableModel(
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
        JtableList.setViewportView(tblHistory);
        if (tblHistory.getColumnModel().getColumnCount() > 0) {
            tblHistory.getColumnModel().getColumn(0).setResizable(false);
            tblHistory.getColumnModel().getColumn(1).setResizable(false);
            tblHistory.getColumnModel().getColumn(2).setResizable(false);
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
                                .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTo)
                    .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        setBackground(new java.awt.Color(46, 63, 63));
        setPreferredSize(new java.awt.Dimension(800, 510));

        tblOrder.setAutoCreateRowSorter(true);
        tblOrder.setBackground(new java.awt.Color(34, 48, 48));
        tblOrder.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblOrder.setForeground(new java.awt.Color(255, 255, 255));
        tblOrder.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "No.", "Product Name", "Unit price", "Quantity", "Total price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrder.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblOrder.setFillsViewportHeight(true);
        tblOrder.setSelectionBackground(new java.awt.Color(0, 0, 0));
        tblOrder.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblOrder.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                tblOrderInputMethodTextChanged(evt);
            }
        });
        tableLists.setViewportView(tblOrder);
        if (tblOrder.getColumnModel().getColumnCount() > 0) {
            tblOrder.getColumnModel().getColumn(1).setPreferredWidth(250);
        }

        pnlGrandTotal.setBackground(new java.awt.Color(34, 48, 48));
        pnlGrandTotal.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlGrandTotal.setForeground(new java.awt.Color(187, 165, 143));

        lblGrandTotal.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblGrandTotal.setForeground(new java.awt.Color(187, 165, 143));
        lblGrandTotal.setText("Grand Total");

        javax.swing.GroupLayout pnlGrandTotalLayout = new javax.swing.GroupLayout(pnlGrandTotal);
        pnlGrandTotal.setLayout(pnlGrandTotalLayout);
        pnlGrandTotalLayout.setHorizontalGroup(
            pnlGrandTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlGrandTotalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblGrandTotal, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlGrandTotalLayout.setVerticalGroup(
            pnlGrandTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlGrandTotalLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(lblGrandTotal)
                .addContainerGap())
        );

        pnlAdjustment.setBackground(new java.awt.Color(34, 48, 48));
        pnlAdjustment.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Search Product", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 16), new java.awt.Color(187, 165, 143))); // NOI18N
        pnlAdjustment.setForeground(new java.awt.Color(187, 165, 143));

        txtSearch.setBackground(new java.awt.Color(255, 255, 255));
        txtSearch.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(46, 63, 63));

        txtProductName.setBackground(new java.awt.Color(255, 255, 255));
        txtProductName.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtProductName.setForeground(new java.awt.Color(46, 63, 63));

        lblQauntity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblQauntity.setForeground(new java.awt.Color(187, 165, 143));
        lblQauntity.setText("Qty");

        txtQty.setBackground(new java.awt.Color(255, 255, 255));
        txtQty.setForeground(new java.awt.Color(46, 63, 63));
        txtQty.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtQty.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        txtQty.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtQtyMouseClicked(evt);
            }
        });

        txtCost.setBackground(new java.awt.Color(255, 255, 255));
        txtCost.setForeground(new java.awt.Color(46, 63, 63));
        txtCost.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtCost.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtLineTotal.setBackground(new java.awt.Color(255, 255, 255));
        txtLineTotal.setForeground(new java.awt.Color(46, 63, 63));
        txtLineTotal.setHorizontalAlignment(javax.swing.JTextField.CENTER);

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
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 211, Short.MAX_VALUE)
                    .addComponent(txtProductName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                        .addComponent(lblQauntity)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(txtCost, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtLineTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlAdjustmentLayout.setVerticalGroup(
            pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAdjustmentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAdjustmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQauntity)
                    .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCost, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLineTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32))
        );

        btnConfirm.setBackground(new java.awt.Color(34, 48, 48));
        btnConfirm.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnConfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnConfirmMouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(187, 165, 143));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Confirm Order");

        javax.swing.GroupLayout btnConfirmLayout = new javax.swing.GroupLayout(btnConfirm);
        btnConfirm.setLayout(btnConfirmLayout);
        btnConfirmLayout.setHorizontalGroup(
            btnConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnConfirmLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnConfirmLayout.setVerticalGroup(
            btnConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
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
                        .addComponent(pnlAdjustment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConfirm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnlGrandTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(tableLists, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlGrandTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnConfirm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlAdjustment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents

    private void tblOrderInputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_tblOrderInputMethodTextChanged
        if (currentProduct == null) {
            JOptionPane.showMessageDialog(this, "Search for a product first.");
            return;
        }
        qtySelect.setValue(1);
    }//GEN-LAST:event_tblOrderInputMethodTextChanged

    private void btnSearchMouseClicked23(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSearchMouseClicked23
        String search = txtSearch.getText().trim();

        for (int i = 0; i < tblOrder.getRowCount(); i++) {
            String name = tblOrder.getValueAt(i, 0).toString();

            if (name.equalsIgnoreCase(search)) {
                txtProductName.setText(name);
                txtCost.setText(tblOrder.getValueAt(i, 1).toString());
                txtQty.setText(tblOrder.getValueAt(i, 2).toString());
                txtLineTotal.setText(tblOrder.getValueAt(i, 3).toString());
                tblOrder.setRowSelectionInterval(i, i);
                return;
            }
        }

        javax.swing.JOptionPane.showMessageDialog(this, "Product not found.");
    }//GEN-LAST:event_btnSearchMouseClicked23

    private void txtQtyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtQtyMouseClicked
        QtyFrame.setSize(172, 158);
        QtyFrame.setLocationRelativeTo(null);
        QtyFrame.setAlwaysOnTop(true);
        QtyFrame.setVisible(true);
        QtyFrame.setResizable(false);
    }//GEN-LAST:event_txtQtyMouseClicked

    private void btnSave6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSave6MouseClicked
        String name = txtProductName.getText().trim();
        String qtyText = txtQty.getText().trim();

        if (!qtyText.matches("[1-9]\\d{0,5}")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a valid quantity.");
            return;
        }

        int qty = Integer.parseInt(qtyText);

        for (int i = 0; i < tblOrder.getRowCount(); i++) {
            if (tblOrder.getValueAt(i, 0).toString().equalsIgnoreCase(name)) {
                double cost = Double.parseDouble(tblOrder.getValueAt(i, 1).toString());
                double lineTotal = cost * qty;

                txtCost.setText(String.valueOf(cost));
                txtLineTotal.setText(String.valueOf(lineTotal));

                tblOrder.setValueAt(qty, i, 2);        // Quantity
                tblOrder.setValueAt(lineTotal, i, 3);  // Total price
            }
            return;

        }

        javax.swing.JOptionPane.showMessageDialog(this, "Search for a product first.");
    }//GEN-LAST:event_btnSave6MouseClicked

    private void btnConfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnConfirmMouseClicked
// 1. Get the model of the order table (the table on the Order screen)
    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) tblOrder.getModel();

    // 2. Add up the Total price column (column 3)
    double grandTotal = 0;
    for (int i = 0; i < model.getRowCount(); i++) {
        grandTotal += Double.parseDouble(model.getValueAt(i, 3).toString());
    }

    // 3. Stop if there is nothing to order
    if (model.getRowCount() == 0 || grandTotal <= 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "No items to order.");
        return;
    }

    // 4. Date and status
    String date = java.time.LocalDate.now().toString();
    String status = "Completed";

    // 5. Save to history
    Functions.HistoryStore.insert(new Functions.HistoryRecord(date, grandTotal, status));

    // 6. Add a row to the table inside the Order Analog window
    javax.swing.table.DefaultTableModel histModel =
        (javax.swing.table.DefaultTableModel) tblHistory.getModel();
    histModel.addRow(new Object[]{
        date,
        String.format("%.2f", grandTotal),
        status
    });

    // 7. Show the Order Analog window
    OrderAnalog.pack();
    OrderAnalog.setLocationRelativeTo(this);
    OrderAnalog.setVisible(true);

    // 8. Clear the order table last
    model.setRowCount(0);
    }//GEN-LAST:event_btnConfirmMouseClicked

    private void btnGobackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnGobackMouseClicked
        OrderAnalog.dispose();
    }//GEN-LAST:event_btnGobackMouseClicked

    private void btnSave6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSave6ActionPerformed

        String name = txtProductName.getText().trim();
        int qty = ((Number) qtySelect.getValue()).intValue();

        for (int i = 0; i < tblOrder.getRowCount(); i++) {
            if (qty > 0 && tblOrder.getValueAt(i, 0).toString().equalsIgnoreCase(name)) {
                double cost = Double.parseDouble(tblOrder.getValueAt(i, 1).toString());

                tblOrder.setValueAt(qty, i, 2);          // Quantity
                tblOrder.setValueAt(cost * qty, i, 3);   // Total price

                txtQty.setText(String.valueOf(qty));
                txtCost.setText(String.valueOf(cost));
                txtLineTotal.setText(String.valueOf(cost * qty));

                txtSearch.setText("");
                txtProductName.setText("");
                txtQty.setText("");
                txtCost.setText("");
                txtLineTotal.setText("");
                currentProduct = null;
                qtySelect.setValue(1);
                QtyFrame.dispose();
                return;
            }
        }

        javax.swing.JOptionPane.showMessageDialog(QtyFrame,
                "Search a product and choose a quantity first.");

    }//GEN-LAST:event_btnSave6ActionPerformed

    private void txtFromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFromActionPerformed
        Functions.HistoryStore.search(txtFrom.getText().trim(), txtTo.getText().trim());
    }//GEN-LAST:event_txtFromActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JtableList;
    private javax.swing.JFrame OrderAnalog;
    private javax.swing.JFrame QtyFrame;
    private javax.swing.JPanel btnConfirm;
    private javax.swing.JLabel btnGoback;
    private javax.swing.JButton btnSave6;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JLabel lblGrandTotal;
    private javax.swing.JPanel lblItemOrder;
    private javax.swing.JLabel lblOrder;
    private javax.swing.JLabel lblOrderQty6;
    private javax.swing.JLabel lblProduct6;
    private javax.swing.JLabel lblQauntity;
    private javax.swing.JLabel lblTo;
    private javax.swing.JPanel pnlAdjustment;
    private javax.swing.JPanel pnlGoBack;
    private javax.swing.JPanel pnlGrandTotal;
    private javax.swing.JPanel pnlOrderQty;
    private javax.swing.JPanel pnlProductQty;
    private javax.swing.JSpinner qtySelect;
    private javax.swing.JScrollPane tableLists;
    private javax.swing.JTable tblHistory;
    private javax.swing.JTable tblOrder;
    private javax.swing.JTextField txtCost;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JTextField txtLineTotal;
    private javax.swing.JTextField txtProductName;
    private javax.swing.JTextField txtQty;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtTo;
    // End of variables declaration//GEN-END:variables

    private void updateGrandTotal() {
        javax.swing.table.DefaultTableModel model
                = (javax.swing.table.DefaultTableModel) tblOrder.getModel();
        double total = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            Object v = model.getValueAt(i, 3);
            if (v != null) {
                try {
                    total += Double.parseDouble(v.toString());
                } catch (NumberFormatException e) {
                }
            }
        }
        lblGrandTotal.setText("Grand Total: ₱" + String.format("%.2f", total));
    }
}
