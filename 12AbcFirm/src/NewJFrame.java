import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class NewJFrame extends javax.swing.JFrame {

    public NewJFrame() {
        initComponents();
        dbConnection();
        loadCombo();
    }


    Connection connection;
    
    private Connection dbConnection(){
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/abc_firm_db12", "root", "@Deep2003");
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

        jLabel1.setText("Enter No of Professionals");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 140, 50));

        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 40, 230, 40));

        jLabel2.setText("Select Profession");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, 130, 50));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, 230, 40));

        jLabel3.setText("Department Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 130, 50));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 90, 230, 40));

        jButton1.setText("Save & Generate Report");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 80, 180, 70));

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 650, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        saveDetails();
        report();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed


    private void loadCombo(){
        String sql = "SELECT * FROM mst_professional_type";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery();
            while(result.next()){
                jComboBox1.addItem(result.getInt("profession_type_id") + " - " + result.getString("profession_type_name") + " - " + result.getDouble("one_time_charges"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void saveDetails(){
        String sql = "INSERT INTO tbl_deployment (profession_type_id, department_name, no_of_professionals, one_time_charges, tax, charges) VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            
            //profession type id
            String item = (String) jComboBox1.getSelectedItem();
            int id = Integer.parseInt(item.split("-")[0].trim());
            statement.setInt(1, id);
                    
            //department name
            String deptName = jTextField2.getText();
            statement.setString(2, deptName);
            
            //no of professionals
            String txt = jTextField1.getText();
            int NOP = Integer.parseInt(txt);
            statement.setInt(3, NOP);
            
            //one time charges
            double OTCharges = Double.parseDouble(item.split("-")[2].trim());
            double TOTCharges = OTCharges * NOP;
            statement.setDouble(4, TOTCharges);
            
            //tax
             double tax = 18.00;
             statement.setDouble(5, tax);
             
            //charges
            double charges = TOTCharges + (TOTCharges * 0.18);
            
            statement.setDouble(6, charges);
            
            JOptionPane.showMessageDialog(rootPane, "Data Saved");
            
            statement.execute();
        } catch (SQLException ex) {
            Logger.getLogger(NewJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void report(){
                String sql = "SELECT m.profession_type_name, "
                           + "SUM(d.no_of_professionals) AS total_professionals, "
                           + "SUM(d.charges) AS total_charges "
                           + "FROM mst_professional_type m "
                           + "INNER JOIN tbl_deployment d ON m.profession_type_id = d.profession_type_id "
                           + "GROUP BY m.profession_type_name";
        
        DefaultTableModel model = new DefaultTableModel(new Object[]{"Sr No", "Profession Type Name", "Total Professional Deployed", "Total Charges Collected"},0);
        
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery();
            int i = 1;
            while(result.next()){
                model.addRow(new Object[]{
                i++,
                result.getString("profession_type_name"),
                result.getInt("total_professionals"),
                result.getDouble("total_charges")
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
