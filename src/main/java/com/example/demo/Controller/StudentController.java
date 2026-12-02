
package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private ArrayList<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101, "Rahul", 21, "Male", "CSE", "rahul@gmail.com", 85.5));
        students.add(new Student(102, "Priya", 20, "Female", "ECE", "priya@gmail.com", 90.0));
        students.add(new Student(103, "Arun", 22, "Male", "CSE", "arun@gmail.com", 78.5));
        students.add(new Student(104, "Sneha", 21, "Female", "IT", "sneha@gmail.com", 95.0));
    }

    // Get all students
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Get student by ID
    @GetMapping("/id/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return "Student not found";
    }

    // Get students by department
    @GetMapping("/department")
    public List<Student> getByDepartment(@RequestParam String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }

    // Search students by name
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getStudentName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    // Filter students by marks
    @GetMapping("/filter")
    public List<Student> filterByMarks(@RequestParam double minMarks) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }
        return result;
    }

    // Add student and prevent duplicate ID
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }
        students.add(student);
        return "Student added successfully";
    }

    // Update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }

    // Challenge 1: Count students
    @GetMapping("/count")
    public String countStudents() {
        return "Total number of students: " + students.size();
    }

    // Challenge 2: Students with marks above 90
    @GetMapping("/highmarks")
    public List<Student> getStudentsAbove90() {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }
        return result;
    }

    // Challenge 3: Search by department and gender
    @GetMapping("/search/filter")
    public List<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department)
                    && s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }
        return result;
    }

    // Challenge 4: Student with highest marks
    @GetMapping("/topper")
    public Object getTopper() {
        if (students.isEmpty()) {
            return "No students available";
        }
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }
        return topper;
    }

    // Challenge 5: Average marks
    @GetMapping("/average")
    public String getAverageMarks() {
        if (students.isEmpty()) {
            return "No students available";
        }
        double total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        return "Average marks: " + (total / students.size());
    }
}
