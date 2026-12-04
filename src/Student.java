package edupath;

import java.util.Map;
import java.util.Set;

/** A senior high school student and their assessment/profile data. */
public class Student extends User {
    private String strand;
    private Set<String> interests;
    private Set<String> skills;
    private Set<String> favoriteSubjects;
    private Map<String, Double> grades;

    public Student(String name, String strand, Set<String> interests,
                   Set<String> skills, Set<String> favoriteSubjects,
                   Map<String, Double> grades) {
        super(name, 0); // Age is not collected by the current profile form.
        this.strand = strand;
        this.interests = Set.copyOf(interests);
        this.skills = Set.copyOf(skills);
        this.favoriteSubjects = Set.copyOf(favoriteSubjects);
        this.grades = Map.copyOf(grades);
    }

    public String getStrand() { return strand; }
    public Set<String> getInterests() { return interests; }
    public Set<String> getSkills() { return skills; }
    public Set<String> getFavoriteSubjects() { return favoriteSubjects; }
    public Map<String, Double> getGrades() { return grades; }

    public void updateProfile(String newName, String newStrand, Set<String> newInterests,
                              Set<String> newSkills, Set<String> newFavoriteSubjects,
                              Map<String, Double> newGrades) {
        setName(newName);
        this.strand = newStrand;
        this.interests = Set.copyOf(newInterests);
        this.skills = Set.copyOf(newSkills);
        this.favoriteSubjects = Set.copyOf(newFavoriteSubjects);
        this.grades = Map.copyOf(newGrades);
    }

    public String viewProfile() {
        return "Student: " + getName() + "\\nStrand: " + strand
                + "\\nInterests: " + interests + "\\nSkills: " + skills
                + "\\nFavorite subjects: " + favoriteSubjects + "\\nGrades: " + grades;
    }
}
