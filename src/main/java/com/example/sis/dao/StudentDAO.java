package com.example.sis.dao;

import com.example.sis.model.Student;
import com.example.sis.model.StudentScore;
import com.example.sis.model.StudentScoreView;
import com.example.sis.model.Subject;
import com.example.sis.util.DBUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO student_t (student_code, full_name, address) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getStudentCode());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getAddress());
            ps.executeUpdate();
        }
    }

    public List<Student> findAllStudents() throws SQLException {
        String sql = "SELECT student_id, student_code, full_name, address FROM student_t ORDER BY student_id";
        List<Student> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setStudentCode(rs.getString("student_code"));
                s.setFullName(rs.getString("full_name"));
                s.setAddress(rs.getString("address"));
                result.add(s);
            }
        }
        return result;
    }

    public void insertSubject(Subject subject) throws SQLException {
        String sql = "INSERT INTO subject_t (subject_code, subject_name, credit) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, subject.getSubjectCode());
            ps.setString(2, subject.getSubjectName());
            ps.setInt(3, subject.getCredit());
            ps.executeUpdate();
        }
    }

    public List<Subject> findAllSubjects() throws SQLException {
        String sql = "SELECT subject_id, subject_code, subject_name, credit FROM subject_t ORDER BY subject_id";
        List<Subject> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Subject s = new Subject();
                s.setSubjectId(rs.getInt("subject_id"));
                s.setSubjectCode(rs.getString("subject_code"));
                s.setSubjectName(rs.getString("subject_name"));
                s.setCredit(rs.getInt("credit"));
                result.add(s);
            }
        }
        return result;
    }

    public void insertStudentScore(StudentScore score) throws SQLException {
        String sql = "INSERT INTO student_score_t (student_id, subject_id, score1, score2) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, score.getStudentId());
            ps.setInt(2, score.getSubjectId());
            ps.setBigDecimal(3, score.getScore1());
            ps.setBigDecimal(4, score.getScore2());
            ps.executeUpdate();
        }
    }

    public List<StudentScoreView> findAllStudentScores() throws SQLException {
        String sql = "SELECT ss.student_score_id, s.student_code, s.full_name, sub.subject_name, " +
                "ss.score1, ss.score2, sub.credit " +
                "FROM student_score_t ss " +
                "JOIN student_t s ON ss.student_id = s.student_id " +
                "JOIN subject_t sub ON ss.subject_id = sub.subject_id " +
                "ORDER BY ss.student_score_id";

        List<StudentScoreView> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                StudentScoreView view = new StudentScoreView();
                view.setId(rs.getInt("student_score_id"));
                view.setStudentCode(rs.getString("student_code"));
                view.setFullName(rs.getString("full_name"));
                view.setSubjectName(rs.getString("subject_name"));
                view.setScore1(rs.getBigDecimal("score1"));
                view.setScore2(rs.getBigDecimal("score2"));
                view.setCredit(rs.getInt("credit"));
                view.setGrade(calculateGrade(view.getScore1(), view.getScore2()));
                result.add(view);
            }
        }
        return result;
    }

    private String calculateGrade(BigDecimal score1, BigDecimal score2) {
        if (score1 == null || score2 == null) {
            return "";
        }
        double total = 0.3 * score1.doubleValue() + 0.7 * score2.doubleValue();
        if (total >= 8.0) {
            return "A";
        } else if (total >= 6.0) {
            return "B";
        } else if (total >= 4.0) {
            return "D";
        } else {
            return "F";
        }
    }
}

