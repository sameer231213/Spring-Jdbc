package com.springjdbc.dao;

import com.springjdbc.entities.Student;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class StudentDaoimpl implements StudentDao {

    private JdbcTemplate jdbcTemplate;

    // Setter Injection
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(Student student) {
        String query = "insert into student(id, name, city) values(?, ?, ?)";
        return jdbcTemplate.update(query,
                student.getId(),
                student.getName(),
                student.getCity());
    }

    @Override
    public int change(Student student) {
        String query = "update student set name=?, city=? where id=?";
        return jdbcTemplate.update(query,
                student.getName(),
                student.getCity(),
                student.getId());
    }

    @Override
    public int delete(int studentId) {
        String query = "delete from student where id=?";
        return jdbcTemplate.update(query, studentId);
    }

    @Override
    public Student getStudent(int studentId) {
        String query = "select * from student where id=?";
        return jdbcTemplate.queryForObject(query,
                new RowMapperImpl(),
                studentId);
    }

    @Override
    public List<Student> getALLStudent() {
        String query = "select * from student";
        return jdbcTemplate.query(query, new RowMapperImpl());
    }
}