package demo.service;

import demo.dao.StudentDaoJdbc;
import demo.dao.StudentFileDao;
import demo.model.Student;

import java.io.IOException;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    private StudentDaoJdbc studentDao;
    private StudentFileDao studentFileDao = new StudentFileDao(); // đơn giản

    public void setStudentDao(StudentDaoJdbc studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public List<Student> getAllFromDb() {
        return studentDao.findAll();
    }

    @Override
    public void addStudent(Student s) {
        studentDao.insert(s);
    }

    @Override
    public void saveAllToTxt() throws IOException {
        List<Student> all = studentDao.findAll();
        studentFileDao.saveToTxt(all);
    }

    @Override
    public void loadFromTxtToDb() throws IOException {
        List<Student> fromFile = studentFileDao.loadFromTxt();
        for (Student s : fromFile) {
            studentDao.insert(s);
        }
    }
}
