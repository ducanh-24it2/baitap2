/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *

 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TemperatureConverter {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Chuyển đổi độ C sang độ F");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 150);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        
        JLabel labelC = new JLabel("Nhập độ C:");
        JTextField inputC = new JTextField(10);
        JButton convertButton = new JButton("Chuyển đổi");
        JLabel resultLabel = new JLabel("Độ F: ");

        
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    
                    double c = Double.parseDouble(inputC.getText());
                    double f = c * 9 / 5 + 32;
                    
                    resultLabel.setText(String.format("Độ F: %.2f", f));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Lỗi: Vui lòng nhập số hợp lệ!");
                }
            }
        });

        
        frame.add(labelC);
        frame.add(inputC);
        frame.add(convertButton);
        frame.add(resultLabel);

        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
