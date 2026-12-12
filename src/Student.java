public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        gpa = 0.0;
        credits = 0;
    }

    public void addCredits(int c) {
        if (c > 0) {
            credits = credits + c;
        } else {
            System.out.println("Error");
        }
    }

    public void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            gpa = newGPA;
        } else {
            System.out.println("Error");
        }
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Error");
        }
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Error");
        }
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return "Student{name=" + name + ", id=" + id + ", major=" + major + ", gpa=" + gpa + ", credits=" + credits + "}";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }
    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }
}