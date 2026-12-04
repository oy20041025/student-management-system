import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GradeManager {
    private List<Student> studentList;

    public GradeManager() {
        studentList = new ArrayList<>();
    }

    // add student
    public void addStudent(Student student) {
        studentList.add(student);
    }

    // find student by id
    public Optional<Student> findStudentById(String id) {
        return studentList.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst();
    }

    // update score
    public boolean updateScore(String id, int newScore) {
        Optional<Student> target = findStudentById(id);
        if (target.isPresent()) {
            target.get().setScore(newScore);
            return true;
        }
        return false;
    }

    // delete student
    public boolean deleteStudent(String id) {
        Optional<Student> target = findStudentById(id);
        if (target.isPresent()) {
            studentList.remove(target.get());
            return true;
        }
        return false;
    }

    // show all students
    public List<Student> getAllStudents() {
        return studentList;
    }

    // calculate average score
    public double getAverageScore() {
        if (studentList.isEmpty()) return 0.0;
        int sum = 0;
        for (Student s : studentList) {
            sum += s.getScore();
        }
        return (double) sum / studentList.size();
    }
}