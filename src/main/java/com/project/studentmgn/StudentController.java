package com.project.studentmgn;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Service
@RestController
@RequestMapping("/students")


public class StudentController {
    private final StudentService service;

public StudentController(StudentService service) {
    this.service = service;
}

// ==========================================
// API 1 - Add Single Student
// POST /students
// ==========================================
@PostMapping
public Student addStudent(@RequestBody Student student) {
    return service.addStudent(student);
}

// ==========================================
// API 2 - Add Multiple Students
// POST /students/bulk
// ==========================================
@PostMapping("/bulk")
public List<Student> addStudents(@RequestBody List<Student> students) {
    return service.addStudents(students);
}

// ==========================================
// API 3 - Get All Students
// GET /students
// ==========================================
@GetMapping
public List<Student> getAllStudents() {
    return service.getAllStudents();
}

// ==========================================
// API 4 - Get Student By ID
// GET /students/{id}
// ==========================================
@GetMapping("/{id}")
public Student getStudentById(@PathVariable Long id) {
    return service.getStudentById(id);
}

// ==========================================
// API 5 - Update Student
// PUT /students/{id}
// ==========================================
@PutMapping("/{id}")
public Student updateStudent(@PathVariable Long id,
                             @RequestBody Student student) {
    return service.updateStudent(id, student);
}

// ==========================================
// API 6 - Update Marks
// PATCH /students/{id}/marks
// ==========================================
@PatchMapping("/{id}/marks")
public Student updateMarks(@PathVariable Long id,
                           @RequestParam Double marks) {
    return service.updateMarks(id, marks);
}

// ==========================================
// API 7 - Update Attendance
// PATCH /students/{id}/attendance
// ==========================================
@PatchMapping("/{id}/attendance")
public Student updateAttendance(@PathVariable Long id,
                                @RequestParam Double attendance) {
    return service.updateAttendance(id, attendance);
}

// ==========================================
// API 8 - Update Status
// PATCH /students/{id}/status
// ==========================================
@PatchMapping("/{id}/status")
public Student updateStatus(@PathVariable Long id,
                            @RequestParam String status) {
    return service.updateStatus(id, status);
}

// ==========================================
// API 9 - Update Fees
// PATCH /students/{id}/fees
// ==========================================
@PatchMapping("/{id}/fees")
public Student updateFees(@PathVariable Long id,
                          @RequestParam Boolean feesPaid) {
    return service.updateFees(id, feesPaid);
}

// ==========================================
// API 10 - Delete Student
// DELETE /students/{id}
// ==========================================
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable Long id) {
    return service.deleteStudent(id);
}
    
}
