package edupath;

import java.util.Set;
import java.util.List;

public class CollegeProgram {
    private final String code, name, description;
    private final Set<String> interests, skills, subjects, relatedStrands, gradeSubjects;

    public CollegeProgram(String code, String name, String description,
                          Set<String> interests, Set<String> skills,
                          Set<String> subjects, Set<String> relatedStrands,
                          Set<String> gradeSubjects) {
        this.code = code; this.name = name; this.description = description;
        this.interests = Set.copyOf(interests); this.skills = Set.copyOf(skills);
        this.subjects = Set.copyOf(subjects); this.relatedStrands = Set.copyOf(relatedStrands);
        this.gradeSubjects = Set.copyOf(gradeSubjects);
    }
    public String getCode(){return code;} public String getName(){return name;}
    public String getDescription(){return description;} public Set<String> getInterests(){return interests;}
    public Set<String> getSkills(){return skills;} public Set<String> getSubjects(){return subjects;}
    public Set<String> getRelatedStrands(){return relatedStrands;} public Set<String> getGradeSubjects(){return gradeSubjects;}

    public List<String> getPossibleJobs() {
        switch(code) {
            case "BSIT": return List.of("Software / Web Developer", "IT Support Specialist", "Network Administrator", "Database Administrator", "Systems Analyst");
            case "BSCS": return List.of("Software Engineer", "Application Developer", "Data Scientist", "AI / Machine Learning Engineer", "Cybersecurity Analyst");
            case "BSIS": return List.of("Systems Analyst", "Business Analyst", "IT Project Coordinator", "Database Administrator", "IT Consultant");
            case "BSA": return List.of("Accountant", "External or Internal Auditor", "Tax Associate", "Budget Analyst", "Financial Analyst");
            case "BSPsych": return List.of("Human Resources Associate", "Research Assistant", "Guidance Associate", "Behavioral Support Worker", "Psychometrician (with required qualifications)");
            case "BSEd": return List.of("Secondary School Teacher (with required licensure)", "Learning Support Assistant", "Instructional Material Developer", "Academic Coordinator", "Corporate Trainer");
            case "BSHM": return List.of("Hotel or Resort Staff / Supervisor", "Events Coordinator", "Restaurant Manager", "Travel Consultant", "Guest Relations Officer");
            case "BSCrim": return List.of("Law Enforcement Officer (subject to eligibility)", "Crime Scene Investigator (with required training)", "Security Officer", "Corrections Officer", "Forensic Support Staff");
            default: return List.of("Related entry-level professional roles", "Research or support associate");
        }
    }
    public List<String> getCoreLearnings() {
        switch(code) {
            case "BSIT": return List.of("Programming and software application development", "Computer networks, operating systems, and cybersecurity fundamentals", "Database design, SQL, and information management", "System analysis, troubleshooting, and IT project development");
            case "BSCS": return List.of("Programming, algorithms, and data structures", "Discrete mathematics and computational problem-solving", "Software engineering and operating-system concepts", "Foundations of artificial intelligence, data science, and cybersecurity");
            case "BSIS": return List.of("Business process analysis and information systems planning", "Database management and enterprise information systems", "Systems analysis, design, and project management", "Using technology and data to support business decisions");
            case "BSA": return List.of("Financial accounting and preparation of financial statements", "Auditing principles and internal controls", "Taxation, business law, and regulatory requirements", "Cost accounting, budgeting, and financial analysis");
            case "BSPsych": return List.of("Human development, personality, and social psychology", "Psychological theories, behavior, and mental processes", "Research methods, statistics, and psychological assessment", "Ethics and foundations of counseling and organizational psychology");
            case "BSEd": return List.of("Educational psychology and learning theories", "Lesson planning, curriculum development, and assessment", "Classroom management and inclusive teaching strategies", "Teaching methods, educational technology, and subject specialization");
            case "BSHM": return List.of("Hotel, restaurant, and tourism operations", "Food and beverage service and basic hospitality standards", "Front office, housekeeping, and guest relations", "Event planning, customer service, and hospitality business management");
            case "BSCrim": return List.of("Criminal law, criminal justice systems, and ethics", "Police organization, investigation, and crime prevention", "Forensic science and basic crime-scene procedures", "Correctional administration, public safety, and criminological research");
            default: return List.of("Foundational concepts and principles", "Practical and professional skills", "Research, communication, and ethical practice");
        }
    }
}
