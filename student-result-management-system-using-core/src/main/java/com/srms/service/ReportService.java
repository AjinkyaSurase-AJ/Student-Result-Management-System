package com.srms.service;

import com.srms.exception.SRMSException;
import com.srms.model.Result;
import com.srms.model.Student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.List;

public class ReportService {
    private static final Path REPORT_DIR = Path.of("reports");

    public Path exportStudents(List<Student> students) throws SRMSException {
        StringBuilder builder = new StringBuilder();
        builder.append("Student Report - ").append(LocalDateTime.now()).append(System.lineSeparator());
        builder.append(String.format("%-5s %-12s %-22s %-12s %-8s %-24s %-14s%n",
                "ID", "Roll No", "Name", "Course", "Sem", "Email", "Phone"));
        students.forEach(student -> builder.append(student).append(System.lineSeparator()));
        return writeReport("students-report.txt", builder.toString());
    }

    public Path exportResults(List<Result> results) throws SRMSException {
        StringBuilder builder = new StringBuilder();
        builder.append("Result Report - ").append(LocalDateTime.now()).append(System.lineSeparator());
        builder.append(String.format("%-12s %-22s %-5s %-5s %-5s %-5s %-5s %-7s %-10s %-5s%n",
                "Roll No", "Name", "S1", "S2", "S3", "S4", "S5", "Total", "Percent", "Grade"));
        results.forEach(result -> builder.append(result).append(System.lineSeparator()));
        return writeReport("results-report.txt", builder.toString());
    }

    private Path writeReport(String fileName, String content) throws SRMSException {
        try {
            Files.createDirectories(REPORT_DIR);
            Path reportPath = REPORT_DIR.resolve(fileName);
            Files.writeString(reportPath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            return reportPath;
        } catch (IOException e) {
            throw new SRMSException("Unable to export report.", e);
        }
    }
}
