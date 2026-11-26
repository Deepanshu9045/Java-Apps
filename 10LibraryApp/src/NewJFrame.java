import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class NewJFrame extends javax.swing.JFrame {
    
    public NewJFrame() {
        initComponents();
        dbConnection();
        getItem();
    }
    
    Connection connection;
    
    private Connection dbConnection(){
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db10", "root", "@Deep2003");
            
            System.out.println("DB Connected");
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        return connection;
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Book Quantity");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 150, 70));

        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 42, 180, 40));

        jLabel2.setText("Select Book");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 30, 150, 70));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 170, 180, 40));

        jLabel3.setText("Person Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 150, 70));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 180, 40));

        jButton1.setText("Save & Generate Report");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 100, 180, 70));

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 790, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
saveDetails();
generateReport();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed


    private void getItem(){
        String sql = "SELECT book_id, book_type, book_price FROM mst_table";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery();
            while(result.next()){
                jComboBox1.addItem(result.getInt("book_id") + " - " + result.getString("book_type") + " - " + result.getInt("book_price"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
private void saveDetails(){
        String sql = "INSERT INTO sale_table (book_id, person_name, book_quantity, discount, amount) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            
            //book id
            String item = (String) jComboBox1.getSelectedItem();
            if (item == null) {
                JOptionPane.showMessageDialog(rootPane, "Please select a book.");
                return;
            }
            int bookId = Integer.parseInt(item.split("-")[0].trim());
            statement.setInt(1, bookId);
            
            //person name
            String txt = jTextField2.getText();
            statement.setString(2, txt);
            
            //book quantity
            String txtQty = jTextField1.getText();
            int qty = Integer.parseInt(txtQty);
            
            if(qty <= 10){
               statement.setInt(3, qty);
            } else {
               JOptionPane.showMessageDialog(rootPane, "Any person can buy maximum 10 books.");
               return; // <-- CRITICAL: Stops execution here so it doesn't try to save
            }
            
            //discount
            String bookType = item.split("-")[1].trim();
            
            int bookPrice = Integer.parseInt(item.split("-")[2].trim());
            
            double amount = bookPrice * qty;
            double discountRate = 0.0;
            
            // Discount Condition Check
            if(amount > 500 && (
                ("Computer".equalsIgnoreCase(bookType) && qty > 5) || 
                ("Management".equalsIgnoreCase(bookType) && qty > 4)
            )){
                discountRate = 0.20; // 20% discount rate
            }
            
            // Save discount rate/percentage to database column
            
            // Final Amount Calculation (Subtracting 20% properly)
            double discountAmount = amount * discountRate;
            statement.setDouble(4, discountAmount);
            double finalBillAmount = amount - discountAmount;
            statement.setDouble(5, finalBillAmount);
            
            // Execute database insert
            statement.executeUpdate();
            JOptionPane.showMessageDialog(rootPane, "Details saved successfully!");
                
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(rootPane, "Please enter a valid number for quantity.");
        }
    }    
    private void generateReport(){
        String sql = "SELECT book_id, person_name, book_quantity, amount FROM sale_table";
        
        DefaultTableModel model = new DefaultTableModel(new Object[]{"#", "Book ID", "Person Name", "Boook Quantity", "Amount"},0); 
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery();
            int i = 1;
            while(result.next()){
                model.addRow(new Object[]{
                    i++,
                    result.getInt("book_id"),
                    result.getString("person_name"),
                    result.getInt("book_quantity"),
                    result.getInt("amount")
                });
            }
            
            jTable1.setModel(model);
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new NewJFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
