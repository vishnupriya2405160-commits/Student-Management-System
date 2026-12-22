
import java.util.*;
import java.io.*;

class studManager {

    ArrayList<student> students = new ArrayList<>();

    // ADD STUDENT
    public void addStudent(student s) {

        for (student st : students) {
            if (st.getId() == s.getId()) {
                System.out.println("ID already exists!");
                return;
            }
        }

        students.add(s);
        System.out.println("Student added successfully!");
    }

    // DISPLAY STUDENTS
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No records found!");
            return;
        }

        for (student s : students) {
            s.display();
            System.out.println("----------------");
        }
    }

    // SEARCH STUDENT
    public void searchStudent(int id) {

        for (student s : students) {

            if (s.getId() == id) {
                System.out.println("Student found!");
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // UPDATE STUDENT
    public void updateStudent(int id, String name,
            int age, String dept, double marks) {

        for (student s : students) {

            if (s.getId() == id) {

                s.setName(name);
                s.setAge(age);
                s.setDepartment(dept);
                s.setMarks(marks);

                System.out.println("Updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // DELETE STUDENT
    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {

                students.remove(i);
                System.out.println("Deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // SORT STUDENTS
    public void sortStudents() {

        Collections.sort(students,
            Comparator.comparingDouble(student::getMarks));

        System.out.println("Sorted by marks!");
    }

    // SAVE TO FILE
    public void saveToFile() {

        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter("Stud.text"))) {

            for (student s : students) {

                bw.write(s.getId() + "," +
                         s.getName() + "," +
                         s.getAge() + "," +
                         s.getDepartment() + "," +
                         s.getMarks());

                bw.newLine();
            }

            System.out.println("File saved successfully!");

        }
        catch (IOException e) {
            System.out.println("File writing error!");
        }
    }

    // LOAD FROM FILE
    public void loadFromFile() {

        File file = new File("Stud.text");

        if (!file.exists()) {
            System.out.println("New student database created.");
            return;
        }

        try (BufferedReader br =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String dept = data[3];
                double marks = Double.parseDouble(data[4]);

                student s = new student(
                    id, name, age, dept, marks
                );

                students.add(s);
            }

            System.out.println("Records loaded successfully!");

        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Error reading student file!");
        }
    }

    // STREAMS AND LAMBDA
    public void displayTopStudents() {

        students.stream()
            .filter(s -> s.getMarks() >= 90)
            .forEach(s -> s.display());
    }
}
