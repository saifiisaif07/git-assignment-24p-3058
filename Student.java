public class Student {
    private String name;
    private String rollNumber;
    private double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average() {
        if (marks == null || marks.length == 0) {
            return 0.0;
        }

        double total = 0.0;
        for (double mark : marks) {
            total += mark;
        }
        return total / marks.length;
    }

    public char grade() {
        double avg = average();
        if (avg >= 90) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 60) {
            return 'C';
        }
        return 'F';
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }
}
