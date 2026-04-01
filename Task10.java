package Lab09_Tasks;

interface Assignment {
    void conductAssignment();
}

interface Quiz {
    void conductQuiz();
}

abstract class Courses {
    String courseName;

    Courses(String courseName) {
        this.courseName = courseName;
    }

    abstract void startCourse();
}

class ProgrammingCourse extends Courses implements Assignment, Quiz {

    ProgrammingCourse(String courseName) {
        super(courseName);
    }

    @Override
    void startCourse() {
        System.out.println(courseName + " has started with coding sessions.");
    }

    @Override
    public void conductAssignment() {
        System.out.println("Programming assignment given.");
    }

    @Override
    public void conductQuiz() {
        System.out.println("Programming quiz conducted.");
    }
}

class Main10 {
    public static void main(String[] args) {

        Courses course = new ProgrammingCourse("OOP");

        course.startCourse();

        ProgrammingCourse pc = (ProgrammingCourse) course;
        pc.conductAssignment();
        pc.conductQuiz();

        Courses guestCourse = new Courses("Guest Lecture") {
            @Override
            void startCourse() {
                System.out.println("Guest instructor teaching one-time session.");
            }
        };

        guestCourse.startCourse();
    }
}