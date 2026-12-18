
import java.util.ArrayList;
import java.util.HashMap;

// Student class
class StudentData {

    int id;
    String name;
    int age;
    String course;
    double marks;

    // Constructor
    StudentData(int id, String name, int age, String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }
}

// Main class matching filename Student.java
public class Student {

    public static void main(String[] args) {

        // ArrayList
        ArrayList<StudentData> studentList = new ArrayList<>();

        // Normal HashMap
        HashMap<Integer, String> studentNames = new HashMap<>();

        // Nested HashMap
        HashMap<Integer, HashMap<String, Object>> studentDetails
                = new HashMap<>();

        // Create objects
        StudentData s1 = new StudentData(101, "Rahul", 21, "Java", 85);
        StudentData s2 = new StudentData(102, "Amit", 22, "Python", 90);

        // Add to ArrayList
        studentList.add(s1);
        studentList.add(s2);

        // Add to HashMap
        studentNames.put(101, "Rahul");
        studentNames.put(102, "Amit");

        // Rahul details
        HashMap<String, Object> details1 = new HashMap<>();
        details1.put("name", "Rahul");
        details1.put("age", 21);
        details1.put("course", "Java");
        details1.put("marks", 85);

        studentDetails.put(101, details1);

        // Amit details
        HashMap<String, Object> details2 = new HashMap<>();
        details2.put("name", "Amit");
        details2.put("age", 22);
        details2.put("course", "Python");
        details2.put("marks", 90);

        studentDetails.put(102, details2);

        // Display ArrayList
        System.out.println("===== ARRAYLIST =====");

        for (StudentData s : studentList) {
            System.out.println(s.id + " " + s.name + " "
                    + s.age + " " + s.course + " " + s.marks);
        }

        // Display HashMap
        System.out.println("\n===== HASHMAP =====");
        System.out.println(studentNames);

        // Display Nested HashMap
        System.out.println("\n===== NESTED HASHMAP =====");
        System.out.println(studentDetails);

        // Access data
        System.out.println("\n===== ACCESS DATA =====");

        System.out.println("Student Name: " + studentNames.get(101));

        System.out.println("Rahul's Course: "
                + studentDetails.get(101).get("course"));

        System.out.println("Rahul's Marks: "
                + studentDetails.get(101).get("marks"));

        // Update data
        System.out.println("\n===== UPDATE =====");

        studentDetails.get(101).put("marks", 95);
        s1.marks = 95;

        System.out.println("Updated Marks: "
                + studentDetails.get(101).get("marks"));

        // Delete data
        System.out.println("\n===== DELETE =====");

        studentList.remove(s2);
        studentNames.remove(102);
        studentDetails.remove(102);

        System.out.println("Amit's Record Deleted!");

        System.out.println("Remaining Students: "
                + studentList.size());
    }
}
