import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student Grade Tracker (console-based)
 * - Stores students and their scores in ArrayLists
 * - Calculates average, highest and lowest scores
 * - Prints a summary report of all students
 */
public class StudentGradeTracker {

    // ---------- Student model ----------
    static class Student {
        private final String name;
        private final ArrayList<Double> scores = new ArrayList<>();

        Student(String name) {
            this.name = name;
        }

        String getName() { return name; }
        ArrayList<Double> getScores() { return scores; }

        void addScore(double score) { scores.add(score); }

        boolean hasScores() { return !scores.isEmpty(); }

        double getAverage() {
            if (scores.isEmpty()) return 0;
            double sum = 0;
            for (double s : scores) sum += s;
            return sum / scores.size();
        }

        double getHighest() {
            double max = scores.get(0);
            for (double s : scores) if (s > max) max = s;
            return max;
        }

        double getLowest() {
            double min = scores.get(0);
            for (double s : scores) if (s < min) min = s;
            return min;
        }

        String getLetterGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A";
            if (avg >= 80) return "B";
            if (avg >= 70) return "C";
            if (avg >= 60) return "D";
            return "F";
        }
    }

    // ---------- Data and input ----------
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ", 0, 6);
            System.out.println();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addScores();
                case 3 -> viewStudent();
                case 4 -> printSummaryReport();
                case 5 -> printClassStatistics();
                case 6 -> removeStudent();
                case 0 -> System.out.println("Goodbye!");
            }
            System.out.println();
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("=========== STUDENT GRADE TRACKER ===========");
        System.out.println(" 1. Add a student");
        System.out.println(" 2. Add scores to a student");
        System.out.println(" 3. View one student's details");
        System.out.println(" 4. Summary report of all students");
        System.out.println(" 5. Class statistics (average / highest / lowest)");
        System.out.println(" 6. Remove a student");
        System.out.println(" 0. Exit");
        System.out.println("=============================================");
    }

    // ---------- Menu actions ----------
    private static void addStudent() {
        System.out.print("Student name: ");
        String name = in.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        if (findStudent(name) != null) {
            System.out.println("A student with that name already exists.");
            return;
        }
        Student s = new Student(name);
        students.add(s);
        System.out.println("Student added. Enter their scores (type -1 to finish):");
        readScoresInto(s);
    }

    private static void addScores() {
        Student s = chooseStudent();
        if (s == null) return;
        System.out.println("Enter scores for " + s.getName() + " (type -1 to finish):");
        readScoresInto(s);
    }

    private static void viewStudent() {
        Student s = chooseStudent();
        if (s == null) return;

        System.out.println("Name   : " + s.getName());
        if (!s.hasScores()) {
            System.out.println("Scores : (none recorded)");
            return;
        }
        System.out.println("Scores : " + s.getScores());
        System.out.printf("Average: %.2f%n", s.getAverage());
        System.out.printf("Highest: %.2f%n", s.getHighest());
        System.out.printf("Lowest : %.2f%n", s.getLowest());
        System.out.println("Grade  : " + s.getLetterGrade());
    }

    private static void printSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        String line = "-".repeat(66);
        System.out.println("                 STUDENT SUMMARY REPORT");
        System.out.println(line);
        System.out.printf("%-18s %6s %9s %9s %9s %6s%n",
                "Name", "Count", "Average", "Highest", "Lowest", "Grade");
        System.out.println(line);
        for (Student s : students) {
            if (s.hasScores()) {
                System.out.printf("%-18s %6d %9.2f %9.2f %9.2f %6s%n",
                        s.getName(), s.getScores().size(), s.getAverage(),
                        s.getHighest(), s.getLowest(), s.getLetterGrade());
            } else {
                System.out.printf("%-18s %6d %9s %9s %9s %6s%n",
                        s.getName(), 0, "-", "-", "-", "-");
            }
        }
        System.out.println(line);
        System.out.println("Total students: " + students.size());
    }

    private static void printClassStatistics() {
        double sum = 0;
        int count = 0;
        Student topStudent = null, bottomStudent = null;
        double highest = Double.NEGATIVE_INFINITY, lowest = Double.POSITIVE_INFINITY;
        String highName = "", lowName = "";

        for (Student s : students) {
            if (!s.hasScores()) continue;
            for (double score : s.getScores()) {
                sum += score;
                count++;
                if (score > highest) { highest = score; highName = s.getName(); }
                if (score < lowest)  { lowest = score;  lowName = s.getName(); }
            }
            if (topStudent == null || s.getAverage() > topStudent.getAverage()) topStudent = s;
            if (bottomStudent == null || s.getAverage() < bottomStudent.getAverage()) bottomStudent = s;
        }

        if (count == 0) {
            System.out.println("No scores recorded yet.");
            return;
        }
        System.out.println("CLASS STATISTICS");
        System.out.println("----------------");
        System.out.println("Total scores     : " + count);
        System.out.printf("Class average    : %.2f%n", sum / count);
        System.out.printf("Highest score    : %.2f (%s)%n", highest, highName);
        System.out.printf("Lowest score     : %.2f (%s)%n", lowest, lowName);
        System.out.printf("Top student      : %s (avg %.2f)%n", topStudent.getName(), topStudent.getAverage());
        System.out.printf("Lowest student   : %s (avg %.2f)%n", bottomStudent.getName(), bottomStudent.getAverage());
    }

    private static void removeStudent() {
        Student s = chooseStudent();
        if (s == null) return;
        students.remove(s);
        System.out.println("Removed " + s.getName() + ".");
    }

    // ---------- Helpers ----------
    private static Student chooseStudent() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return null;
        }
        System.out.print("Student name: ");
        String name = in.nextLine().trim();
        Student s = findStudent(name);
        if (s == null) System.out.println("Student not found.");
        return s;
    }

    private static Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    private static void readScoresInto(Student s) {
        while (true) {
            System.out.print("  Score (0-100, -1 to stop): ");
            String text = in.nextLine().trim();
            try {
                double value = Double.parseDouble(text);
                if (value == -1) break;
                if (value < 0 || value > 100) {
                    System.out.println("  Score must be between 0 and 100.");
                } else {
                    s.addScore(value);
                }
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(in.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) { }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }
}
