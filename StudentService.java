import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    } 

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    public boolean updateStudent(int id, String newName, int newAge, String newGrade) {
        Student s = searchById(id);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            s.setGrade(newGrade);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        Student s = searchById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
}