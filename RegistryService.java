package com.campus.registry;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RegistryService {

    public int addItem(String name, String category, String description, String date,
                       String location, String type) throws Exception {
        String sql = "INSERT INTO items(name,category,description,date,location,type) VALUES(?,?,?,?,?,?)";
        try (Connection con = Database.connect(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, category);
            ps.setString(3, description);
            ps.setString(4, date);
            ps.setString(5, location);
            ps.setString(6, type);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public List<Item> getItems(String typeFilter) throws Exception {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE status='Unclaimed'";
        if (!"ALL".equalsIgnoreCase(typeFilter)) sql += " AND type=?";
        sql += " ORDER BY id DESC";
        try (Connection con = Database.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (!"ALL".equalsIgnoreCase(typeFilter)) ps.setString(1, typeFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(new Item(rs.getInt("id"), rs.getString("name"), rs.getString("category"),
                            rs.getString("description"), rs.getString("date"), rs.getString("location"),
                            rs.getString("type"), rs.getString("status")));
                }
            }
        }
        return items;
    }

    public List<Item> searchMatches(String search) throws Exception {
        List<Item> items = getItems("FOUND");
        String key = search.toLowerCase().trim();
        return items.stream()
                .filter(i -> i.getName().toLowerCase().contains(key)
                        || i.getCategory().toLowerCase().contains(key)
                        || i.getDescription().toLowerCase().contains(key)
                        || i.getLocation().toLowerCase().contains(key))
                .toList();
    }

    public int submitClaim(int itemId, String claimant, String details) throws Exception {
        String sql = "INSERT INTO claims(item_id,claimant,details,status,submitted_on) VALUES(?,?,?,'Pending',?)";
        try (Connection con = Database.connect(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, itemId);
            ps.setString(2, claimant);
            ps.setString(3, details);
            ps.setString(4, LocalDate.now().toString());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        }
    }

    public List<Claim> getPendingClaims() throws Exception {
        List<Claim> claims = new ArrayList<>();
        String sql = "SELECT * FROM claims WHERE status='Pending' ORDER BY id";
        try (Connection con = Database.connect(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) claims.add(new Claim(rs.getInt("id"), rs.getInt("item_id"),
                    rs.getString("claimant"), rs.getString("details"), rs.getString("status"),
                    rs.getString("submitted_on")));
        }
        return claims;
    }

    public void reviewClaim(int claimId, boolean approve) throws Exception {
        try (Connection con = Database.connect()) {
            con.setAutoCommit(false);
            try (PreparedStatement claim = con.prepareStatement("UPDATE claims SET status=? WHERE id=?");
                 PreparedStatement item = con.prepareStatement("UPDATE items SET status='Returned' WHERE id=(SELECT item_id FROM claims WHERE id=?)")) {
                claim.setString(1, approve ? "Approved" : "Rejected");
                claim.setInt(2, claimId);
                claim.executeUpdate();
                if (approve) {
                    item.setInt(1, claimId);
                    item.executeUpdate();
                }
                con.commit();
            } catch (Exception e) {
                con.rollback();
                throw e;
            }
        }
    }

    public void printReport() throws Exception {
        try (Connection con = Database.connect(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT type,status,COUNT(*) total FROM items GROUP BY type,status ORDER BY type,status")) {
            System.out.println("\n--- ITEM REPORT ---");
            while (rs.next()) {
                System.out.printf("%-7s %-12s : %d%n", rs.getString("type"),
                        rs.getString("status"), rs.getInt("total"));
            }
        }
        try (Connection con = Database.connect(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT status,COUNT(*) total FROM claims GROUP BY status")) {
            System.out.println("\n--- CLAIM REPORT ---");
            while (rs.next()) System.out.printf("%-10s : %d%n", rs.getString("status"), rs.getInt("total"));
        }
    }
}
