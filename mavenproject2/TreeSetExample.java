/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 */
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        
        TreeSet<String> names = new TreeSet<>();
        names.add("John");
        names.add("Alice");
        names.add("Zack");
        names.add("Bob");

        
        System.out.println("Danh sách trong TreeSet: " + names);

        
        System.out.println("Phần tử đầu tiên (nhỏ nhất): " + names.first());
        System.out.println("Phần tử cuối cùng (lớn nhất): " + names.last());
    }
}