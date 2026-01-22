public class SchoolRepository {
    public void addStudent(String name, String email, int course, int schoolId) {
        String sql = "INSERT INTO students(name, email, course_level, school_id) VALUES(?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setInt(3, course);
            pstmt.setInt(4, schoolId);
            pstmt.executeUpdate();
            System.out.println("Студент " + name + " успешно добавлен в БД.");

        } catch (SQLException e) {
            System.out.println("Ошибка при записи: " + e.getMessage());
        }
    }public void printStudents() {
        String sql = "SELECT * FROM students";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- Список студентов из БД ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ": " + rs.getString("name") +
                        " | Email: " + rs.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStudentEmail(int id, String newEmail) {
        String sql = "UPDATE students SET email = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Email студента с ID " + id + " обновлен.");

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void removeStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Студент удален.");

        } catch (SQLException e) { e.printStackTrace(); }
    }
}

