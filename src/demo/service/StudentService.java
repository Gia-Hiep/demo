package demo.service;

import demo.model.Student;

import java.io.IOException;
import java.util.List;

public interface StudentService {
    List<Student> getAllFromDb();
    void addStudent(Student s);
    void saveAllToTxt() throws IOException;
    void loadFromTxtToDb() throws IOException;
}
