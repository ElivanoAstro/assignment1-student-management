public class Course {
    private String courseName;
    private String instructor;
    // composition: the course contains an array of students
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        // create an empty array of the given size
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        // check that the index is inside the array
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error");
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            // skip empty places
            if (students[i] != null) {
                // avoid division by zero
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        } else {
            return sum / count;
        }
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            // skip empty places and keep the student with most credits
            if (students[i] != null && (best == null || students[i].getCredits() > best.getCredits())) {
                best = students[i];
            }
        }
        return best;
    }

    public String toString() {
        return "Course: " + courseName + ", instructor: " + instructor;
    }
}