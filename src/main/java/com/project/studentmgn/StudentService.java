package com.project.studentmgn;

import java.util.List;

import org.springframework.stereotype.Service;
@Service
public class StudentService {
    private final StudentRepository repository;

public StudentService(StudentRepository repository) {
    this.repository = repository;
}

// ==========================================
// API 1 - Add Single Student
// POST /students
// ==========================================
public Student addStudent(Student student) {

    if (student.getMarks() == null) {
        student.setMarks(0.0);
    }

    if (student.getAttendancePercentage() == null) {
        student.setAttendancePercentage(0.0);
    }

    if (student.getFeesPaid() == null) {
        student.setFeesPaid(false);
    }

    if (student.getStatus() == null || student.getStatus().isBlank()) {
        student.setStatus("ACTIVE");
    }

    return repository.save(student);
}

// ==========================================
// API 2 - Bulk Insert
// POST /students/bulk
// ==========================================
public List<Student> addStudents(List<Student> students) {

    for (Student student : students) {

        if (student.getMarks() == null) {
            student.setMarks(0.0);
        }

        if (student.getAttendancePercentage() == null) {
            student.setAttendancePercentage(0.0);
        }

        if (student.getFeesPaid() == null) {
            student.setFeesPaid(false);
        }

        if (student.getStatus() == null || student.getStatus().isBlank()) {
            student.setStatus("ACTIVE");
        }
    }

    return repository.saveAll(students);
}

// ==========================================
// API 3 - Get All Students
// GET /students
// ==========================================
public List<Student> getAllStudents() {
    return repository.findAll();
}

// ==========================================
// API 4 - Get Student By ID
// GET /students/{id}
// ==========================================
public Student getStudentById(Long id) {

    return repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));
}

// ==========================================
// API 5 - Update Student
// PUT /students/{id}
// ==========================================
public Student updateStudent(Long id, Student updatedStudent) {

    Student existingStudent = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));

    existingStudent.setName(updatedStudent.getName());
    existingStudent.setEmail(updatedStudent.getEmail());
    existingStudent.setAge(updatedStudent.getAge());
    existingStudent.setGender(updatedStudent.getGender());
    existingStudent.setDepartment(updatedStudent.getDepartment());
    existingStudent.setMarks(updatedStudent.getMarks());
    existingStudent.setAttendancePercentage(updatedStudent.getAttendancePercentage());
    existingStudent.setFeesPaid(updatedStudent.getFeesPaid());
    existingStudent.setStatus(updatedStudent.getStatus());
    existingStudent.setCity(updatedStudent.getCity());
    existingStudent.setPhoneNumber(updatedStudent.getPhoneNumber());

    return repository.save(existingStudent);
}

// ==========================================
// API 6 - Update Marks
// PATCH /students/{id}/marks
// ==========================================
public Student updateMarks(Long id, Double marks) {

    Student student = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));

    student.setMarks(marks);

    return repository.save(student);
}

// ==========================================
// API 7 - Update Attendance
// PATCH /students/{id}/attendance
// ==========================================
public Student updateAttendance(Long id, Double attendance) {

    Student student = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));

    student.setAttendancePercentage(attendance);

    return repository.save(student);
}

// ==========================================
// API 8 - Update Status
// PATCH /students/{id}/status
// ==========================================
public Student updateStatus(Long id, String status) {

    Student student = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));

    student.setStatus(status);

    return repository.save(student);
}

// ==========================================
// API 9 - Update Fees
// PATCH /students/{id}/fees
// ==========================================
public Student updateFees(Long id, Boolean feesPaid) {

    Student student = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Student not found with ID: " + id));

    student.setFeesPaid(feesPaid);

    return repository.save(student);
}

// ==========================================
// API 10 - Delete Student
// DELETE /students/{id}
// ==========================================
public String deleteStudent(Long id) {

    if (!repository.existsById(id)) {
        throw new RuntimeException("Student not found with ID: " + id);
    }

    repository.deleteById(id);

    return "Student deleted successfully.";
}
}
