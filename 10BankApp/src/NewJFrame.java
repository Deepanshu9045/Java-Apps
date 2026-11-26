import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class NewJFrame extends javax.swing.JFrame {

    /**
     * Creates new form NewJFrame
     */
public NewJFrame() {
        initComponents();
        dbConnection();
        getAccount();
        initListeners(); // <--- Add this line here
    }


    Connection connection;
    
    private Connection dbConnection(){
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_db11", "root", "@Deep2003");
            System.out.println("DB connected");
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        return connection;
    }
    
    @SuppressWarnings("unchecked")
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Credit", "Debit" }));
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 210, 250, 40));

        jLabel2.setText("Select Account Details");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 50, 150, 50));

        getContentPane().add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 50, 250, 40));

        jLabel3.setText("Opening Balance");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, 150, 50));

        jLabel4.setText("Amount");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 270, 150, 50));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 160, 250, 40));

        jButton1.setText("Save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 93, 140, 70));

        jLabel5.setText("Transaction Type");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, 150, 50));
        getContentPane().add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 270, 250, 40));

        jLabel6.setText("Name");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, 150, 50));
        getContentPane().add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, 250, 40));

        jLabel1.setText("Generate Report 1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, -1, -1));

        jButton2.setText("Generate");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 380, 100, 30));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 600, -1));

        jLabel7.setText("Select Account No");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 340, 120, 60));

        getContentPane().add(jComboBox3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 350, 190, 40));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 420, 750, 340));

        jButton3.setText("Generate");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 350, 150, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    saveDetails();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
generateReport1();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
generateReport2();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void getAccount(){
        String sql = "SELECT * FROM mst_account";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery();
            while(result.next()){
                jComboBox2.addItem(result.getInt("account_no") + " - " + result.getString("name") +" - "+ result.getDouble("opening_balance"));
                jComboBox3.addItem(result.getInt("account_no") + " - " + result.getString("name"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void initListeners() {
        jComboBox2.addItemListener((java.awt.event.ItemEvent evt) -> {
            if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                fetchAccountDetails();
            }
        });
    }
    
    private void fetchAccountDetails() {
    String selectedItem = (String) jComboBox2.getSelectedItem();
    if (selectedItem == null || selectedItem.isEmpty()) return;

    // Extracts the account number (assumes format "account_no - name - opening_balance")
    String accNoStr = selectedItem.split(" - ")[0].trim();

    String sql = "SELECT name, opening_balance FROM mst_account WHERE account_no = ?";
    try {
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, Integer.parseInt(accNoStr));
        ResultSet result = statement.executeQuery();
        
        if (result.next()) {
            jTextField4.setText(result.getString("name"));           // Name textbox
            jTextField2.setText(result.getString("opening_balance")); // Opening Balance textbox
        }
    } catch (SQLException | NumberFormatException ex) {
        Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    
       private void saveDetails(){
            String sql = "INSERT INTO transaction_dtls (account_no, opening_balance, transaction_type, amount, closing_balance) VALUES (?,?,?,?,?)";
    try {
                PreparedStatement statement = connection.prepareStatement(sql);
                
                //accountno
                String item = (String) jComboBox2.getSelectedItem();
                int accNo = Integer.parseInt(item.split("-")[0].trim());
                statement.setInt(1, accNo);
                
                //openingbalance
                double opBalance = Double.parseDouble(item.split("-")[2].trim());
                statement.setDouble(2, opBalance);
                
                //transaction type
                String transType = (String) jComboBox1.getSelectedItem();
                statement.setString(3, transType);
                
                //amount
                String txt = jTextField3.getText();
                double amount = Double.parseDouble(txt);
                statement.setDouble(4, amount);
                
                //closingbalance calculation
                double closingBalance;
                if ("Credit".equalsIgnoreCase(transType)) {
                    closingBalance = opBalance + amount;
                } else {
                    closingBalance = opBalance - amount;
                }
                statement.setDouble(5, closingBalance);  
                
                statement.executeUpdate();
                JOptionPane.showMessageDialog(rootPane, "Data Saved");
                
                
    } catch (SQLException ex) {
        Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
    }
       }
       
       private void generateReport1(){
            String sql = "SELECT t.account_no, m.name, "
            + "SUM(CASE WHEN t.transaction_type = 'Debit' THEN t.amount ELSE 0 END) AS Total_Amt_Debit, "
            + "SUM(CASE WHEN t.transaction_type = 'Credit' THEN t.amount ELSE 0 END) AS Total_Amt_Credit, "
            + "MAX(t.closing_balance) AS Closing_Balance "
            + "FROM transaction_dtls t "
            + "INNER JOIN mst_account m ON t.account_no = m.account_no "
            + "GROUP BY t.account_no, m.name";
    
            DefaultTableModel model = new DefaultTableModel(new Object[]{"Account No", "Name", "Total Amt Debit", "Total Amt Credit", "Closing Balance"},0);
            
    try {
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery();
                
                while(result.next()){
                    model.addRow(new Object[] {
                        result.getInt("account_no"),
                        result.getString("name"),
                        result.getDouble("Total_Amt_Debit"),
                        result.getDouble("Total_Amt_Credit"),
                        result.getDouble("Closing_Balance")
                    });
                }
                
                jTable1.setModel(model);
        
    } catch (SQLException ex) {
        Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
    }
       }
       
       private void generateReport2(){
            String sql = "SELECT t.account_no, m.name, t.transaction_type, t.opening_balance, t.amount, t.closing_balance "
            + "FROM transaction_dtls t "
            + "JOIN mst_account m ON t.account_no = m.account_no "
            + "WHERE t.account_no = ?";
            
            DefaultTableModel model = new DefaultTableModel(new Object[]{"Account No", "Name", "Credit/Debit", "Opening Balance", "Amount", "Closing Balance"},0);
       
    try {
                PreparedStatement statement = connection.prepareStatement(sql);
                
                //get account no
                String item  = (String) jComboBox3.getSelectedItem();
                int accountNo = Integer.parseInt(item.split("-")[0].trim());
                statement.setInt(1, accountNo);
                
                ResultSet result = statement.executeQuery();
                while(result.next()){
                    model.addRow(new Object[]{
                        result.getInt("account_no"),
                        result.getString("name"),
                        result.getString("transaction_type"),
                        result.getDouble("opening_balance"),
                        result.getDouble("amount"),
                        result.getDouble("closing_balance")
                    });
                }
                
                jTable2.setModel(model);
                
    } catch (SQLException ex) {
        Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
    }
       }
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
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    //</editor-fold>
    
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new RunnableImpl());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables

    private static class RunnableImpl implements Runnable {

        public RunnableImpl() {
        }

        @Override
        public void run() {
            new NewJFrame().setVisible(true);
        }
    }
}
