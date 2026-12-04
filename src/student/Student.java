package student;

public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount = 0;
    public Student(int id, String name){
        this(id,name,0.0,0.0);
    }
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public static void setStudentCount(int studentCount) {
        Student.studentCount = studentCount;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade < 0 || mathGrade > 100) {
            System.out.println("Invalid math grade (" + mathGrade + "). Must be between 0 and 100. Keeping previous value.");
            return;
        }
        this.mathGrade = mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade < 0 || scienceGrade > 100) {
            System.out.println("Invalid science grade (" + scienceGrade + "). Must be between 0 and 100. Keeping previous value.");
            return;
        }
        this.scienceGrade = scienceGrade;
    }
    public double getAverage() {
        return (mathGrade + scienceGrade) / 2.0;
    }

    public String getStatus() {
        return getAverage() >= 60.0 ? "Pass" : "Fail";
    }

    public void displayInfo() {
        System.out.printf("ID: %d | Name: %s | Math: %.2f | Science: %.2f | Average: %.2f | Status: %s%n",
                id, name, mathGrade, scienceGrade, getAverage(), getStatus());
    }
}
