public class GradeTracker {
    public static void main(String[] args) {
        Student ali = new Student("Ali", "24P-1001", new double[]{85, 90, 88});
        Student sara = new Student("Sara", "24P-1002", new double[]{78, 82, 80});
        Student hamza = new Student("Hamza", "24P-1003", new double[]{92, 95, 91});

        System.out.println(ali.getName() + " average: " + ali.average());
        System.out.println(sara.getName() + " average: " + sara.average());
        System.out.println(hamza.getName() + " average: " + hamza.average());
    }
}
