package com.puri.tax;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;

public class App {
    public static void main(String[] args) {
        Gson gson = new Gson();

        // 1. สร้าง object
        TaxRule rule = new TaxRule(2026, "Thailand personal income tax 2025", 0, 40000);

        // 2. เขียนลงไฟล์ JSON
        try (FileWriter writer = new FileWriter("tax_2025.json")) {
            gson.toJson(rule, writer);
            System.out.println("✅ เขียนไฟล์ JSON เรียบร้อย");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. อ่านกลับจากไฟล์ JSON
        try (FileReader reader = new FileReader("tax_2025.json")) {
            TaxRule loaded = gson.fromJson(reader, TaxRule.class);
            System.out.println("📅 ปีภาษี: " + loaded.getYear());
            System.out.println("📝 รายละเอียด: " + loaded.getDescription());
            System.out.println("💰 ค่าลดหย่อนส่วนตัว: " + loaded.getPersonalDeduction());
            System.out.println("📉 ค่าใช้จ่ายสูงสุด: " + loaded.getExpenseLimit());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
