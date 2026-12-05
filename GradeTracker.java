public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Mamoon Siraj", "24P-3096", new double[]{92, 88, 95}),
            new Student("Ali Khan", "24P-3012", new double[]{78, 84, 80}),
            new Student("Sara Ahmed", "24P-3045", new double[]{85, 90, 89})
        };

        for (Student s : students) {
            System.out.printf("%s (%s) - Average: %.2f%n", s.getName(), s.getRollNumber(), s.average());
        }
    }
}
