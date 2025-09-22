
import java.awt.BorderLayout;
import java.awt.Color;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

//SQL Java Import
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author Musca
 */
public class Homepage extends javax.swing.JFrame {
    Connection con;
    PreparedStatement pst;
    /**
     * Creates new form Main
     */
    private String loggedInUsername;

    public Homepage(String loggedInUsername) {
        initComponents();
        String dbName = "record_management_system";
        String url = "jdbc:mysql://localhost:3306/" + dbName;
        String user = "root";
        String password = "";
        
        
        try {
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException ex) {
            Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        this.loggedInUsername = loggedInUsername;
        jWelcomeLbl.setText("Welcome, " + loggedInUsername + "");
        showPieChart();
        showData();
        countBeneficiaryStatistics();
        disabledField();    
            
            
            
    }
    
    public void disabledField(){
            txtFirstName.setEditable(false);
            txtLastName.setEditable(false);
            txtAge.setEditable(false);
            cmbBatch.setEnabled(false);
            cmbBarangay.setEnabled(false);
            cmbGender.setEnabled(false);
            txtGuardian.setEditable(false);
            txtPhone.setEditable(false);
            jCalendar.setEnabled(false);
            clearBtn.setEnabled(false);
    }
    public void enabledField(){
            txtFirstName.setEditable(true);
            txtLastName.setEditable(true);
            txtAge.setEditable(true);
            cmbBatch.setEnabled(true);
            cmbBarangay.setEnabled(true);
            cmbGender.setEnabled(true);
            txtGuardian.setEditable(true);
            txtPhone.setEditable(true);
            jCalendar.setEnabled(true);
            clearBtn.setEnabled(true);
    }
    public void emptyFields(){
        txtBID.setText(null);
        txtFirstName.setText(null);
        txtLastName.setText(null);
        txtAge.setText(null);
        cmbBatch.setSelectedIndex(0);
        cmbBarangay.setSelectedIndex(0);
        cmbGender.setSelectedIndex(0);
        txtGuardian.setText(null);
        txtPhone.setText(null);
        jCalendar.setDate(null);
    }
        
    
    
    public void showPieChart() {
    try {
        // Create dataset
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        
        // Query to get counts of beneficiaries by batch
        String countByBatchQuery = "SELECT batch, COUNT(*) FROM beneficiary_table GROUP BY batch";
        PreparedStatement pst = con.prepareStatement(countByBatchQuery);
        ResultSet rs = pst.executeQuery();
        
        // Populate dataset with counts
        while (rs.next()) {
            String batch = "Batch " + rs.getString(1);
            int count = rs.getInt(2);
            pieDataset.setValue(batch, count);
        }
        
        // Create pie chart
        JFreeChart pieChart = ChartFactory.createPieChart("Beneficiaries Batches", pieDataset, true, true, false);
        PiePlot piePlot = (PiePlot) pieChart.getPlot();
        
        // Set colors for each batch (optional)
        // You can set colors as per your preference
        // piePlot.setSectionPaint("Batch 1", Color.RED);
        // piePlot.setSectionPaint("Batch 2", Color.BLUE);
        // piePlot.setSectionPaint("Batch 3", Color.GREEN);
        // ... and so on
        
        // Create chartPanel to display chart
        ChartPanel pieChartPanel = new ChartPanel(pieChart);
        panelPieChart.removeAll();
        panelPieChart.add(pieChartPanel, BorderLayout.CENTER);
        panelPieChart.validate();
        
        // Close ResultSet and PreparedStatement
        rs.close();
        pst.close();
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    
    public void showData(){
        String sql = "SELECT * FROM beneficiary_table ORDER BY ID DESC";
        
        try {
           pst = con.prepareStatement(sql);
           ResultSet rs = pst.executeQuery(); 
           DefaultTableModel model = (DefaultTableModel) JBeneficiaryTable.getModel();
           model.setRowCount(0);
        
            while(rs.next()){
                model.addRow(new String[]{
                rs.getString(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getString(6),
                rs.getString(7),
                rs.getString(8),
                rs.getString(9),
                rs.getString(10)
                });
            }
        } catch (SQLException ex) {
                Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public void showData2(){
        String sql = "SELECT * FROM beneficiary_table ORDER BY ID DESC";
        
        try {
           pst = con.prepareStatement(sql);
           ResultSet rs = pst.executeQuery(); 
           DefaultTableModel model = (DefaultTableModel) JBeneficiaryTable2.getModel();
           model.setRowCount(0);
        
            while(rs.next()){
                model.addRow(new String[]{
                rs.getString(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getString(6),
                rs.getString(7),
                rs.getString(8),
                rs.getString(9),
                rs.getString(10)
                });
            }
        } catch (SQLException ex) {
                Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
public void countBeneficiaryStatistics() {
    try {
        // Count males
        String countMalesQuery = "SELECT COUNT(*) FROM beneficiary_table WHERE gender = 'male'";
        PreparedStatement pstMales = con.prepareStatement(countMalesQuery);
        ResultSet rsMales = pstMales.executeQuery();
        rsMales.next();
        int maleCount = rsMales.getInt(1);
        rsMales.close();
        pstMales.close();
        
        // Count females
        String countFemalesQuery = "SELECT COUNT(*) FROM beneficiary_table WHERE gender = 'female'";
        PreparedStatement pstFemales = con.prepareStatement(countFemalesQuery);
        ResultSet rsFemales = pstFemales.executeQuery();
        rsFemales.next();
        int femaleCount = rsFemales.getInt(1);
        rsFemales.close();
        pstFemales.close();
        
        // Count total beneficiaries
        String countTotalQuery = "SELECT COUNT(*) FROM beneficiary_table";
        PreparedStatement pstTotal = con.prepareStatement(countTotalQuery);
        ResultSet rsTotal = pstTotal.executeQuery();
        rsTotal.next();
        int totalCount = rsTotal.getInt(1);
        rsTotal.close();
        pstTotal.close();
        
        // Display counts in the labels
        lblNumMale.setText(Integer.toString(maleCount));
        lblNumFemale.setText(Integer.toString(femaleCount));
        lblNumBeneficiaries.setText(Integer.toString(totalCount));
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jWelcomeLbl = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        jLabel6 = new javax.swing.JLabel();
        btnLogout = new javax.swing.JLabel();
        homeBtn = new rojerusan.RSMaterialButtonRectangle();
        dashboardBtn = new rojerusan.RSMaterialButtonRectangle();
        manageBeneBtn = new rojerusan.RSMaterialButtonRectangle();
        menuTabbedPane = new javax.swing.JTabbedPane();
        homePanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblNumBeneficiaries = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        JBeneficiaryTable = new rojeru_san.complementos.RSTableMetro();
        panelPieChart = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblNumMale = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        lblNumFemale = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txtSearch = new app.bolivia.swing.JCTextField();
        sortBox = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        searchBtn = new javax.swing.JButton();
        background2 = new javax.swing.JLabel();
        background1 = new javax.swing.JLabel();
        aboutPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        background3 = new javax.swing.JLabel();
        background4 = new javax.swing.JLabel();
        managePanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        JBeneficiaryTable2 = new rojeru_san.complementos.RSTableMetro();
        jPanel9 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        lablelID = new javax.swing.JLabel();
        txtBID = new javax.swing.JTextField();
        txtFirstName = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtLastName = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        txtAge = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        txtGuardian = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        cmbGender = new javax.swing.JComboBox<>();
        cmbBatch = new javax.swing.JComboBox<>();
        cmbBarangay = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        txtSearch2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jCalendar = new com.toedter.calendar.JDateChooser();
        addBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 84, 84));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jWelcomeLbl.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        jWelcomeLbl.setForeground(new java.awt.Color(255, 255, 255));
        jWelcomeLbl.setText("Welcome, Admin");
        jPanel2.add(jWelcomeLbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 20, 177, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/logo.png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 70));

        kGradientPanel1.setkBorderRadius(0);
        kGradientPanel1.setkEndColor(new java.awt.Color(227, 78, 78));
        kGradientPanel1.setkGradientFocus(90);
        kGradientPanel1.setkStartColor(new java.awt.Color(227, 78, 78));

        jLabel6.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("VERSION 1.1");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });

        btnLogout.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnLogout.setText("Logout");
        btnLogout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLogoutMouseClicked(evt);
            }
        });

        homeBtn.setBackground(new java.awt.Color(227, 78, 78));
        homeBtn.setBorder(null);
        homeBtn.setText("HOME");
        homeBtn.setBorderPainted(false);
        homeBtn.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        homeBtn.setMargin(new java.awt.Insets(5, 5, 5, 5));
        homeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeBtnActionPerformed(evt);
            }
        });

        dashboardBtn.setBackground(new java.awt.Color(227, 78, 78));
        dashboardBtn.setBorder(null);
        dashboardBtn.setText("About");
        dashboardBtn.setBorderPainted(false);
        dashboardBtn.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        dashboardBtn.setMargin(new java.awt.Insets(5, 5, 5, 5));
        dashboardBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardBtnActionPerformed(evt);
            }
        });

        manageBeneBtn.setBackground(new java.awt.Color(227, 78, 78));
        manageBeneBtn.setBorder(null);
        manageBeneBtn.setText("Manage Beneficiaries");
        manageBeneBtn.setBorderPainted(false);
        manageBeneBtn.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        manageBeneBtn.setMargin(new java.awt.Insets(5, 5, 5, 5));
        manageBeneBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageBeneBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout kGradientPanel1Layout = new javax.swing.GroupLayout(kGradientPanel1);
        kGradientPanel1.setLayout(kGradientPanel1Layout);
        kGradientPanel1Layout.setHorizontalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(dashboardBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE)
                            .addComponent(manageBeneBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(11, Short.MAX_VALUE))
        );
        kGradientPanel1Layout.setVerticalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(manageBeneBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 404, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addContainerGap())
        );

        jPanel1.add(kGradientPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 240, 680));

        homePanel.setBackground(new java.awt.Color(255, 255, 255));
        homePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBorder(javax.swing.BorderFactory.createMatteBorder(10, 0, 0, 0, new java.awt.Color(227, 78, 78)));

        lblNumBeneficiaries.setFont(new java.awt.Font("Poppins", 0, 24)); // NOI18N
        lblNumBeneficiaries.setForeground(new java.awt.Color(102, 102, 102));
        lblNumBeneficiaries.setText("10");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(lblNumBeneficiaries, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNumBeneficiaries, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        homePanel.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, -1, -1));

        jLabel1.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel1.setText("No. of Beneficiaries");
        homePanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 130, -1));

        jScrollPane1.setBorder(null);

        JBeneficiaryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Oliver", "Musca", "20", "Male", "1", "Poblacion", "Unknown", "09994318519", null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "First Name", "Last Name", "Age", "Gender", "Batch", "Barangay", "Guardian", "Phone", "Birthdate"
            }
        ));
        JBeneficiaryTable.setColorBackgoundHead(new java.awt.Color(255, 172, 167));
        JBeneficiaryTable.setColorBordeFilas(new java.awt.Color(203, 203, 203));
        JBeneficiaryTable.setColorBordeHead(new java.awt.Color(203, 203, 203));
        JBeneficiaryTable.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        JBeneficiaryTable.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable.setColorForegroundHead(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable.setColorSelBackgound(new java.awt.Color(255, 121, 96));
        JBeneficiaryTable.setColorSelForeground(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable.setFuenteFilas(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        JBeneficiaryTable.setFuenteFilasSelect(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        JBeneficiaryTable.setFuenteHead(new java.awt.Font("Poppins", 1, 12)); // NOI18N
        JBeneficiaryTable.setRowHeight(30);
        JBeneficiaryTable.setShowGrid(false);
        jScrollPane1.setViewportView(JBeneficiaryTable);

        homePanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 316, 1100, 310));

        panelPieChart.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        panelPieChart.setLayout(new java.awt.BorderLayout());
        homePanel.add(panelPieChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(631, 26, 480, 226));

        jPanel4.setBorder(javax.swing.BorderFactory.createMatteBorder(10, 0, 0, 0, new java.awt.Color(227, 78, 78)));

        lblNumMale.setFont(new java.awt.Font("Poppins", 0, 24)); // NOI18N
        lblNumMale.setForeground(new java.awt.Color(102, 102, 102));
        lblNumMale.setText("10");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addComponent(lblNumMale, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNumMale, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        homePanel.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, -1, 90));

        jLabel11.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel11.setText("No. of Male ");
        homePanel.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 80, 130, -1));

        jLabel12.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        jLabel12.setText("No. of Female ");
        homePanel.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 80, 130, -1));

        jPanel5.setBorder(javax.swing.BorderFactory.createMatteBorder(10, 0, 0, 0, new java.awt.Color(227, 78, 78)));

        lblNumFemale.setFont(new java.awt.Font("Poppins", 0, 24)); // NOI18N
        lblNumFemale.setForeground(new java.awt.Color(102, 102, 102));
        lblNumFemale.setText("10");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addComponent(lblNumFemale, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNumFemale, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        homePanel.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 100, -1, 90));

        jLabel15.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel15.setText("HOME PAGE");
        homePanel.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        txtSearch.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        txtSearch.setPlaceholder("Search");
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtSearchKeyPressed(evt);
            }
        });
        homePanel.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, -1, -1));

        sortBox.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        sortBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Default", "ID", "First Name", "Last Name" }));
        sortBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortBoxActionPerformed(evt);
            }
        });
        homePanel.add(sortBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(978, 280, 150, -1));

        jLabel16.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        jLabel16.setText("Sort By:");
        homePanel.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 280, -1, 30));

        searchBtn.setBackground(new java.awt.Color(227, 78, 78));
        searchBtn.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        searchBtn.setForeground(new java.awt.Color(255, 255, 255));
        searchBtn.setText("Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });
        homePanel.add(searchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 270, 80, 30));

        background2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/game-icons_self-love (3).png"))); // NOI18N
        homePanel.add(background2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, -90, -1, -1));

        background1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Group 93.png"))); // NOI18N
        homePanel.add(background1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, -1, -1));

        menuTabbedPane.addTab("tab1", homePanel);

        aboutPanel.setBackground(new java.awt.Color(255, 255, 255));
        aboutPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/about3.png"))); // NOI18N
        aboutPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 60, 1150, -1));

        background3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/game-icons_self-love (3).png"))); // NOI18N
        aboutPanel.add(background3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 30, -1, 620));

        background4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/Group 93.png"))); // NOI18N
        aboutPanel.add(background4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, -1, -1));

        menuTabbedPane.addTab("tab1", aboutPanel);

        managePanel.setBackground(new java.awt.Color(255, 255, 255));
        managePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane3.setBorder(null);

        JBeneficiaryTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Oliver", "Musca", "20", "Male", "1", "Poblacion", "Unknown", "09994318519", null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "First Name", "Last Name", "Age", "Gender", "Batch", "Barangay", "Guardian", "Phone", "Birthdate"
            }
        ));
        JBeneficiaryTable2.setColorBackgoundHead(new java.awt.Color(255, 172, 167));
        JBeneficiaryTable2.setColorBordeFilas(new java.awt.Color(203, 203, 203));
        JBeneficiaryTable2.setColorBordeHead(new java.awt.Color(203, 203, 203));
        JBeneficiaryTable2.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        JBeneficiaryTable2.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable2.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable2.setColorForegroundHead(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable2.setColorSelBackgound(new java.awt.Color(255, 121, 96));
        JBeneficiaryTable2.setColorSelForeground(new java.awt.Color(0, 0, 0));
        JBeneficiaryTable2.setFuenteFilas(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        JBeneficiaryTable2.setFuenteFilasSelect(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        JBeneficiaryTable2.setFuenteHead(new java.awt.Font("Poppins", 1, 12)); // NOI18N
        JBeneficiaryTable2.setRowHeight(30);
        JBeneficiaryTable2.setShowGrid(false);
        JBeneficiaryTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JBeneficiaryTable2MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(JBeneficiaryTable2);

        managePanel.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 340, 1075, 290));

        jPanel9.setBackground(new java.awt.Color(255, 172, 167));

        jLabel29.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel29.setText("Manage Beneficiaries");

        lablelID.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        lablelID.setText("ID");

        txtBID.setEditable(false);
        txtBID.setBackground(new java.awt.Color(255, 172, 167));
        txtBID.setFont(new java.awt.Font("Poppins Light", 1, 12)); // NOI18N
        txtBID.setBorder(null);

        txtFirstName.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        txtFirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFirstNameActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel9.setText("First Name");

        txtLastName.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N

        jLabel24.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel24.setText("Last Name");

        jLabel25.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel25.setText("Age");

        txtAge.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N

        jLabel26.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel26.setText("Gender");

        jLabel27.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel27.setText("Batch");

        jLabel28.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel28.setText("Barangay");

        jLabel30.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel30.setText("Guardian");

        txtGuardian.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N

        jLabel31.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel31.setText("Phone");

        txtPhone.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        txtPhone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPhoneActionPerformed(evt);
            }
        });
        txtPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPhoneKeyTyped(evt);
            }
        });

        cmbGender.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        cmbGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        cmbGender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbGenderActionPerformed(evt);
            }
        });

        cmbBatch.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        cmbBatch.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7" }));

        cmbBarangay.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        cmbBarangay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Balogo", "Linao", "Pagsangahan", "Pangulo", "Poblacion", "San Roque", "Talisay" }));
        cmbBarangay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbBarangayActionPerformed(evt);
            }
        });

        jLabel32.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel32.setText("Birthdate");

        jLabel33.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        jLabel33.setText("Search Name");

        txtSearch2.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        txtSearch2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearch2ActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(227, 78, 78));
        jButton1.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Search");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jCalendar.setDateFormatString("MM/dd/yyyy");
        jCalendar.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel29)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lablelID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel25, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel33, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtBID, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAge, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(66, 66, 66)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel30, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtSearch2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtGuardian, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbBarangay, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbBatch, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(59, 59, 59)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jCalendar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jButton1))))
                .addContainerGap(338, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel29)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33)
                    .addComponent(txtSearch2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lablelID)
                    .addComponent(txtBID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel31)
                    .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel9)
                        .addComponent(txtFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel27)
                        .addComponent(cmbBatch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel32))
                    .addComponent(jCalendar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28)
                    .addComponent(cmbBarangay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(txtAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGuardian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30))
                .addContainerGap())
        );

        managePanel.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 1130, -1));

        addBtn.setBackground(new java.awt.Color(227, 78, 78));
        addBtn.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        addBtn.setForeground(new java.awt.Color(255, 255, 255));
        addBtn.setText("Add");
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });
        managePanel.add(addBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 80, 34));

        updateBtn.setBackground(new java.awt.Color(227, 78, 78));
        updateBtn.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        updateBtn.setForeground(new java.awt.Color(255, 255, 255));
        updateBtn.setText("Edit");
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });
        managePanel.add(updateBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, 80, 34));

        deleteBtn.setBackground(new java.awt.Color(227, 78, 78));
        deleteBtn.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        deleteBtn.setForeground(new java.awt.Color(255, 255, 255));
        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });
        managePanel.add(deleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 280, 80, 34));

        clearBtn.setBackground(new java.awt.Color(227, 78, 78));
        clearBtn.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        clearBtn.setForeground(new java.awt.Color(255, 255, 255));
        clearBtn.setText("Clear");
        clearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBtnActionPerformed(evt);
            }
        });
        managePanel.add(clearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 280, 80, 34));

        menuTabbedPane.addTab("tab1", managePanel);

        jPanel1.add(menuTabbedPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 20, 1150, 720));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel6MouseClicked

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnLogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseClicked
        // TODO add your handling code here:
        
        
        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
    
    // Check user's choice
        if (option == JOptionPane.YES_OPTION) {
        // If user chooses 'Yes', proceed with logout
        Login login = new Login();
    // Show the homepage
        login.setVisible(true);
    // Close the current login window (assuming this is a JFrame)
        this.dispose();
    }
        
    }//GEN-LAST:event_btnLogoutMouseClicked

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        // TODO add your handling code here:
        menuTabbedPane.setSelectedIndex(0);
        showPieChart();
        showData();
        countBeneficiaryStatistics();
    }//GEN-LAST:event_homeBtnActionPerformed

    private void manageBeneBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageBeneBtnActionPerformed
        // TODO add your handling code here:
        menuTabbedPane.setSelectedIndex(2);
        showData2();
    }//GEN-LAST:event_manageBeneBtnActionPerformed

    private void dashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardBtnActionPerformed
        // TODO add your handling code here:
        menuTabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_dashboardBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        // TODO add your handling code here:
        String searchTerm = txtSearch.getText(); // Get the search term from the text field

    String sql = "SELECT * FROM beneficiary_table WHERE " +
                 "CONCAT(FirstName, ' ', LastName, ' ', " +
                 "Age, ' ', Gender, ' ', Batch, ' ', " +
                 "Barangay, ' ', Guardian, ' ', PhoneNumber) " +
                 "LIKE ?";
    
    try {
        pst = con.prepareStatement(sql);
        pst.setString(1, "%" + searchTerm + "%");

        ResultSet rs = pst.executeQuery(); 
        DefaultTableModel model = (DefaultTableModel) JBeneficiaryTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            // Extract relevant columns (adjust the index as needed)
            Object[] rowData = new Object[]{
                rs.getString(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getString(6),
                rs.getString(7),
                rs.getString(8),
                rs.getString(9)
            };
            model.addRow(rowData);
        }
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
    }//GEN-LAST:event_searchBtnActionPerformed

    private void sortBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortBoxActionPerformed
        // TODO add your handling code here:
        String selectedSortOption = (String) sortBox.getSelectedItem(); // Get the selected sort option

    String sql = "SELECT * FROM beneficiary_table ORDER BY ";
    
    switch (selectedSortOption) {
        case "Default":
            sql += "ID DESC";
            break;
        case "ID":
            sql += "ID";
            break;
        case "First Name":
            sql += "FirstName";
            break;
        case "Last Name":
            sql += "LastName";
            break;
        default:
            // Default sorting by ID if no valid option is selected
            sql += "ID";
            break;
    }
    
    try {
        pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery(); 
        DefaultTableModel model = (DefaultTableModel) JBeneficiaryTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            // Extract relevant columns (adjust the index as needed)
            Object[] rowData = new Object[]{
                rs.getString(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getString(6),
                rs.getString(7),
                rs.getString(8),
                rs.getString(9),
                rs.getString(10)
            };
            model.addRow(rowData);
        }
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
    }//GEN-LAST:event_sortBoxActionPerformed

    private void txtSearchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchKeyPressed

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        String addButton = addBtn.getText();
            
        if(addButton.equals("Add")){
            addBtn.setText("Save");
            addBtn.setBackground(Color.green);
            addBtn.setForeground(Color.BLACK);
            enabledField();
            emptyFields();
            updateBtn.setEnabled(false);
            deleteBtn.setEnabled(false);
            
            
        } else if (addButton.equals("Save")){
        
            String firstName = txtFirstName.getText();
            String lastName = txtLastName.getText();
            String age = txtAge.getText();
            String gender = cmbGender.getSelectedItem().toString();
            String batch = cmbBatch.getSelectedItem().toString();
            String barangay = cmbBarangay.getSelectedItem().toString();
            String guardian = txtGuardian.getText();
            String phone = txtPhone.getText();
            Date birthdate = jCalendar.getDate();

        // Check if any field is empty
        if(firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || gender.isEmpty() || batch.isEmpty() || barangay.isEmpty() || guardian.isEmpty() || phone.isEmpty() || birthdate== null) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields");

            return; // Exit the method if any field is empty
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
        String date = dateFormat.format(birthdate);

        try {
            // Check if the same name and last name exist
            pst = con.prepareStatement("SELECT * FROM beneficiary_table WHERE FirstName=? AND LastName=?");
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Duplicate name and last name found");
                return; // Exit the method if duplicate found
            }

            // Insert the record if no duplicate and all fields are filled
            pst = con.prepareStatement("INSERT INTO beneficiary_table (FirstName, LastName, Age, Gender, Batch, Barangay, Guardian, PhoneNumber, Birthdate) VALUES (?, ? ,?, ?, ?, ?, ?, ?, ?)");
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, age);
            pst.setString(4, gender);
            pst.setString(5, batch);
            pst.setString(6, barangay);
            pst.setString(7, guardian);
            pst.setString(8, phone);
            pst.setString(9, date);

            int k = pst.executeUpdate();

            if (k == 1){
                JOptionPane.showMessageDialog(this, "Record Added Successfully");
                txtBID.setText(null);
                txtFirstName.setText(null);
                txtLastName.setText(null);
                txtAge.setText(null);
                cmbBatch.setSelectedIndex(0);
                cmbBarangay.setSelectedIndex(0);
                cmbGender.setSelectedIndex(0);
                txtGuardian.setText(null);
                txtPhone.setText(null);
                jCalendar.setDate(null);
                addBtn.setText("Add");
                addBtn.setBackground(new Color(227, 78, 78));
                addBtn.setForeground(Color.white);
                disabledField();
                updateBtn.setEnabled(true);
                deleteBtn.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add record");
            }
            showData2();
        } catch (SQLException ex) {
            Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }

            }
    }//GEN-LAST:event_addBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
        
        String updateButton = updateBtn.getText();
        if(updateButton.equals("Edit")){
            updateBtn.setText("Update");
            updateBtn.setBackground(Color.green);
            updateBtn.setForeground(Color.BLACK);
            enabledField();
            addBtn.setEnabled(false);
            deleteBtn.setEnabled(false);
            
        } else if(updateButton.equals("Update")){
            String id = txtBID.getText(); // Assuming you have a text field for entering ID
            String firstName = txtFirstName.getText();
            String lastName = txtLastName.getText();
            String age = txtAge.getText();
            String gender = cmbGender.getSelectedItem().toString();
            String batch = cmbBatch.getSelectedItem().toString();
            String barangay = cmbBarangay.getSelectedItem().toString();
            String guardian = txtGuardian.getText();
            String phone = txtPhone.getText();
            Date birthdate = jCalendar.getDate();
   
    // Check if any field is empty
        if(id.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || gender.isEmpty() || batch.isEmpty() || barangay.isEmpty() || guardian.isEmpty() || phone.isEmpty() || birthdate == null) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields");
            return; // Exit the method if any field is empty
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
        String date = dateFormat.format(birthdate);

        try {
            pst = con.prepareStatement("SELECT * FROM beneficiary_table WHERE FirstName=? AND LastName=? AND id<>?");
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Duplicate name and last name found");
                return; // Exit the method if duplicate found
            }

            // Update the record based on ID
            pst = con.prepareStatement("UPDATE beneficiary_table SET FirstName=?, LastName=?, Age=?, Gender=?, Batch=?, Barangay=?, Guardian=?, PhoneNumber=?, Birthdate=? WHERE id=?");
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, age);
            pst.setString(4, gender);
            pst.setString(5, batch);
            pst.setString(6, barangay);
            pst.setString(7, guardian);
            pst.setString(8, phone);
            pst.setString(9, date);
            pst.setString(10, id);

            int k = pst.executeUpdate();

            if (k == 1){
                JOptionPane.showMessageDialog(this, "Record Updated Successfully");
                // Clear fields if needed
                txtBID.setText(null);
                txtFirstName.setText(null);
                txtLastName.setText(null);
                txtAge.setText(null);
                cmbBatch.setSelectedIndex(0);
                cmbBarangay.setSelectedIndex(0);
                cmbGender.setSelectedIndex(0);
                txtGuardian.setText(null);
                txtPhone.setText(null);
                jCalendar.setDate(null);
                updateBtn.setText("Edit");
                updateBtn.setBackground(new Color(227, 78, 78));
                updateBtn.setForeground(Color.white);
                disabledField();
                addBtn.setEnabled(true);
                deleteBtn.setEnabled(true);
                
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update record");
            }
            showData2();
        } catch (SQLException ex) {
            Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }

            }
        
        
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        // Get the ID of the record to be deleted
    String id = txtBID.getText(); // Assuming you have a text field for entering ID
    
    
    
    // Check user's choice
    if(id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a Beneficiary");
        return;
       
         // Exit the method if ID is empty
    } else {
        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to Delete?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);
         if (option == JOptionPane.YES_OPTION) {
            
   
    try {
        // Delete the record based on ID
        pst = con.prepareStatement("DELETE FROM beneficiary_table WHERE id=?");
        pst.setString(1, id);
        
        int k = pst.executeUpdate();
        
        if (k == 1){
            JOptionPane.showMessageDialog(this, "Record Deleted Successfully");
            // Clear fields if needed
            txtBID.setText(null);
            txtFirstName.setText(null);
            txtLastName.setText(null);
            txtAge.setText(null);
            cmbBatch.setSelectedIndex(0);
            cmbBarangay.setSelectedIndex(0);
            cmbGender.setSelectedIndex(0);
            txtGuardian.setText(null);
            txtPhone.setText(null);
            jCalendar.setDate(null);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete record");
        }
        showData2();
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
        
    }
    
    }
    
    
    // Check if ID is empty
    
        
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        txtBID.setText(null);
        txtFirstName.setText(null);
        txtLastName.setText(null);
        txtAge.setText(null);
        cmbBatch.setSelectedIndex(0);
        cmbBarangay.setSelectedIndex(0);
        cmbGender.setSelectedIndex(0);
        txtGuardian.setText(null);
        txtPhone.setText(null);
        jCalendar.setDate(null);
    }//GEN-LAST:event_clearBtnActionPerformed

    private void txtFirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFirstNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFirstNameActionPerformed

    private void JBeneficiaryTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JBeneficiaryTable2MouseClicked
        // TODO add your handling code here:
        int row = JBeneficiaryTable2.getSelectedRow();
    
    // Assuming you have columns in your JTable as follows:
    // 0: FirstName, 1: LastName, 2: Age, 3: Gender, 4: Batch, 5: Barangay, 6: Guardian, 7: PhoneNumber
    String id = JBeneficiaryTable2.getValueAt(row, 0).toString();
    String firstName = JBeneficiaryTable2.getValueAt(row, 1).toString();
    String lastName = JBeneficiaryTable2.getValueAt(row, 2).toString();
    String age = JBeneficiaryTable2.getValueAt(row, 3).toString();
    String gender = JBeneficiaryTable2.getValueAt(row, 4).toString();
    String batch = JBeneficiaryTable2.getValueAt(row, 5).toString();
    String barangay = JBeneficiaryTable2.getValueAt(row, 6).toString();
    String guardian = JBeneficiaryTable2.getValueAt(row, 7).toString();
    String phone = JBeneficiaryTable2.getValueAt(row, 8).toString();
    String birthdate = JBeneficiaryTable2.getValueAt(row, 9).toString();
    
    // Display values in respective text fields
    txtBID.setText(id);
    txtFirstName.setText(firstName);
    txtLastName.setText(lastName);
    txtAge.setText(age);
    // Set selected item for combo boxes
    cmbGender.setSelectedItem(gender);
    cmbBatch.setSelectedItem(batch);
    cmbBarangay.setSelectedItem(barangay);
    txtGuardian.setText(guardian);
    txtPhone.setText(phone);
    
    try {
        Date date = new SimpleDateFormat("MM-dd-yyyy").parse(birthdate);
        jCalendar.setDate(date);
    } catch (ParseException ex) {
    }
    }//GEN-LAST:event_JBeneficiaryTable2MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String searchTerm = txtSearch2.getText(); // Get the search term from the text field

    String sql = "SELECT * FROM beneficiary_table WHERE " +
                 "CONCAT(FirstName, ' ', LastName, ' ', " +
                 "Age, ' ', Gender, ' ', Batch, ' ', " +
                 "Barangay, ' ', Guardian, ' ', PhoneNumber) " +
                 "LIKE ?";
    
    try {
        pst = con.prepareStatement(sql);
        pst.setString(1, "%" + searchTerm + "%");

        ResultSet rs = pst.executeQuery(); 
        DefaultTableModel model = (DefaultTableModel) JBeneficiaryTable2.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            // Extract relevant columns (adjust the index as needed)
            Object[] rowData = new Object[]{
                rs.getString(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getString(6),
                rs.getString(7),
                rs.getString(8),
                rs.getString(9),
                rs.getString(10)
            };
            model.addRow(rowData);
        }
    } catch (SQLException ex) {
        Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void cmbBarangayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbBarangayActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbBarangayActionPerformed

    private void txtPhoneKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPhoneKeyTyped
        // TODO add your handling code here:
        char o = evt.getKeyChar();
        if(!Character.isDigit(o)){
            evt.consume();
        }
    }//GEN-LAST:event_txtPhoneKeyTyped

    private void txtPhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPhoneActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_txtPhoneActionPerformed

    private void cmbGenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbGenderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbGenderActionPerformed

    private void txtSearch2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearch2ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_txtSearch2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        String loggedInUsername = ""; // Initialize or retrieve the logged-in username

    /* Set the Nimbus look and feel */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(Homepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    /* Create and display the form */
    final String finalLoggedInUsername = loggedInUsername; // Create final variable for use inside inner class

    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Homepage(finalLoggedInUsername).setVisible(true); // Pass loggedInUsername to Homepage constructor
        }
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private rojeru_san.complementos.RSTableMetro JBeneficiaryTable;
    private rojeru_san.complementos.RSTableMetro JBeneficiaryTable2;
    private javax.swing.JPanel aboutPanel;
    private javax.swing.JButton addBtn;
    private javax.swing.JLabel background1;
    private javax.swing.JLabel background2;
    private javax.swing.JLabel background3;
    private javax.swing.JLabel background4;
    private javax.swing.JLabel btnLogout;
    private javax.swing.JButton clearBtn;
    private javax.swing.JComboBox<String> cmbBarangay;
    private javax.swing.JComboBox<String> cmbBatch;
    private javax.swing.JComboBox<String> cmbGender;
    private rojerusan.RSMaterialButtonRectangle dashboardBtn;
    private javax.swing.JButton deleteBtn;
    private rojerusan.RSMaterialButtonRectangle homeBtn;
    private javax.swing.JPanel homePanel;
    private javax.swing.JButton jButton1;
    private com.toedter.calendar.JDateChooser jCalendar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel jWelcomeLbl;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private javax.swing.JLabel lablelID;
    private javax.swing.JLabel lblNumBeneficiaries;
    private javax.swing.JLabel lblNumFemale;
    private javax.swing.JLabel lblNumMale;
    private rojerusan.RSMaterialButtonRectangle manageBeneBtn;
    private javax.swing.JPanel managePanel;
    private javax.swing.JTabbedPane menuTabbedPane;
    private javax.swing.JPanel panelPieChart;
    private javax.swing.JButton searchBtn;
    private javax.swing.JComboBox<String> sortBox;
    private javax.swing.JTextField txtAge;
    private javax.swing.JTextField txtBID;
    private javax.swing.JTextField txtFirstName;
    private javax.swing.JTextField txtGuardian;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtPhone;
    private app.bolivia.swing.JCTextField txtSearch;
    private javax.swing.JTextField txtSearch2;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables
}
