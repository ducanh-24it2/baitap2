/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 */
public class Computer {
    
    private String HDD;
    private String RAM;
    
    private boolean isBluetoothEnabled;

   
    private Computer(ComputerBuilder builder) {
        this.HDD = builder.HDD;
        this.RAM = builder.RAM;
        this.isBluetoothEnabled = builder.isBluetoothEnabled;
    }

    @Override
    public String toString() {
        return "Computer [HDD=" + HDD + ", RAM=" + RAM + ", Bluetooth=" + isBluetoothEnabled + "]";
    }

    
    public static class ComputerBuilder {
        private String HDD;
        private String RAM;
        private boolean isBluetoothEnabled; // Mặc định là false

        
        public ComputerBuilder(String HDD, String RAM) {
            this.HDD = HDD;
            this.RAM = RAM;
        }

        
        public ComputerBuilder setBluetoothEnabled(boolean isBluetoothEnabled) {
            this.isBluetoothEnabled = isBluetoothEnabled;
            return this;
        }

        
        public Computer build() {
            return new Computer(this);
        }
    }

    public static void main(String[] args) {
        
        Computer comp1 = new Computer.ComputerBuilder("500 GB", "16 GB")
                .setBluetoothEnabled(true)
                .build();

        
        Computer comp2 = new Computer.ComputerBuilder("1 TB", "8 GB")
                .build();

        System.out.println(comp1);
        System.out.println(comp2);
    }
}