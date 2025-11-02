/**
 * 1. Base class Student with properties for name and roll number. 
 */
class Student {
    String name;
    int rollNo;

    // Constructor to initialize properties
    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Method to display student details
    public void displayDetails() {
        System.out.println("Name: " + this.name);
        System.out.println("Roll No: " + this.rollNo);
    }
}

/**
 * 2. BCAStudent class inherits from Student and adds a semester property. 
 */
class BCAStudent extends Student {
    int semester;

    // Constructor to initialize all properties, including the parent's
    public BCAStudent(String name, int rollNo, int semester) {
        super(name, rollNo); // Call the constructor of the parent class (Student)
        this.semester = semester;
    }

    // Override the displayDetails method to include the semester
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call the parent class's method first
        System.out.println("Semester: " + this.semester);
    }
}

public class CoreJavaDemo {
    public static void main(String[] args) { 
        String Pratyaksh_assignmentInfo = "Assignment by Pratyaksh";
        System.out.println(Pratyaksh_assignmentInfo);
        System.out.println("=====================================");


        // 3. Create an array of 3 BCAStudent objects.
        BCAStudent[] students = new BCAStudent[3];

        // Initialize the objects in the array
        students[0] = new BCAStudent("Priya Singh", 101, 5);
        students[1] = new BCAStudent("Rahul Kumar", 102, 5);
        students[2] = new BCAStudent("Anjali Gupta", 103, 5);

        System.out.println("--- All Student Details ---");
        // 4. Use a for loop to print the details of all students.
        for (BCAStudent student : students) {
            student.displayDetails();
            System.out.println("--------------------");
        }

        // 5. Demonstrate exception handling with a try-catch block.
        System.out.println("\n--- Demonstrating Exception Handling ---");
        try {
            System.out.println("Attempting to access an invalid array index (students[3])...");
            // This line will cause an ArrayIndexOutOfBoundsException because the array size is 3 (indices 0, 1, 2).
            students[3].displayDetails();
        } catch (ArrayIndexOutOfBoundsException e) {
            // This block executes if the exception occurs.
            System.err.println("Exception Caught: " + e.getMessage());
            System.err.println("Error: The student array does not have an element at that index.");
        }
    }
}