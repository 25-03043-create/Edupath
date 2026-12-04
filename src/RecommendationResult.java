package edupath;

public class RecommendationResult {
    private final CollegeProgram program;
    private final double interestScore;
    private final double skillScore;
    private final double subjectScore;
    private final double gradeScore;
    private final double strandScore;
    private final double totalScore;

    public RecommendationResult(CollegeProgram program, double interestScore,
            double skillScore, double subjectScore, double gradeScore,
            double strandScore, double totalScore) {
        this.program = program;
        this.interestScore = interestScore;
        this.skillScore = skillScore;
        this.subjectScore = subjectScore;
        this.gradeScore = gradeScore;
        this.strandScore = strandScore;
        this.totalScore = totalScore;
    }

    public CollegeProgram getProgram() { return program; }
    public double getInterestScore() { return interestScore; }
    public double getSkillScore() { return skillScore; }
    public double getSubjectScore() { return subjectScore; }
    public double getGradeScore() { return gradeScore; }
    public double getStrandScore() { return strandScore; }
    public double getTotalScore() { return totalScore; }
}
