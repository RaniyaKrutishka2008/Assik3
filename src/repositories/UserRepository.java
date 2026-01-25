package repositories;

import data.interfaces.IDB;
import entities.User;
import repositories.interfaces.IURepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IURepository {

    private final IDB db;

    public UserRepository(IDB db) {
        this.db = db;
    }

    @Override
    public boolean createUser(User user) {
        String sql = "INSERT INTO users(name, surname, gender) VALUES (?,?,?)";

        try (Connection con = db.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, user.getName());
            st.setString(2, user.getSurname());
            st.setString(3, user.isMale() ? "Male" : "Female");
            st.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User getUser(int id) {
        String sql = "SELECT id, name, surname, gender FROM users WHERE id=?";

        try (Connection con = db.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, id);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        "Male".equalsIgnoreCase(rs.getString("gender"))
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, name, surname, gender FROM users";

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                users.add(new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        // ИСПРАВЛЕНО: Сначала строка "Male", потом вызов метода
                        "Male".equalsIgnoreCase(rs.getString("gender"))
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}