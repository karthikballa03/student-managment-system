


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public boolean addStudent(Student student) throws SQLException {

        String sql = "INSERT INTO students " +
            "(roll_number, full_name, email, phone, department, year, section, attendance) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getRollNumber());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getDepartment());
            ps.setInt(6, student.getYear());
            ps.setString(7, student.getSection());
            ps.setDouble(8, student.getAttendance());

            return ps.executeUpdate() > 0;
        }
    }

    // GET ALL STUDENTS
    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student student = new Student(
                    rs.getString("roll_number"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"),
                    rs.getInt("year"),
                    rs.getString("section"),
                    rs.getDouble("attendance")
                );

                students.add(student);
            }
        }

        return students;
    }

    // UPDATE STUDENT
    public boolean updateStudent(Student student) throws SQLException {

        String sql = "UPDATE students SET full_name=?, email=?, " +
            "phone=?, department=?, year=?, section=?, attendance=? " +
            "WHERE roll_number=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getDepartment());
            ps.setInt(5, student.getYear());
            ps.setString(6, student.getSection());
            ps.setDouble(7, student.getAttendance());
            ps.setString(8, student.getRollNumber());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE STUDENT
    public boolean deleteStudent(int studentId) throws SQLException {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;
        }
    }
}
