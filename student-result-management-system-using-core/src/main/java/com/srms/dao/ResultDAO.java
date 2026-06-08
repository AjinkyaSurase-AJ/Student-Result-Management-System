package com.srms.dao;

import com.srms.config.DBConnection;
import com.srms.exception.SRMSException;
import com.srms.model.Result;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ResultDAO {
    public void saveOrUpdate(Result result) throws SRMSException {
        String sql = """
                INSERT INTO results
                (student_id, subject1, subject2, subject3, subject4, subject5, total, percentage, grade)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                    subject1 = VALUES(subject1),
                    subject2 = VALUES(subject2),
                    subject3 = VALUES(subject3),
                    subject4 = VALUES(subject4),
                    subject5 = VALUES(subject5),
                    total = VALUES(total),
                    percentage = VALUES(percentage),
                    grade = VALUES(grade)
                """;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setResultFields(statement, result);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SRMSException("Unable to save result.", e);
        }
    }

    public Optional<Result> findByStudentId(int studentId) throws SRMSException {
        String sql = joinedResultSql() + " WHERE s.id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResult(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new SRMSException("Unable to load result.", e);
        }
    }

    public List<Result> findAll() throws SRMSException {
        String sql = joinedResultSql() + " ORDER BY s.roll_no";
        return listResults(sql);
    }

    public List<Result> toppers() throws SRMSException {
        String sql = joinedResultSql() + " ORDER BY r.percentage DESC, r.total DESC, s.name";
        return listResults(sql);
    }

    private List<Result> listResults(String sql) throws SRMSException {
        List<Result> results = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                results.add(mapResult(resultSet));
            }
            return results;
        } catch (SQLException e) {
            throw new SRMSException("Unable to load results.", e);
        }
    }

    private String joinedResultSql() {
        return """
                SELECT r.*, s.roll_no, s.name
                FROM results r
                INNER JOIN students s ON s.id = r.student_id
                """;
    }

    private void setResultFields(PreparedStatement statement, Result result) throws SQLException {
        statement.setInt(1, result.getStudentId());
        statement.setInt(2, result.getSubject1());
        statement.setInt(3, result.getSubject2());
        statement.setInt(4, result.getSubject3());
        statement.setInt(5, result.getSubject4());
        statement.setInt(6, result.getSubject5());
        statement.setInt(7, result.getTotal());
        statement.setDouble(8, result.getPercentage());
        statement.setString(9, result.getGrade());
    }

    private Result mapResult(ResultSet resultSet) throws SQLException {
        Result result = new Result();
        result.setId(resultSet.getInt("id"));
        result.setStudentId(resultSet.getInt("student_id"));
        result.setRollNo(resultSet.getString("roll_no"));
        result.setStudentName(resultSet.getString("name"));
        result.setSubject1(resultSet.getInt("subject1"));
        result.setSubject2(resultSet.getInt("subject2"));
        result.setSubject3(resultSet.getInt("subject3"));
        result.setSubject4(resultSet.getInt("subject4"));
        result.setSubject5(resultSet.getInt("subject5"));
        result.setTotal(resultSet.getInt("total"));
        result.setPercentage(resultSet.getDouble("percentage"));
        result.setGrade(resultSet.getString("grade"));
        return result;
    }
}
