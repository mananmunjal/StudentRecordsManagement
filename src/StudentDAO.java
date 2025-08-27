import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private Connection conn;

    // Connect to DB
    public StudentDAO() {
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", "root", "Manan@555");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


public void addStudent(Student s) {
    String sql = "INSERT INTO students (name, age, course, grade) VALUES (?, ?, ?, ?)";
    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, s.getName());
        pstmt.setInt(2, s.getAge());
        pstmt.setString(3, s.getCourse());
        pstmt.setString(4, s.getGrade());
        pstmt.executeUpdate();
        System.out.println("Student added successfully!");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void updateStudent(Student s) {
    String sql = "UPDATE students SET name=?, age=?, course=?, grade=? WHERE id=?";
    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, s.getName());
        pstmt.setInt(2, s.getAge());
        pstmt.setString(3, s.getCourse());
        pstmt.setString(4, s.getGrade());
        pstmt.setInt(5, s.getId());
        int rows = pstmt.executeUpdate();
        if (rows > 0) System.out.println("Student updated successfully!");
        else System.out.println("Student ID not found.");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public void deleteStudent(int id) {
    String sql = "DELETE FROM students WHERE id=?";
    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, id);
        int rows = pstmt.executeUpdate();
        if (rows > 0) System.out.println("Student deleted successfully!");
        else System.out.println("Student ID not found.");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public List<Student> getAllStudents() {
    List<Student> students = new ArrayList<>();
    String sql = "SELECT * FROM students";
    try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
        while (rs.next()) {
            students.add(new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("course"),
                rs.getString("grade")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}
}
