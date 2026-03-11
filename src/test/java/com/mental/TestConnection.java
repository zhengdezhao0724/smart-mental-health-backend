package com.mental;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        String[] configs = {
            "jdbc:postgresql://aws-0-ap-southeast-1.pooler.supabase.com:6543/postgres|postgres.xgleapxsegcvaozgxegu|Zdz747656320@",
            "jdbc:postgresql://aws-0-ap-southeast-1.pooler.supabase.com:5432/postgres|postgres.xgleapxsegcvaozgxegu|Zdz747656320@",
            "jdbc:postgresql://aws-0-ap-southeast-1.pooler.supabase.com:5432/postgres|postgres|Zdz747656320@"
        };

        for (String config : configs) {
            String[] parts = config.split("\\|");
            System.out.println("\n尝试连接: " + parts[0] + " 用户: " + parts[1]);
            try {
                Connection conn = DriverManager.getConnection(parts[0], parts[1], parts[2]);
                System.out.println("✓ 连接成功!");
                conn.close();
                break;
            } catch (Exception e) {
                System.out.println("✗ 失败: " + e.getMessage());
            }
        }
    }
}
