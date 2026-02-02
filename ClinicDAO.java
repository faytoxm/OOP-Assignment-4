package database;
import model.Owner;
import model.Veterinarian;
import java.sql.*;

public class ClinicDAO {
    public void insertVet(Veterinarian vet) {
        String sql = "INSERT INTO clinic_members (id, name, specialization, type) VALUES (?, ?, ?, 'VET')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, vet.getId());
            stmt.setString(2, vet.getName());
            stmt.setString(3, vet.getDescription());
            stmt.executeUpdate();
            System.out.println("Veterinarian added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void insertOwner(Owner owner) {
        String sql = "INSERT INTO clinic_members (id, name, phone, number_of_pets, type) VALUES (?, ?, ?, ?, 'OWNER')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, owner.getId());
            stmt.setString(2, owner.getName());
            stmt.setString(3, owner.getPhone());
            stmt.setInt(4, owner.getNumberOfPets());
            stmt.executeUpdate();
            System.out.println("Owner added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void getAllVets() {
        String sql = "SELECT * FROM clinic_members WHERE type = 'VET'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + " | Vet: " + rs.getString("name") + " | Specialization: " + rs.getString("specialization"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void getAllOwners() {
        String sql = "SELECT * FROM clinic_members WHERE type = 'OWNER'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Owner: " + rs.getString("name") + " | Pets: " + rs.getInt("number_of_pets"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public boolean updateVet(int id, String newName, String newSpec) {
        String sql = "UPDATE clinic_members SET name = ?, specialization = ? WHERE id = ? AND type = 'VET'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setString(2, newSpec);
            stmt.setInt(3, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean deleteMember(int id) {
        String sql = "DELETE FROM clinic_members WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public void searchByName(String name) {
        String sql = "SELECT * FROM clinic_members WHERE name ILIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Found [" + rs.getString("type") + "]: " + rs.getString("name"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void searchByPetRange(int min, int max) {
        String sql = "SELECT * FROM clinic_members WHERE type = 'OWNER' AND number_of_pets BETWEEN ? AND ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, min);
            stmt.setInt(2, max);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Owner: " + rs.getString("name") + " | Pets: " + rs.getInt("number_of_pets"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void searchByMinPets(int min) {
        String sql = "SELECT * FROM clinic_members WHERE type = 'OWNER' AND number_of_pets >= ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, min);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Owner: " + rs.getString("name") + " | Pets: " + rs.getInt("number_of_pets"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void polymorphismDemo() {
        System.out.println("Fetching all staff to demonstrate duties...");
        getAllVets();
    }
}