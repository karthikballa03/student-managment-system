
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

import com.google.gson.Gson;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/api/students")
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();
    private final Gson gson = new Gson();

    // READ ALL STUDENTS
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            List<Student> students = dao.getAllStudents();
            response.getWriter().write(gson.toJson(students));

        } catch (SQLException e) {
            response.sendError(500);
        }
    }

    // ADD STUDENT
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Student student = gson.fromJson(
            request.getReader(), Student.class
        );

        try {
            boolean result = dao.addStudent(student);

            response.setContentType("application/json");
            response.getWriter().write(
                "{\"success\":" + result + "}"
            );

        } catch (SQLException e) {
            response.sendError(500);
        }
    }

    // UPDATE STUDENT
    @Override
    protected void doPut(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Student student = gson.fromJson(
            request.getReader(), Student.class
        );

        try {
            boolean result = dao.updateStudent(student);

            response.setContentType("application/json");
            response.getWriter().write(
                "{\"success\":" + result + "}"
            );

        } catch (SQLException e) {
            response.sendError(500);
        }
    }

    // DELETE STUDENT
    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        if (id == null) {
            response.sendError(400);
            return;
        }

        try {
            boolean result = dao.deleteStudent(
                Integer.parseInt(id)
            );

            response.setContentType("application/json");
            response.getWriter().write(
                "{\"success\":" + result + "}"
            );

        } catch (NumberFormatException e) {
            response.sendError(400);
        } catch (SQLException e) {
            response.sendError(500);
        }
    }
}
