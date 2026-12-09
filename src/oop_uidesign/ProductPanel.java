/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package oop_uidesign;

import FunctionsProduct.*;
import javax.swing.SwingUtilities;
import oop_uidesign.OrderManagement;

;

public class ProductPanel extends javax.swing.JPanel {

    private final ProductList products = new ProductList();

    public ProductPanel() {
        initComponents();
        setupTable();
        ProductFile.load(products);
        refreshTable();
    }

    private void setupTable() {
        javax.swing.table.DefaultTableCellRenderer headerCenter
                = (javax.swing.table.DefaultTableCellRenderer) tblProducts.getTableHeader().getDefaultRenderer();
        headerCenter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.table.DefaultTableCellRenderer center
                = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        for (int i = 0; i < tblProducts.getColumnCount(); i++) {
            tblProducts.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        javax.swing.table.DefaultTableCellRenderer deleteRenderer
                = new javax.swing.table.DefaultTableCellRenderer();
        deleteRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        deleteRenderer.setForeground(new java.awt.Color(255, 120, 120));

        SpinnerCell spinnerCell = new SpinnerCell();
        tblProducts.getColumnModel().getColumn(4).setCellRenderer(spinnerCell);
        tblProducts.getColumnModel().getColumn(4).setCellEditor(spinnerCell);
        tblProducts.getColumnModel().getColumn(5).setCellRenderer(deleteRenderer);

        tblProducts.setRowHeight(28);
        tblProducts.setBackground(new java.awt.Color(34, 48, 48));
        tblProducts.setForeground(java.awt.Color.WHITE);
        tblProducts.setFillsViewportHeight(true);
    }

    private void refreshTable() {
        if (tblProducts.isEditing()) {
            tblProducts.getCellEditor().cancelCellEditing();
        }
        javax.swing.table.DefaultTableModel model
                = (javax.swing.table.DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            model.addRow(new Object[]{i + 1, p.getName(),
                String.format("%,.2f", p.getPrice()),
                p.getStock(), p.getQty(), "Delete"});
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPrice.setText("");
        txtName.requestFocus();
    }

    private class SpinnerCell extends javax.swing.AbstractCellEditor
            implements javax.swing.table.TableCellRenderer, javax.swing.table.TableCellEditor {

        private final javax.swing.JSpinner renderSpinner = makeSpinner();
        private final javax.swing.JSpinner editSpinner = makeSpinner();
        private boolean loading = false;
        private int editRow = -1;

        SpinnerCell() {
            editSpinner.addChangeListener(e -> {
                if (!loading && editRow >= 0 && editRow < products.size()) {
                    products.get(editRow).setQty((Integer) editSpinner.getValue());
                    ProductFile.save(products);
                    fireEditingStopped();
                }
            });
        }

        private javax.swing.JSpinner makeSpinner() {
            javax.swing.JSpinner s = new javax.swing.JSpinner(
                    new javax.swing.SpinnerNumberModel(0, 0, 9999, 1));
            s.setBorder(javax.swing.BorderFactory.createEmptyBorder());
            javax.swing.JSpinner.DefaultEditor ed = (javax.swing.JSpinner.DefaultEditor) s.getEditor();
            ed.getTextField().setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
            ed.getTextField().setFont(ed.getTextField().getFont().deriveFont(java.awt.Font.BOLD));
            return s;
        }

        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable t,
                Object v, boolean sel, boolean focus, int row, int col) {
            renderSpinner.setValue(Integer.valueOf(String.valueOf(v)));
            return renderSpinner;
        }

        @Override
        public java.awt.Component getTableCellEditorComponent(javax.swing.JTable t,
                Object v, boolean sel, int row, int col) {
            editRow = row;
            loading = true;
            editSpinner.setValue(Integer.valueOf(String.valueOf(v)));
            loading = false;
            return editSpinner;
        }

        @Override
        public Object getCellEditorValue() {
            return editSpinner.getValue();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        productPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        productName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        priceName = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        labelProductList = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        btnAddProduct2 = new javax.swing.JButton();

        productPanel.setBackground(new java.awt.Color(46, 63, 63));

        formPanel.setBackground(new java.awt.Color(34, 48, 48));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ADD NEW PRODUCT", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(187, 165, 143))); // NOI18N
        formPanel.setForeground(new java.awt.Color(153, 153, 153));

        productName.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        productName.setForeground(new java.awt.Color(187, 165, 143));
        productName.setText("Product Name");

        txtName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNameActionPerformed(evt);
            }
        });

        priceName.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        priceName.setForeground(new java.awt.Color(187, 165, 143));
        priceName.setText("Price");

        txtPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPriceActionPerformed(evt);
            }
        });

        btnAdd.setBackground(new java.awt.Color(187, 165, 143));
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(0, 0, 0));
        btnAdd.setText("+ ADD PRODUCT");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnCancel.setBackground(new java.awt.Color(187, 165, 143));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(0, 0, 0));
        btnCancel.setText("CANCEL");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(productName)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(119, 119, 119)
                        .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(priceName)
                            .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addComponent(btnAdd)
                        .addGap(90, 90, 90)
                        .addComponent(btnCancel)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(productName)
                    .addComponent(priceName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnCancel))
                .addGap(22, 22, 22))
        );

        labelProductList.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        labelProductList.setText("PRODUCT LIST");

        jScrollPane1.setBackground(new java.awt.Color(34, 48, 48));
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        tblProducts.setBackground(new java.awt.Color(34, 48, 48));
        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "No.", "Product Name", "Price", "Current Stock", "Stock Qty", "Actions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProducts.setFillsViewportHeight(true);
        tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProducts);
        if (tblProducts.getColumnModel().getColumnCount() > 0) {
            tblProducts.getColumnModel().getColumn(0).setMinWidth(50);
            tblProducts.getColumnModel().getColumn(0).setPreferredWidth(40);
            tblProducts.getColumnModel().getColumn(0).setMaxWidth(60);
        }

        btnAddProduct2.setBackground(new java.awt.Color(187, 165, 143));
        btnAddProduct2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAddProduct2.setForeground(new java.awt.Color(0, 0, 0));
        btnAddProduct2.setText("ADD TO ORDER");
        btnAddProduct2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProduct2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout productPanelLayout = new javax.swing.GroupLayout(productPanel);
        productPanel.setLayout(productPanelLayout);
        productPanelLayout.setHorizontalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(productPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAddProduct2, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 748, Short.MAX_VALUE)
                        .addComponent(labelProductList, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(formPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        productPanelLayout.setVerticalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(productPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelProductList)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAddProduct2)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(productPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(productPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            String name = txtName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());

            if (name.isEmpty() || price < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Enter a name and a price of 0 or more.");
                return;
            }

            Product p = products.find(name);
            if (p != null) {
                p.setStock(p.getStock() + 1);
            } else {
                products.add(new Product(name, price));
            }
            ProductFile.save(products);
            refreshTable();
            clearForm();
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a valid price (numbers only).");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        clearForm();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void txtPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPriceActionPerformed

    private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductsMouseClicked
        int row = tblProducts.rowAtPoint(evt.getPoint());
        int col = tblProducts.columnAtPoint(evt.getPoint());

        if (row >= 0 && row < products.size() && col == 5) {
            Product p = products.get(row);
            int ok = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Delete \"" + p.getName() + "\"?", "Confirm Delete",
                    javax.swing.JOptionPane.YES_NO_OPTION);
            if (ok == javax.swing.JOptionPane.YES_OPTION) {
                products.remove(p);
                ProductFile.save(products);
                refreshTable();
            }
        }
         
    }//GEN-LAST:event_tblProductsMouseClicked

    private void btnAddProduct2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProduct2ActionPerformed
        int ok = javax.swing.JOptionPane.showConfirmDialog(this,
                "Clear all products from the list?", "ADD PRODUCT TO ORDER",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (ok == javax.swing.JOptionPane.YES_OPTION) {
            while (products.size() > 0) {
                products.remove(products.get(0));
            }
            ProductFile.save(products);
            refreshTable();
        }
        if (tblProducts.isEditing()) tblProducts.getCellEditor().stopCellEditing();

    Functions.OrderCart.model.setRowCount(0);

    for (int i = 0; i < tblProducts.getRowCount(); i++) {
        String name = String.valueOf(tblProducts.getValueAt(i, 1));
        String qtyText = String.valueOf(tblProducts.getValueAt(i, 4)).trim();

        if (!qtyText.matches("[1-9]\\d{0,5}")) continue;   // skip blank or 0

        double price = Double.parseDouble(String.valueOf(tblProducts.getValueAt(i, 2)));
        int qty = Integer.parseInt(qtyText);

        Functions.OrderCart.model.addRow(new Object[]{name, price, qty, price * qty});
    }

    if (Functions.OrderCart.model.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "Enter a Stock Qty first.");
        return;
    }
    
    ((OrderManagement) SwingUtilities.getWindowAncestor(this)).openOrderPage();
    }//GEN-LAST:event_btnAddProduct2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnAddProduct2;
    private javax.swing.JButton btnCancel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelProductList;
    private javax.swing.JLabel priceName;
    private javax.swing.JLabel productName;
    private javax.swing.JPanel productPanel;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPrice;
    // End of variables declaration//GEN-END:variables
}
