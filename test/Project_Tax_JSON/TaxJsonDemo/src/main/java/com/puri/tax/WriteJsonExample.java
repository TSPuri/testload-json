package com.puri.tax;

import com.google.gson.Gson;
import java.io.FileWriter;

public class WriteJsonExample {
    public static void main(String[] args) {
        // สร้าง Object ของ TaxRule
        TaxRule rule = new TaxRule(
            2025,
            "Thailand personal income tax 2027",
            20000,
            2333
        );

        // ใช้ Gson แปลงเป็น JSON
        Gson gson = new Gson();

        try (FileWriter writer = new FileWriter("tax_rule_2025.json")) {
            gson.toJson(rule, writer);
            System.out.println("✅ เขียนไฟล์ JSON เรียบร้อยแล้ว!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
