package com.srms.dao;

import com.srms.config.DBConnection;
import com.srms.exception.SRMSException;
import com.srms.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAO {
    public void addStudent(Student student) throws SRMSException {
        String sql = "INSERT INTO students (roll_no, name, course, semester, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setStudentFields(statement, student);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SRMSException("Unable to add student. Roll number may already exist.", e);
        }
    }

    public boolean updateStudent(Student student) throws SRMSException {
        String sql = """
                UPDATE students
                SET roll_no = ?, name = ?, course = ?, semester = ?, email = ?, phone = ?
                WHERE id = ?
                """;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setStudentFields(statement, student);
            statement.setInt(7, student.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new SRMSException("Unable to update student.", e);
        }
    }

    public boolean deleteStudent(int studentId) throws SRMSException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new SRMSException("Unable to delete student.", e);
        }
    }

    public Optional<Student> findById(int studentId) throws SRMSException {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapStudent(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new SRMSException("Unable to find student.", e);
        }
    }

    public Optional<Student> findByRollNo(String rollNo) throws SRMSException {
        String sql = "SELECT * FROM students WHERE roll_no = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, rollNo);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapStudent(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new SRMSException("Unable to search student.", e);
        }
    }

    public List<Student> search(String keyword) throws SRMSException {
        String sql = "SELECT * FROM students WHERE roll_no LIKE ? OR name LIKE ? OR course LIKE ? ORDER BY id";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            statement.setString(1, searchPattern);
            statement.setString(2, searchPattern);
            statement.setString(3, searchPattern);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    students.add(mapStudent(resultSet));
                }
            }
            return students;
        } catch (SQLException e) {
            throw new SRMSException("Unable to search students.", e);
        }
    }

    public List<Student> findAll() throws SRMSException {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                students.add(mapStudent(resultSet));
            }
            return students;
        } catch (SQLException e) {
            throw new SRMSException("Unable to load students.", e);
        }
    }

    private void setStudentFields(PreparedStatement statement, Student student) throws SQLException {
        statement.setString(1, student.getRollNo());
        statement.setString(2, student.getName());
        statement.setString(3, student.getCourse());
        statement.setInt(4, student.getSemester());
        statement.setString(5, student.getEmail());
        statement.setString(6, student.getPhone());
    }

    private Student mapStudent(ResultSet resultSet) throws SQLException {
        return new Student(
                resultSet.getInt("id"),
                resultSet.getString("roll_no"),
                resultSet.getString("name"),
                resultSet.getString("course"),
                resultSet.getInt("semester"),
                resultSet.getString("email"),
                resultSet.getString("phone")
        );
    }
}
