/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.dark.filmdark.component;

import com.github.weisj.jsvg.renderer.RenderContext;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;


public class Header extends javax.swing.JPanel {

    
    public Header() {
        initComponents();
        setOpaque(false);
        setBackground(new Color(51,51,51));
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonBadges1 = new lk.dark.filmdark.swing.ButtonBadges();
        buttonBadges2 = new lk.dark.filmdark.swing.ButtonBadges();

        setBackground(new java.awt.Color(0, 204, 204));

        buttonBadges1.setBackground(new java.awt.Color(0, 204, 204));
        buttonBadges1.setForeground(new java.awt.Color(0, 51, 153));
        buttonBadges1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/dark/filmdark/img/notify.png"))); // NOI18N
        buttonBadges1.setBadges(15);

        buttonBadges2.setBackground(new java.awt.Color(0, 204, 204));
        buttonBadges2.setForeground(new java.awt.Color(204, 0, 51));
        buttonBadges2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lk/dark/filmdark/img/message.png"))); // NOI18N
        buttonBadges2.setBadges(3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(574, Short.MAX_VALUE)
                .addComponent(buttonBadges2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(buttonBadges1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(buttonBadges1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttonBadges2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    public void paint(Graphics grphcs) {
        Graphics2D g2 = (Graphics2D)grphcs.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        Area area = new Area(new RoundRectangle2D.Double(0,0, getWidth(),getHeight(),15,15));
        area.add(new Area(new Rectangle2D.Double(0,20,getWidth(),getHeight())));
        g2.fill(area);
        g2.dispose();
        super.paint(grphcs); 
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private lk.dark.filmdark.swing.ButtonBadges buttonBadges1;
    private lk.dark.filmdark.swing.ButtonBadges buttonBadges2;
    // End of variables declaration//GEN-END:variables
}
