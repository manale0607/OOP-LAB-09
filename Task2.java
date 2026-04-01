package Lab09_Tasks;

interface Recorded {
    default void playVideo() {
        System.out.println("Playing pre-recorded video...");
    }
}

interface Live {
    default void playVideo() {
        System.out.println("Streaming live video...");
    }
}

abstract class Course {
    protected String title;

    public Course(String title) {
        this.title = title;
    }

    public abstract void startSession();
}

class RecordedCourse extends Course implements Recorded {

    public RecordedCourse(String title) {
        super(title);
    }

    @Override
    public void startSession() {
        System.out.println("Starting recorded session: " + title);
    }
}

class LiveCourse extends Course implements Live {

    public LiveCourse(String title) {
        super(title);
    }

    @Override
    public void startSession() {
        System.out.println("Starting live session: " + title);
    }
}

class HybridCourse extends Course implements Recorded, Live {

    public HybridCourse(String title) {
        super(title);
    }

    @Override
    public void playVideo() {
        Recorded.super.playVideo();
        Live.super.playVideo();
    }

    @Override
    public void startSession() {
        System.out.println("Starting hybrid session: " + title);
    }
}

class Main2 {
    public static void main(String[] args) {

        RecordedCourse r = new RecordedCourse("Java Basics");
        LiveCourse l = new LiveCourse("Data Structures Live");
        HybridCourse h = new HybridCourse("OOP Hybrid");

        r.startSession();
        r.playVideo();
        System.out.println();

        l.startSession();
        l.playVideo();
        System.out.println();

        h.startSession();
        h.playVideo();
    }
}
