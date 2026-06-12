import java.io.*;
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "data/students.txt";

    public StudentManager() {
        loadStudents();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveStudents();
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(String keyword) {

        for (Student s : students) {

            if (s.getStudentId().equalsIgnoreCase(keyword) ||
                    s.getName().equalsIgnoreCase(keyword)) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(String id) {

        Student s = searchStudent(id);

        if (s != null) {
            students.remove(s);
            saveStudents();
            return true;
        }

        return false;
    }

    public boolean updateStudent(String id,
                                 String name,
                                 int age,
                                 double grade,
                                 String contact) {

        Student s = searchStudent(id);

        if (s != null) {

            s.setName(name);
            s.setAge(age);
            s.setGrade(grade);
            s.setContact(contact);

            saveStudents();
            return true;
        }

        return false;
    }

    private void saveStudents() {

        try {

            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdir();
            }

            PrintWriter writer =
                    new PrintWriter(new FileWriter(FILE_NAME));

            for (Student s : students) {
                writer.println(s);
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadStudents() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                students.add(new Student(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]),
                        data[4]
                ));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading students.");
        }
    }
}