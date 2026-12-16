public class Main {
    public static void main(String[] args) {
        System.out.println("=== PART 1: Course & Student Management ===");

        Student s1 = new Student("Aruzhan Serik", "260101", "Data Analytics");
        Student s2 = new Student("Timur Akhmetov", "260102", "Computer Science");
        Student s3 = new Student("Dana Nurlan", "260103", "Software Engineering");
        Student s4 = new Student("Miras Kairat", "260104", "Information Systems");

        s1.updateGPA(3.85);
        s1.addCredits(30);

        s2.updateGPA(3.20);
        s2.addCredits(24);

        s3.updateGPA(3.92);
        s3.addCredits(36);

        s4.updateGPA(2.95);
        s4.addCredits(18);

        s4.addCredits(-5);
        s4.updateGPA(3.10);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. K. Omarov", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s1, 10);
        oopCourse.addStudent(null, 4);

        System.out.println("\nCourse Summary: " + oopCourse);
        System.out.printf("Course Average GPA: %.2f%n", oopCourse.courseAverageGPA());
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== PART 2: Student Array Processing ===");

        Student[] roster = {
                s1,
                s2,
                s3,
                s4,
                createStudent("Madina Tulegen", "260105", "Data Analytics", 3.60, 27),
                createStudent("Alihan Murat", "260106", "Cybersecurity", 3.45, 33)
        };

        Student topGpaStudent = getTopStudent(roster);
        int honorsCount = countHonors(roster);
        int totalEarnedCredits = totalCredits(roster);

        System.out.println("Highest GPA Student: " + topGpaStudent);
        System.out.println("Number of Honors Students (GPA >= 3.5): " + honorsCount);
        System.out.println("Total Credits Earned Across Roster: " + totalEarnedCredits);
    }

    private static Student createStudent(String name, String id, String major, double gpa, int credits) {
        Student student = new Student(name, id, major);
        student.updateGPA(gpa);
        student.addCredits(credits);
        return student;
    }

    static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student topStudent = null;
        for (Student s : arr) {
            if (s != null) {
                if (topStudent == null || s.getGpa() > topStudent.getGpa()) {
                    topStudent = s;
                }
            }
        }
        return topStudent;
    }

    static int countHonors(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}