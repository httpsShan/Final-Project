package oop_uidesign;

import java.awt.CardLayout;
import java.awt.Color;

public class OrderManagement extends javax.swing.JFrame {

    private final java.awt.Color paneClick = new java.awt.Color(34, 48, 48);
    
    public OrderManagement() {
        initComponents();
        
        //add code for Store Logo and another title then refractor change color pallete
        setTitle("Snack & Stack - Dashboard");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/icons/Storelogo60x60.png")).getImage());
        
        setLocationRelativeTo(null);

        setResizable(false);

        btndashB.setOpaque(true);
        btndashB.setBackground(paneClick);

    }

    private void initContentCards() {

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        topPanel = new javax.swing.JPanel();
        Title = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        sidepanel = new javax.swing.JPanel();
        btndashB = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnproduct = new javax.swing.JPanel();
        productM = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnorder = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        productM1 = new javax.swing.JLabel();
        iconlogout = new javax.swing.JLabel();
        btnlogout = new javax.swing.JLabel();
        lbltitle = new javax.swing.JLabel();
        contentPanel = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1000, 600));

        mainPanel.setBackground(new java.awt.Color(153, 153, 153));
        mainPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        mainPanel.setMinimumSize(new java.awt.Dimension(1000, 600));
        mainPanel.setPreferredSize(new java.awt.Dimension(1000, 600));
        mainPanel.setLayout(null);

        topPanel.setBackground(new java.awt.Color(34, 48, 48));
        topPanel.setPreferredSize(new java.awt.Dimension(1000, 50));

        Title.setBackground(new java.awt.Color(25, 118, 210));
        Title.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 24)); // NOI18N
        Title.setForeground(new java.awt.Color(187, 165, 143));
        Title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Title.setText("Snack & Stack");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/Storelogo50x50 (1).png"))); // NOI18N
        jLabel2.setText("jLabel2");

        javax.swing.GroupLayout topPanelLayout = new javax.swing.GroupLayout(topPanel);
        topPanel.setLayout(topPanelLayout);
        topPanelLayout.setHorizontalGroup(
            topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Title, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(753, Short.MAX_VALUE))
        );
        topPanelLayout.setVerticalGroup(
            topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topPanelLayout.createSequentialGroup()
                .addGroup(topPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Title, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainPanel.add(topPanel);
        topPanel.setBounds(0, 0, 1000, 50);

        sidepanel.setBackground(new java.awt.Color(82, 61, 53));

        btndashB.setBackground(new java.awt.Color(82, 61, 53));
        btndashB.setForeground(new java.awt.Color(80, 112, 210));
        btndashB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btndashBMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btndashBMousePressed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/sidebarDashboard.png"))); // NOI18N

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(187, 165, 143));
        jLabel5.setText("Dashboard");
        jLabel5.setPreferredSize(new java.awt.Dimension(82, 50));
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout btndashBLayout = new javax.swing.GroupLayout(btndashB);
        btndashB.setLayout(btndashBLayout);
        btndashBLayout.setHorizontalGroup(
            btndashBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btndashBLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(54, Short.MAX_VALUE))
        );
        btndashBLayout.setVerticalGroup(
            btndashBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btndashBLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(btndashBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21))
        );

        btnproduct.setBackground(new java.awt.Color(82, 61, 53));
        btnproduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnproductMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnproductMousePressed(evt);
            }
        });

        productM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        productM.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/productSidebar.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(187, 165, 143));
        jLabel4.setText("Product");

        javax.swing.GroupLayout btnproductLayout = new javax.swing.GroupLayout(btnproduct);
        btnproduct.setLayout(btnproductLayout);
        btnproductLayout.setHorizontalGroup(
            btnproductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnproductLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(productM, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addContainerGap(79, Short.MAX_VALUE))
        );
        btnproductLayout.setVerticalGroup(
            btnproductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(btnproductLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(btnproductLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(productM, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(13, 13, 13))
        );

        btnorder.setBackground(new java.awt.Color(82, 61, 53));
        btnorder.setMaximumSize(new java.awt.Dimension(200, 50));
        btnorder.setMinimumSize(new java.awt.Dimension(100, 36));
        btnorder.setPreferredSize(new java.awt.Dimension(200, 50));
        btnorder.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnorderMouseClicked(evt);
            }
        });
        btnorder.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(187, 165, 143));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Order ");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel6MousePressed(evt);
            }
        });
        btnorder.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 13, -1, -1));

        productM1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        productM1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/OrderM.png"))); // NOI18N
        btnorder.add(productM1, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 6, 31, 30));

        iconlogout.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        iconlogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logout18.png"))); // NOI18N
        iconlogout.setText("jLabel9");

        btnlogout.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btnlogout.setForeground(new java.awt.Color(187, 165, 143));
        btnlogout.setText("Logout");
        btnlogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnlogoutMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout sidepanelLayout = new javax.swing.GroupLayout(sidepanel);
        sidepanel.setLayout(sidepanelLayout);
        sidepanelLayout.setHorizontalGroup(
            sidepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidepanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnproduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnorder, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btndashB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(sidepanelLayout.createSequentialGroup()
                        .addComponent(iconlogout, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnlogout, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sidepanelLayout.setVerticalGroup(
            sidepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidepanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btndashB, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnproduct, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnorder, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(379, 379, 379)
                .addGroup(sidepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnlogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(iconlogout, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)))
        );

        btnorder.getAccessibleContext().setAccessibleDescription("50");

        mainPanel.add(sidepanel);
        sidepanel.setBounds(0, 50, 200, 550);

        lbltitle.setBackground(new java.awt.Color(34, 48, 48));
        lbltitle.setFont(new java.awt.Font("Calibri", 1, 20)); // NOI18N
        lbltitle.setForeground(new java.awt.Color(34, 48, 48));
        lbltitle.setText("Dashboard");
        mainPanel.add(lbltitle);
        lbltitle.setBounds(210, 70, 230, 25);

        contentPanel.setBackground(new java.awt.Color(255, 255, 255));
        contentPanel.setName(""); // NOI18N

        jLabel8.setBackground(new java.awt.Color(153, 153, 153));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("this is a dashboard panel");
        jLabel8.setOpaque(true);
        jLabel8.setPreferredSize(new java.awt.Dimension(169, 600));

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
        );

        mainPanel.add(contentPanel);
        contentPanel.setBounds(200, 90, 800, 510);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btndashBMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btndashBMousePressed

        btndashB.setOpaque(true);
        btndashB.setBackground(paneClick);
    }//GEN-LAST:event_btndashBMousePressed

    private void btnproductMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnproductMousePressed
        btnproduct.setOpaque(true);
        btnproduct.setBackground(paneClick);
    }//GEN-LAST:event_btnproductMousePressed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked

    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel6MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MousePressed
        btnorder.setOpaque(true);
        btnorder.setBackground(paneClick);
    }//GEN-LAST:event_jLabel6MousePressed

    private void btndashBMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btndashBMouseClicked
        selectMenu(btndashB, "Dashboard ");
        showPage(new HomePanel());
    }//GEN-LAST:event_btndashBMouseClicked

    private void btnproductMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnproductMouseClicked
        selectMenu(btnproduct, "Product Management");
        showPage(new ProductPanel());
    }//GEN-LAST:event_btnproductMouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel6MouseClicked

    private void btnorderMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnorderMouseClicked
        selectMenu(btnorder, "Order Management");
        showPage(new OrderPanel());
    }//GEN-LAST:event_btnorderMouseClicked

    private void btnlogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnlogoutMouseClicked
        int choice = javax.swing.JOptionPane.showConfirmDialog(this, "Confirm Logout?", "NO", javax.swing.JOptionPane.YES_NO_OPTION);

        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }//GEN-LAST:event_btnlogoutMouseClicked

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(OrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {

                new OrderManagement().setVisible(true);
            }

        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Title;
    private javax.swing.JPanel btndashB;
    private javax.swing.JLabel btnlogout;
    private javax.swing.JPanel btnorder;
    private javax.swing.JPanel btnproduct;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel iconlogout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel productM;
    private javax.swing.JLabel productM1;
    private javax.swing.JPanel sidepanel;
    private javax.swing.JPanel topPanel;
    // End of variables declaration//GEN-END:variables

    private void selectMenu(javax.swing.JPanel selected, String title) {
        javax.swing.JPanel[] menus = {btndashB, btnproduct, btnorder};

        for (javax.swing.JPanel menu : menus) {
            menu.setBackground(sidepanel.getBackground());
        }
        selected.setBackground(new java.awt.Color(34, 48, 48));
        lbltitle.setText(title);
        sidepanel.repaint();
    }

    private void showPage(javax.swing.JPanel page) {
        contentPanel.removeAll();
        contentPanel.setLayout(new java.awt.BorderLayout());
        contentPanel.add(page, java.awt.BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
