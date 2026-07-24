package hosp;

import java.sql.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseManager {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream("config.properties")) {
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException(
                "config.properties not found! Copy config.properties.example to " +
                "config.properties and fill in your own database credentials.", e);
        }
        URL = props.getProperty("db.url");
        USER = props.getProperty("db.user");
        PASSWORD = props.getProperty("db.password");
    }

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    // Hasta kaydet
    public static void savePatient(Patient p) {
        String sql = "INSERT INTO patients (id, name, surname, age, gender) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, p.id);
            stmt.setString(2, p.name);
            stmt.setString(3, p.surname);
            stmt.setInt(4, p.age);
            stmt.setString(5, p.gender);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Randevu kaydet
    public static void saveAppointment(Patient p) {
        String sql = "INSERT INTO appointments (patient_id, department, hospital, doctor, date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, p.id);
            stmt.setString(2, p.department);
            stmt.setString(3, p.hospital);
            stmt.setString(4, p.doctor);
            stmt.setString(5, p.date);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Tüm hastaları oku
    public static void loadAllPatients() {
        Patient.allPatients.clear();
        String sql = "SELECT p.*, a.department, a.hospital, a.doctor, a.date " +
                     "FROM patients p LEFT JOIN appointments a ON p.id = a.patient_id";
        try (Statement stmt = getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Patient p = new Patient(
                    rs.getInt("id"),
                    rs.getInt("age"),
                    rs.getString("name"),
                    rs.getString("surname"),
                    rs.getString("gender")
                );
                String hospital = rs.getString("hospital");
                if (hospital != null) {
                    p.setAppointment(hospital, rs.getString("doctor"),
                                     rs.getString("date"), rs.getString("department"));
                }
                Patient.allPatients.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ID var mı kontrol et
    public static boolean idExistsInDB(int id) {
        String sql = "SELECT id FROM patients WHERE id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}