public class Main {
    public static void main(String[] args) {
        // Part 1: create students and change their GPA and credits
        Student s1 = new Student("Ivan Petrov", 230101, "Big Data Analysis");
        Student s2 = new Student("Oleg Necolayich", 230102, "Cybersecurity");
        Student s3 = new Student("Alexandr Andreyich", 230103, "Software Engineering");

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.1);
        s2.addCredits(45);

        s3.updateGPA(3.6);
        s3.addCredits(24);
        // print students using toString()
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        // create a course and add students (index 3 stays empty)
        Course oop = new Course("Object-Oriented Programming", "Ms. Aidana Aidynkyzy", 4);

        oop.addStudent(s1, 0);
        oop.addStudent(s2, 1);
        oop.addStudent(s3, 2);

        System.out.println(oop);
        System.out.println("Highest-credit student: " + oop.highestCreditStudent());
        System.out.println("Average GPA: " + oop.courseAverageGPA());
        // Part 2: array of five students
        Student[] group = new Student[5];
        group[0] = new Student("Aigerim Sadykova", 230201, "Big Data Analysis");
        group[1] = new Student("Dana Karimova", 230202, "Big Data Analysis");
        group[2] = new Student("Timur Zhaksylykov", 230203, "Big Data Analysis");
        group[3] = new Student("Alikhan Nurlanov", 230204, "Big Data Analysis");
        group[4] = new Student("Yerlan Mukhametov", 230205, "Big Data Analysis");

        group[0].updateGPA(3.9);
        group[0].addCredits(36);

        group[1].updateGPA(3.2);
        group[1].addCredits(30);

        group[2].updateGPA(2.75);
        group[2].addCredits(24);

        group[3].updateGPA(3.5);
        group[3].addCredits(42);

        group[4].updateGPA(3.65);
        group[4].addCredits(33);

        // process the array with static methods
        System.out.println("Top student: " + getTopStudent(group));
        System.out.println("Honors students: " + countHonors(group));
        System.out.println("Total credits: " + totalCredits(group));
    }

    // returns the student with the highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && (top == null || arr[i].getGpa() > top.getGpa())) {
                top = arr[i];
            }
        }
        return top;
    }
    // counts students with GPA 3.5 or higher
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }
    // returns the sum of credits of all students
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total = total + arr[i].getCredits();
            }
        }
        return total;
    }
}