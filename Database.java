package com.campus.registry;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {
    private static final String URL = "jdbc:sqlite:campus_registry.db";

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(URL);
    }

    public static void setup() throws Exception {
        try (Connection con = connect(); Statement st = con.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS items (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, category TEXT NOT NULL, description TEXT NOT NULL, date TEXT NOT NULL, location TEXT NOT NULL, type TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'Unclaimed')");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS claims (id INTEGER PRIMARY KEY AUTOINCREMENT, item_id INTEGER NOT NULL, claimant TEXT NOT NULL, details TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'Pending', submitted_on TEXT NOT NULL, FOREIGN KEY(item_id) REFERENCES items(id))");
        }
    }
}
