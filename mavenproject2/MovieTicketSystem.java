/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 */
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class MovieTicketSystem {
    public static void main(String[] args) {
        System.out.println("Hệ thống đang xử lý...");

        
        CompletableFuture<String> authTask = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("-> Đã hoàn thành xác thực thông tin khách hàng.");
            return "Khách hàng hợp lệ";
        });

       
        CompletableFuture<String> ticketTask = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("-> Đã hoàn thành xuất vé.");
            return "Vé số #999";
        });

       
        CompletableFuture<String> combinedTask = authTask.thenCombine(ticketTask, (auth, ticket) -> {
            return "Kết quả giao dịch: " + auth + " | " + ticket;
        });

        
        try {
            System.out.println(combinedTask.get());
            System.out.println("Hoàn thành toàn bộ tiến trình đặt vé.");
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
}
