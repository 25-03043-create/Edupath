package edupath;

import java.util.ArrayList;
import java.util.List;

/** Defines the common recommendation workflow. */
public abstract class Recommendation {
    private final Student student;
    private List<RecommendationResult> matchedCourses = new ArrayList<>();

    protected Recommendation(Student student) {
        if (student == null) throw new IllegalArgumentException("Student is required.");
        this.student = student;
    }

    public Student getStudent() { return student; }
    public List<RecommendationResult> getMatchedCourses() { return List.copyOf(matchedCourses); }
    protected void setMatchedCourses(List<RecommendationResult> courses) {
        matchedCourses = new ArrayList<>(courses);
    }
    public abstract List<RecommendationResult> generateRecommendations();
}
