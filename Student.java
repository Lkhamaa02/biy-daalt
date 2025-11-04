package registration;

import java.util.ArrayList;

public class Student {
    public String code;
    public ArrayList<Lesson> lessons = new ArrayList<>();

    public Student(String code) {
        this.code = code;
    }

    public void addLesson(Lesson l) {
        lessons.add(l);
    }

    public float getGPA() {
        if (lessons.isEmpty()) return 0;
        float total = 0;
        for (Lesson l : lessons) {
            total += l.toGPA();
        }
        return total / lessons.size();
    }

    public long getFailCount() {
        return lessons.stream().filter(l -> l.toGPA() == 0.0f).count();
    }

    @Override
    public String toString() {
        return code + " | GPA: " + String.format("%.2f", getGPA());
    }
}
