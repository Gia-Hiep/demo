package demo.controller;

import demo.model.Student;
import demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    // setter để Spring inject
    @Autowired
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. Hiển thị danh sách
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllFromDb());
        return "list"; // /WEB-INF/views/list.jsp
    }

    // 2. Form thêm mới
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "form"; // /WEB-INF/views/form.jsp
    }

    // 3. Xử lý submit form
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.addStudent(student);
        // redirect về danh sách
        return "redirect:/students";
    }

    // 4. Lưu tất cả ra file txt
    @PostMapping("/save-to-file")
    public String saveToFile(Model model) {
        try {
            studentService.saveAllToTxt();
            model.addAttribute("message", "Saved to txt successfully!");
        } catch (IOException e) {
            model.addAttribute("message", "Error: " + e.getMessage());
        }
        model.addAttribute("students", studentService.getAllFromDb());
        return "list";
    }

    // 5. Load từ file txt vào DB
    @PostMapping("/load-from-file")
    public String loadFromFile(Model model) {
        try {
            studentService.loadFromTxtToDb();
            model.addAttribute("message", "Loaded from txt to DB successfully!");
        } catch (IOException e) {
            model.addAttribute("message", "Error: " + e.getMessage());
        }
        model.addAttribute("students", studentService.getAllFromDb());
        return "list";
    }
}
