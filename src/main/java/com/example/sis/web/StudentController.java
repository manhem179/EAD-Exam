package com.example.sis.web;

import com.example.sis.dao.StudentDAO;
import com.example.sis.model.Student;
import com.example.sis.model.StudentScore;
import com.example.sis.model.StudentScoreView;
import com.example.sis.model.Subject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "StudentController", urlPatterns = {"/students"})
public class StudentController extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null || action.isEmpty() || "list".equals(action)) {
            showStudentScores(request, response);
        } else if ("showStudentForm".equals(action)) {
            showStudentForm(request, response);
        } else if ("showScoreForm".equals(action)) {
            showScoreForm(request, response);
        } else {
            showStudentScores(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("createStudent".equals(action)) {
                createStudent(request, response);
            } else if ("createScore".equals(action)) {
                createScore(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/students");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void showStudentScores(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<StudentScoreView> scores = studentDAO.findAllStudentScores();
            request.setAttribute("scores", scores);
            request.getRequestDispatcher("/WEB-INF/views/student-list.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void showStudentForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
    }

    private void showScoreForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Student> students = studentDAO.findAllStudents();
            List<Subject> subjects = studentDAO.findAllSubjects();
            request.setAttribute("students", students);
            request.setAttribute("subjects", subjects);
            request.getRequestDispatcher("/WEB-INF/views/score-form.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void createStudent(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String studentCode = request.getParameter("studentCode");
        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        Student student = new Student(studentCode, fullName, address);
        studentDAO.insertStudent(student);
        response.sendRedirect(request.getContextPath() + "/students");
    }

    private void createScore(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int subjectId = Integer.parseInt(request.getParameter("subjectId"));
        BigDecimal score1 = new BigDecimal(request.getParameter("score1"));
        BigDecimal score2 = new BigDecimal(request.getParameter("score2"));
        StudentScore score = new StudentScore(studentId, subjectId, score1, score2);
        studentDAO.insertStudentScore(score);
        response.sendRedirect(request.getContextPath() + "/students");
    }
}

