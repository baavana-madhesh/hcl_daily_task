
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        List<Student> students = List.of(
            new Student(101, "Arun", "CSE", 6, 85, 90, 80),
            new Student(102, "Priya", "IT", 6, 78, 82, 88),
            new Student(103, "Karthik", "ECE", 5, 65, 70, 72),
            new Student(104, "Divya", "CSE", 6, 92, 95, 90),
            new Student(105, "Rahul", "IT", 5, 55, 60, 65),
            new Student(106, "Sneha", "ECE", 6, 88, 84, 91),
            new Student(107, "Vijay", "CSE", 5, 72, 75, 78),
            new Student(108, "Meena", "EEE", 6, 95, 93, 97),
            new Student(109, "Ajay", "IT", 6, 68, 74, 70),
            new Student(110, "Nisha", "EEE", 5, 82, 89, 85)
        );

        System.out.println("Total Students: " + students.size());

        System.out.println("\n========== ALL STUDENT DETAILS ==========");

        students.forEach(student -> {
            System.out.println("Student ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Semester: " + student.getSemester());
            System.out.println("Total Marks: " + student.getTotal());
            System.out.println("Percentage: " + student.getPercentage() + "%");
            System.out.println();
        });

        System.out.println("\n========== STUDENTS SCORING ABOVE 75% ==========");

        Predicate<Student> above75 =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(above75)
                .forEach(student ->
                    System.out.println(
                        student.getName() + " - " +
                        student.getPercentage() + "%"
                    )
                );

        System.out.println("\n========== AVERAGE MARKS ==========");

        OptionalDouble averageMarks = students.stream()
                .mapToDouble(Student::getTotal)
                .average();

        System.out.println(
                "Average Total Marks: " +
                averageMarks.orElse(0.0)
        );

        System.out.println("\n========== TOPPER ==========");

        Comparator<Student> compareMarks =
                Comparator.comparingDouble(Student::getTotal);

        Optional<Student> topper = students.stream()
                .max(compareMarks);

        topper.ifPresentOrElse(
                student -> {
                    System.out.println("Topper Name: " + student.getName());
                    System.out.println("Department: " + student.getDepartment());
                    System.out.println("Total Marks: " + student.getTotal());
                    System.out.println("Percentage: " + student.getPercentage() + "%");
                },
                () -> System.out.println("No student records available.")
        );

        System.out.println("\n========== DEPARTMENT-WISE GROUPING ==========");

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getDepartment));

        departmentGroups.forEach((department, studentList) -> {
            System.out.println("\nDepartment: " + department);

            studentList.forEach(student ->
                    System.out.println(
                            student.getName() + " - " + student.getTotal()
                    )
            );
        });

        System.out.println("\n========== STUDENTS SORTED BY TOTAL MARKS ==========");

        Comparator<Student> sortMarks =
                Comparator.comparingDouble(Student::getTotal).reversed();

        students.stream()
                .sorted(sortMarks)
                .forEach(student ->
                    System.out.println(
                        student.getName() + " - " + student.getTotal()
                    )
                );

        System.out.println("\n========== TOP 3 STUDENTS ==========");

        students.stream()
                .sorted(sortMarks)
                .limit(3)
                .forEach(student ->
                    System.out.println(
                        student.getName() + " - " + student.getTotal()
                    )
                );

        System.out.println("\n========== STUDENT SEARCH ==========");

        int searchId = 105;

        Optional<Student> searchedStudent = students.stream()
                .filter(student -> student.getId() == searchId)
                .findFirst();

        searchedStudent.ifPresentOrElse(
                student -> {
                    System.out.println("Student Found!");
                    System.out.println("ID: " + student.getId());
                    System.out.println("Name: " + student.getName());
                    System.out.println("Department: " + student.getDepartment());
                    System.out.println("Total Marks: " + student.getTotal());
                },
                () -> System.out.println(
                        "Student with ID " + searchId + " not found."
                )
        );

        System.out.println("\n========== DEPARTMENT PERFORMANCE STATISTICS ==========");

        Map<String, DoubleSummaryStatistics> departmentStats =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                TreeMap::new,
                                Collectors.summarizingDouble(Student::getTotal)
                        ));

        departmentStats.forEach((department, stats) -> {
            System.out.println("\nDepartment: " + department);
            System.out.println("Number of Students: " + stats.getCount());
            System.out.println("Average Marks: " + stats.getAverage());
            System.out.println("Highest Marks: " + stats.getMax());
        });

        System.out.println("\n========== ASYNCHRONOUS PERFORMANCE REPORT ==========");

        CompletableFuture<String> reportFuture =
                CompletableFuture.supplyAsync(
                        () -> generateDepartmentReport(departmentStats)
                );

        System.out.println(reportFuture.join());

        System.out.println("\n========== APPLICATION COMPLETED ==========");
    }

    public static String generateDepartmentReport(
            Map<String, DoubleSummaryStatistics> departmentStats) {

        StringBuilder report = new StringBuilder();

        report.append("DEPARTMENT-WISE PERFORMANCE REPORT\n");

        departmentStats.forEach((department, stats) -> {
            report.append("\nDepartment: ").append(department);
            report.append("\nStudent Count: ").append(stats.getCount());
            report.append("\nAverage Marks: ").append(stats.getAverage());
            report.append("\nHighest Marks: ").append(stats.getMax());
            report.append("\n------------------------------");
        });

        return report.toString();
    }
}
