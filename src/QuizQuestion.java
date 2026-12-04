package edupath;

/** A single multiple-choice question used by the Course Exploration Quiz. */
public final class QuizQuestion {
    private final String question;
    private final String[] choices;
    private final int correctAnswer;
    private final String explanation;

    public QuizQuestion(String question, String[] choices, int correctAnswer, String explanation) {
        if (choices == null || choices.length != 4) {
            throw new IllegalArgumentException("A quiz question must have exactly four choices.");
        }
        if (correctAnswer < 0 || correctAnswer > 3) {
            throw new IllegalArgumentException("Correct answer must be between 0 and 3.");
        }
        this.question = question;
        this.choices = choices.clone();
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
    }

    public String getQuestion() { return question; }
    public String[] getChoices() { return choices.clone(); }
    public int getCorrectAnswer() { return correctAnswer; }
    public String getExplanation() { return explanation; }
}
