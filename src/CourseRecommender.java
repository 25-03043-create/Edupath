package edupath;

import java.util.List;

/** Concrete rule-based recommender. Delegates to the unchanged legacy engine. */
public class CourseRecommender extends Recommendation {
    private final RecommendationEngine engine;

    public CourseRecommender(Student student) {
        super(student);
        this.engine = new RecommendationEngine();
    }

    @Override
    public List<RecommendationResult> generateRecommendations() {
        List<RecommendationResult> results = engine.recommend(getStudent());
        setMatchedCourses(results);
        return getMatchedCourses();
    }
}
