public class main {
    private String name;
    private double[] grades;

    public static void main(String[] args) {
        double[] grades = {85.5, 92.0, 78.5, 96.0, 88.5};
        main student = new main("John Doe", grades);
        student.displayReport();
    }

    public main(String name, double[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double calculateAverage() {
        double sum = 0;

        for (double grade : grades) {
            sum += grade;
        }

        return sum / grades.length;
    }

    public String getLetterGrade() {
        double average = calculateAverage();

        if (average >= 90)
            return "A";
        else if (average >= 80)
            return "B";
        else if (average >= 70)
            return "C";
        else if (average >= 60)
            return "D";
        else
            return "F";
    }

    public void displayReport() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + getLetterGrade());
    }
}