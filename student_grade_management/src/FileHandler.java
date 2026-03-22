import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    public static void saveToFile(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("c:\\\\Users\\\\ASUS\\\\Desktop\\\\project\\\\student_grade_management\\\\student.txt"))) {
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving to file.");
            e.printStackTrace();
        }
    }
}
