public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int capacity) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be null or empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be null or empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Course capacity must be greater than 0.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[capacity];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be null or empty.");
        }
        this.courseName = courseName.trim();
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be null or empty.");
        }
        this.instructor = instructor.trim();
    }

    public Student[] getStudents() {
        return students;
    }

    public boolean addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            System.out.println("Error: Index " + index + " is out of bounds for course '" + courseName + "'.");
            return false;
        }
        if (s == null) {
            System.out.println("Error: Cannot add a null Student at index " + index + ".");
            return false;
        }
        students[index] = s;
        return true;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student topStudent = null;

        for (Student s : students) {
            if (s != null) {
                if (topStudent == null || s.getCredits() > topStudent.getCredits()) {
                    topStudent = s;
                }
            }
        }

        return topStudent;
    }

    private int countEnrolledStudents() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return String.format(
                "Course[courseName=%s, instructor=%s, enrolled=%d/%d, averageGPA=%.2f]",
                courseName, instructor, countEnrolledStudents(), students.length, courseAverageGPA()
        );
    }
}
