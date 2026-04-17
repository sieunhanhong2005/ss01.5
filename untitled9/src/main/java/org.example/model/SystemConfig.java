package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Rikkei Education - Chi nhánh Hà Nội")
    private String branchName;

    @Value("08:00 AM")
    private String openingHour;

    public void displayConfig() {
        System.out.println("===== THÔNG TIN CẤU HÌNH CHI NHÁNH =====");
        System.out.println("Tên chi nhánh: " + branchName);
        System.out.println("Giờ mở cửa:  " + openingHour);
        System.out.println("========================================");
    }
}