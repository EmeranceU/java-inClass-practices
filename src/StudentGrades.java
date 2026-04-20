public class StudentGrades {
    static double calculateAverage(double assignmentScore, double midtermScore, double finalExamScore) {
        return (assignmentScore + midtermScore + finalExamScore) / 3;
    }
    static String grade(double averageScore) {
        if (averageScore >= 90) {
            return "A";
        } else if (averageScore >= 80) {
            return "B";
        } else if (averageScore >= 70) {
            return "C";
        } else if (averageScore >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        double assignmentScore = 30;
        double midtermScore = 40;
        double finalExamScore = 47;
        if (assignmentScore < 0 || assignmentScore > 100 ||
                midtermScore < 0 || midtermScore > 100 ||
                finalExamScore < 0 || finalExamScore > 100) {

            System.out.println("Error: Scores must be between 0 and 100.");
        }else{
            double averageScore = calculateAverage(assignmentScore, midtermScore, finalExamScore);
            String grade = grade(averageScore);
            System.out.println("Assignment : " + assignmentScore);
            System.out.println("Midterm : " + midtermScore);
            System.out.println("Final Exam : " + finalExamScore);
            System.out.println("Average : " + averageScore);
            System.out.println(" Grade: " + grade);
        }
    }}