/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package lk.dark.filmdark.gui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.DriverManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.File;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.Component;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.table.TableModel;
import lk.dark.filmdark.connection.MYSQL;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;



/**
 *
 * @author MSI
 */
public class AddItem extends javax.swing.JFrame {

    private File selectedImage;
    private HomeScreen homeScreen;

    public AddItem() {
        initComponents();
        this.homeScreen = homeScreen;
        loadTableData();
       

    }
    
  

    

    private void loadTableData() {
        Connection c = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/filmdark", "root", "Pavi2003");
            String selectQuery = "SELECT * FROM movies";
            preparedStatement = c.prepareStatement(selectQuery);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Object[] row = {
                    resultSet.getString("name"),
                    resultSet.getString("time_size"),
                    resultSet.getString("movie_type"),
                    resultSet.getString("day_sow"),
                    resultSet.getDouble("price"),
                    resultSet.getString("description"),
                    resultSet.getString("image")
                };
                model.addRow(row);
            }

            jTable1.getColumnModel().getColumn(6).setCellRenderer(new ImageCellRenderer());
            jTable1.getColumnModel().getColumn(6).setPreferredWidth(100);
            jTable1.setRowHeight(60);

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (c != null) {
                    c.close();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error closing resources: " + e.getMessage());
            }
        }
    }

    private String determineTabName(String movieType) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class TLabel {

        private static void setIcon(FlatSVGIcon flatSVGIcon) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        public TLabel() {
        }
    }

    private static class ImageCellRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            if (value != null && !value.toString().isEmpty()) {
                File imageFile = new File(value.toString());
                if (imageFile.exists()) {
                    ImageIcon imageIcon = new ImageIcon(imageFile.getAbsolutePath());
                    Image scaledImage = imageIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaledImage));
                    label.setText("");
                } else {
                    label.setIcon(null);
                    label.setText("Image not found");
                }
            } else {
                label.setIcon(null);
                label.setText("");
            }
            label.setHorizontalAlignment(CENTER);
            return label;
        }
    }

    public void close() {
        WindowEvent closeWindow = new WindowEvent(this, WindowEvent.WINDOW_CLOSING);
        Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(closeWindow);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        imgBtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        textName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        textTimeSize = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        textMovieType = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        textDayShow = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        textPrice = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        uploadBtn = new javax.swing.JButton();
        imgLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        deleteBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        textDescription = new javax.swing.JTextArea();
        jButton5 = new javax.swing.JButton();
        resetBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Add Movie Item");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Add Movie Items");

        imgBtn.setText("Add");
        imgBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                imgBtnActionPerformed(evt);
            }
        });

        jLabel3.setText("Name");

        jLabel4.setText("Time Size");

        textTimeSize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textTimeSizeActionPerformed(evt);
            }
        });

        jLabel5.setText("Movie Type");

        jLabel6.setText("Day Sows");

        jLabel7.setText("Price");

        jLabel8.setText("Description");

        uploadBtn.setBackground(new java.awt.Color(0, 102, 255));
        uploadBtn.setText("UPLOAD");
        uploadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uploadBtnActionPerformed(evt);
            }
        });

        imgLabel.setBackground(new java.awt.Color(204, 255, 255));
        imgLabel.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        imgLabel.setOpaque(true);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Time Size", "Movie Type", "Day Sow", "Price", "Description", "Image"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        deleteBtn.setBackground(new java.awt.Color(255, 51, 0));
        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        editBtn.setBackground(new java.awt.Color(0, 153, 51));
        editBtn.setText("Edit");
        editBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editBtnActionPerformed(evt);
            }
        });

        textDescription.setColumns(20);
        textDescription.setRows(5);
        textDescription.setSelectionColor(new java.awt.Color(204, 204, 204));
        jScrollPane2.setViewportView(textDescription);

        jButton5.setBackground(new java.awt.Color(0, 204, 204));
        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton5.setText("<");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        resetBtn.setText("Reset");
        resetBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetBtnActionPerformed(evt);
            }
        });

        updateBtn.setBackground(new java.awt.Color(153, 0, 153));
        updateBtn.setText("Update");
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/dark/filmdark/img/report.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(uploadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(deleteBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(editBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(updateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(6, 6, 6))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(imgBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(imgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(resetBtn)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(jScrollPane2))
                                .addGap(22, 22, 22))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(textName, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(textTimeSize, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(textMovieType, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(textPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(textDayShow, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 325, Short.MAX_VALUE)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(textName, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textTimeSize, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textMovieType, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textDayShow, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(uploadBtn)
                                        .addGap(39, 39, 39))
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(resetBtn))))
                            .addComponent(jLabel8)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(imgLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(imgBtn)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(deleteBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(editBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(updateBtn))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void textTimeSizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textTimeSizeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textTimeSizeActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        close();
        HomeScreen homescreen = new HomeScreen();
        homescreen.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void uploadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uploadBtnActionPerformed
        if (textName.getText().trim().isEmpty() || textTimeSize.getText().trim().isEmpty()
                || textMovieType.getText().trim().isEmpty() || textDayShow.getText().trim().isEmpty()
                || textPrice.getText().trim().isEmpty() || textDescription.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            Double.parseDouble(textPrice.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price format: " + e.getMessage());
            return;
        }

        Connection c = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/filmdark", "root", "Pavi2003");
            String insertQuery = "INSERT INTO movies (name, time_size, movie_type, day_sow, price, description, image) VALUES (?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = c.prepareStatement(insertQuery);

            preparedStatement.setString(1, textName.getText());
            preparedStatement.setString(2, textTimeSize.getText());
            preparedStatement.setString(3, textMovieType.getText());
            preparedStatement.setString(4, textDayShow.getText());
            preparedStatement.setDouble(5, Double.parseDouble(textPrice.getText()));
            preparedStatement.setString(6, textDescription.getText());
            preparedStatement.setString(7, selectedImage != null ? selectedImage.getAbsolutePath() : "");

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Movie inserted successfully!");
                loadTableData();
                resetBtnActionPerformed(null);
                addMovieToHomeScreen(homeScreen, textName.getText(), textTimeSize.getText(), textMovieType.getText(),
                        textDescription.getText(), textPrice.getText(), selectedImage != null ? selectedImage.getAbsolutePath() : "");
                close();
                homeScreen.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to insert movie.");
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (c != null) {
                    c.close();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error closing resources: " + e.getMessage());
            }
        }
//        try {
//
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/filmdark", "root", "Pavi2003");
//
//            String insertQuery = "INSERT INTO movies (name, time_size, movie_type, day_sow, price, description, image) VALUES (?, ?, ?, ?, ?, ?, ?)";
//
//            PreparedStatement preparedStatement = c.prepareStatement(insertQuery);
//
//            // Set parameter values (example values, replace with actual data)
//            preparedStatement.setString(1, "Inception"); // name
//            preparedStatement.setString(2, "2h 28m"); // time_size
//            preparedStatement.setString(3, "Sci-Fi"); // movie_type
//            preparedStatement.setString(4, "2025-07-21"); // day_sow
//            preparedStatement.setDouble(5, 12.50); // price
//            preparedStatement.setString(6, "A thief with the ability to enter dreams must pull off an impossible heist."); // description
//            preparedStatement.setString(7, "/images/inception.jpg"); // image (path or URL)
//
//            int rowsAffected = preparedStatement.executeUpdate();
//
//            if (rowsAffected > 0) {
//                System.out.println("Movie inserted successfully!");
//            } else {
//                System.out.println("Failed to insert movie.");
//            }
//
//            preparedStatement.close();
//            c.close();
//
//        } catch (ClassNotFoundException e) {
//            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
//        } catch (SQLException e) {
//            System.err.println("SQL Error: " + e.getMessage());
//        }

    }//GEN-LAST:event_uploadBtnActionPerformed

    private void resetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetBtnActionPerformed
        textName.setText("");
        textDayShow.setText("");
        textMovieType.setText("");
        textTimeSize.setText("");
        textDescription.setText("");
        textPrice.setText("");
        imgLabel.setIcon(null);
        imgLabel.setText("");
        selectedImage = null;


    }//GEN-LAST:event_resetBtnActionPerformed

    private void imgBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_imgBtnActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif"));
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedImage = fileChooser.getSelectedFile();
            try {
                ImageIcon imageIcon = new ImageIcon(selectedImage.getAbsolutePath());
                Image scaledImage = imageIcon.getImage().getScaledInstance(imgLabel.getWidth(), imgLabel.getHeight(), Image.SCALE_SMOOTH);
                imgLabel.setIcon(new ImageIcon(scaledImage));
                imgLabel.setText("");
                JOptionPane.showMessageDialog(this, "Image selected: " + selectedImage.getAbsolutePath());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error loading image: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_imgBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a movie to delete.");
            return;
        }

        String name = (String) jTable1.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + name + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection c = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/filmdark", "root", "Pavi2003");
            String deleteQuery = "DELETE FROM movies WHERE name = ?";
            preparedStatement = c.prepareStatement(deleteQuery);
            preparedStatement.setString(1, name);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Movie deleted successfully!");
                loadTableData();
                homeScreen.loadMoviesToHomeScreen(); // Reload all movies on HomeScreen
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete movie.");
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (c != null) {
                    c.close();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error closing resources: " + e.getMessage());
            }
        }

    }//GEN-LAST:event_deleteBtnActionPerformed

    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a movie to edit.");
            return;
        }

        textName.setText((String) jTable1.getValueAt(selectedRow, 0));
        textTimeSize.setText((String) jTable1.getValueAt(selectedRow, 1));
        textMovieType.setText((String) jTable1.getValueAt(selectedRow, 2));
        textDayShow.setText((String) jTable1.getValueAt(selectedRow, 3));
        textPrice.setText(String.valueOf(jTable1.getValueAt(selectedRow, 4)));
        textDescription.setText((String) jTable1.getValueAt(selectedRow, 5));
        String imagePath = (String) jTable1.getValueAt(selectedRow, 6);

        if (imagePath != null && !imagePath.isEmpty()) {
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                selectedImage = imageFile;
                ImageIcon imageIcon = new ImageIcon(imagePath);
                Image scaledImage = imageIcon.getImage().getScaledInstance(imgLabel.getWidth(), imgLabel.getHeight(), Image.SCALE_SMOOTH);
                imgLabel.setIcon(new ImageIcon(scaledImage));
                imgLabel.setText("");
            } else {
                imgLabel.setIcon(null);
                imgLabel.setText("Image not found");
            }
        } else {
            imgLabel.setIcon(null);
            imgLabel.setText("");
        }

        uploadBtn.setText("Update");
        uploadBtn.removeActionListener(uploadBtn.getActionListeners()[0]);
        uploadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });
    }//GEN-LAST:event_editBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        if (textName.getText().trim().isEmpty() || textTimeSize.getText().trim().isEmpty()
                || textMovieType.getText().trim().isEmpty() || textDayShow.getText().trim().isEmpty()
                || textPrice.getText().trim().isEmpty() || textDescription.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            Double.parseDouble(textPrice.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price format: " + e.getMessage());
            return;
        }

        Connection c = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/filmdark", "root", "Pavi2003");
            String updateQuery = "UPDATE movies SET time_size = ?, movie_type = ?, day_sow = ?, price = ?, description = ?, image = ? WHERE name = ?";
            preparedStatement = c.prepareStatement(updateQuery);

            preparedStatement.setString(1, textTimeSize.getText());
            preparedStatement.setString(2, textMovieType.getText());
            preparedStatement.setString(3, textDayShow.getText());
            preparedStatement.setDouble(4, Double.parseDouble(textPrice.getText()));
            preparedStatement.setString(5, textDescription.getText());
            preparedStatement.setString(6, selectedImage != null ? selectedImage.getAbsolutePath() : "");
            preparedStatement.setString(7, textName.getText());

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Movie updated successfully!");
                loadTableData();
                resetBtnActionPerformed(null);
                homeScreen.loadMoviesToHomeScreen(); // Reload all movies on HomeScreen
                close();
                homeScreen.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update movie.");
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (c != null) {
                    c.close();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error closing resources: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       try {
            InputStream filePath = getClass()
                    .getClassLoader()
                    .getResourceAsStream("report/report_with_movie_data.jasper");
            
              HashMap<String, Object> parameters = new HashMap<>();
              Connection connection = MYSQL.getConnection();
              JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, connection);
                JasperViewer.viewReport(fillReport, false);
                
                //JasperExportManager.exportReportToHtmlFile(fillReport, "report.html");
                
                JasperExportManager.exportReportToPdfFile(fillReport, "report.pdf");
              
        } catch (JRException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

  private void addMovieToHomeScreen(HomeScreen homeScreen, String name, String timeSize, String movieType,
        String description, String price, String imagePath) {
    JPanel newPanel = new JPanel();
    newPanel.setBackground(new java.awt.Color(245, 245, 245));
    newPanel.setLayout(new java.awt.GridBagLayout());
    newPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1),
            javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)));
    newPanel.setPreferredSize(new java.awt.Dimension(360, 400)); // Wider for side-by-side

    java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
    gbc.insets = new java.awt.Insets(0, 5, 5, 5);
    gbc.anchor = java.awt.GridBagConstraints.CENTER;
    
    // Image (Row 1, center)
    JLabel imageLabel = new JLabel();
    if (imagePath != null && !imagePath.isEmpty()) {
        try {
            ImageIcon imageIcon = new ImageIcon(imagePath);
            Image scaledImage = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        } catch (Exception e) {
            imageLabel.setText("Image not found");
        }
    } else {
        imageLabel.setText("No Image");
    }
    gbc.gridx = 1;
    gbc.gridy = 0;
    newPanel.add(imageLabel, gbc);

    // Title (Row 0)
    JLabel titleLabel = new JLabel(name);
    titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18));
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 3; // Span across all columns
    newPanel.add(titleLabel, gbc);

    // Time (Row 1, left of image)
    JLabel timeLabel = new JLabel(timeSize);
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 1;
    newPanel.add(timeLabel, gbc);

    // Genre (Row 1, right of image)
    JLabel genreLabel = new JLabel(movieType);
    gbc.gridx = 2;
    gbc.gridy = 2;
    newPanel.add(genreLabel, gbc);

    // Description (Row 2, centered)
    JLabel descLabel = new JLabel(description);
    descLabel.setPreferredSize(new java.awt.Dimension(400, 60));
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 3;
    newPanel.add(descLabel, gbc);

    // Showtimes (Row 3, left)
    JLabel showtimesLabel = new JLabel("4 Showtimes");
    showtimesLabel.setForeground(new java.awt.Color(0, 102, 204));
    gbc.gridx = 0;
    gbc.gridy = 4;
    gbc.gridwidth = 1;
    newPanel.add(showtimesLabel, gbc);

    // Price (Row 3, right)
    JLabel priceLabel = new JLabel("Rs. " + price);
    priceLabel.setForeground(new java.awt.Color(0, 102, 204));
    gbc.gridx = 2;
    gbc.gridy = 4;
    newPanel.add(priceLabel, gbc);

    // Select Button (Row 4, centered)
    JButton selectBtn = new JButton("Select Movie >");
    selectBtn.setBackground(new java.awt.Color(0, 51, 102));
    selectBtn.setForeground(Color.WHITE);
    selectBtn.setFocusPainted(false);
    selectBtn.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            homeScreen.close();
            HomeSingle homeSingle = new HomeSingle(homeScreen, name, timeSize, movieType, description, price, imagePath);
            homeSingle.setVisible(true);
        }
    });
    gbc.gridx = 1;
    gbc.gridy = 5;
    gbc.gridwidth = 1;
    newPanel.add(selectBtn, gbc);

    // Determine the tab to add the panel to
    String tabName = determineTabName(movieType);
    int tabIndex = homeScreen.getTabbedPane().indexOfTab(tabName);
    if (tabIndex >= 0) {
        JPanel tabPanel = (JPanel) homeScreen.getTabbedPane().getComponentAt(tabIndex);
        tabPanel.add(newPanel);
        tabPanel.revalidate();
        tabPanel.repaint();
    } else {
        System.out.println("Tab not found: " + tabName);
    }
}
    public static void main(String args[]) {
        FlatIntelliJLaf.setup();
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(AddItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddItem().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editBtn;
    private javax.swing.JButton imgBtn;
    private javax.swing.JLabel imgLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton resetBtn;
    private javax.swing.JTextField textDayShow;
    private javax.swing.JTextArea textDescription;
    private javax.swing.JTextField textMovieType;
    private javax.swing.JTextField textName;
    private javax.swing.JTextField textPrice;
    private javax.swing.JTextField textTimeSize;
    private javax.swing.JButton updateBtn;
    private javax.swing.JButton uploadBtn;
    // End of variables declaration//GEN-END:variables

   
}
