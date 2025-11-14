package demo.dao;

import demo.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentFileDao {

    private String filePath = "D:/students.txt"; // thi thì đặt đường dẫn ngắn, dễ nhớ

    public void saveToTxt(List<Student> students) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Student s : students) {
                // format: id;name;email;score
                bw.write(s.getId() + ";" + s.getName() + ";" + s.getEmail() + ";" + s.getScore());
                bw.newLine();
            }
        }
    }

    public List<Student> loadFromTxt() throws IOException {
        List<Student> result = new ArrayList<>();
        File f = new File(filePath);
        if (!f.exists()) return result;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String email = parts[2];
                    double score = Double.parseDouble(parts[3]);
                    result.add(new Student(id, name, email, score));
                }
            }
        }
        return result;
    }
}
