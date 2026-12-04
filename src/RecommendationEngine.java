package edupath;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class RecommendationEngine {
    // Proposed weights: interests 30%, skills 25%, favorite subjects 20%,
    // relevant academic grades 15%, and SHS strand alignment 10%.
    public List<RecommendationResult> recommend(Student student) {
        List<RecommendationResult> results = new ArrayList<>();

        for (CollegeProgram program : ProgramRepository.getPrograms()) {
            double interest = matchScore(student.getInterests(), program.getInterests());
            double skill = matchScore(student.getSkills(), program.getSkills());
            double subject = matchScore(student.getFavoriteSubjects(), program.getSubjects());
            double grades = gradeScore(student, program);
            double strand = program.getRelatedStrands().contains(student.getStrand()) ? 100.0 : 60.0;

            double total = interest * 0.30
                         + skill * 0.25
                         + subject * 0.20
                         + grades * 0.15
                         + strand * 0.10;

            results.add(new RecommendationResult(program, interest, skill,
                    subject, grades, strand, total));
        }

        results.sort(Comparator.comparingDouble(RecommendationResult::getTotalScore).reversed());
        return results.subList(0, Math.min(3, results.size()));
    }

    // Percentage of a program's relevant tags that match the student's selections.
    private double matchScore(Set<String> selected, Set<String> relevant) {
        if (selected.isEmpty() || relevant.isEmpty()) return 0.0;
        long matches = relevant.stream().filter(selected::contains).count();
        return (matches * 100.0) / relevant.size();
    }

    // Average of the student's grades in subjects relevant to this program.
    // This is a compatibility indicator, not an admission cutoff.
    private double gradeScore(Student student, CollegeProgram program) {
        double total = 0.0;
        int count = 0;
        for (String subject : program.getGradeSubjects()) {
            Double grade = student.getGrades().get(subject);
            if (grade != null) {
                total += grade;
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }
}
