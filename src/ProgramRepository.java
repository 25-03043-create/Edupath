package edupath;

import java.util.List;
import java.util.Set;

public class ProgramRepository {
    private ProgramRepository() { }

    public static List<CollegeProgram> getPrograms() {
        return List.of(
            new CollegeProgram("BSIT", "BS Information Technology",
                "Focuses on computer systems, software, networks, and technology solutions.",
                Set.of("Technology", "Computers", "Creating digital solutions"),
                Set.of("Problem-solving", "Computer skills", "Attention to detail"),
                Set.of("ICT", "Mathematics", "Science"),
                Set.of("STEM", "TVL-ICT", "ABM", "HUMSS", "GAS"),
                Set.of("ICT", "Mathematics", "Science")),
            new CollegeProgram("BSCS", "BS Computer Science",
                "Focuses on programming, algorithms, computing theories, and software development.",
                Set.of("Technology", "Computers", "Solving puzzles"),
                Set.of("Problem-solving", "Logical thinking", "Mathematics"),
                Set.of("Mathematics", "ICT", "Science"),
                Set.of("STEM", "TVL-ICT", "GAS"),
                Set.of("Mathematics", "ICT", "Science")),
            new CollegeProgram("BSIS", "BS Information Systems",
                "Combines business processes and information technology to improve organizations.",
                Set.of("Technology", "Business", "Organizing information"),
                Set.of("Problem-solving", "Communication", "Organization"),
                Set.of("ICT", "Business", "Mathematics"),
                Set.of("ABM", "STEM", "TVL-ICT", "GAS"),
                Set.of("Mathematics", "ICT", "Business")),
            new CollegeProgram("BSA", "BS Accountancy",
                "Focuses on financial records, auditing, taxation, and business reporting.",
                Set.of("Business", "Working with numbers", "Organizing information"),
                Set.of("Mathematics", "Attention to detail", "Logical thinking"),
                Set.of("Mathematics", "Business", "English"),
                Set.of("ABM", "STEM", "GAS"),
                Set.of("Mathematics", "Business", "English")),
            new CollegeProgram("BSPsych", "BS Psychology",
                "Studies human behavior, emotions, thinking, and social relationships.",
                Set.of("Helping people", "Human behavior", "Research"),
                Set.of("Communication", "Empathy", "Critical thinking"),
                Set.of("Social Science", "English", "Science"),
                Set.of("HUMSS", "STEM", "GAS"),
                Set.of("Social Science", "English", "Science")),
            new CollegeProgram("BSEd", "Bachelor of Secondary Education",
                "Prepares students to teach and guide learners in secondary education.",
                Set.of("Teaching", "Helping people", "Communication"),
                Set.of("Communication", "Organization", "Creativity"),
                Set.of("English", "Social Science", "Filipino"),
                Set.of("HUMSS", "GAS", "STEM"),
                Set.of("English", "Social Science", "Filipino")),
            new CollegeProgram("BSHM", "BS Hospitality Management",
                "Focuses on hospitality operations, guest services, food service, and tourism.",
                Set.of("Travel", "Business", "Helping people"),
                Set.of("Communication", "Organization", "Creativity"),
                Set.of("Business", "English", "Social Science"),
                Set.of("TVL-H.E.", "ABM", "HUMSS", "GAS"),
                Set.of("Business", "English", "Social Science")),
            new CollegeProgram("BSCrim", "BS Criminology",
                "Studies crime, public safety, law enforcement, and investigation.",
                Set.of("Public safety", "Investigation", "Helping people"),
                Set.of("Critical thinking", "Communication", "Attention to detail"),
                Set.of("Social Science", "Science", "English"),
                Set.of("HUMSS", "STEM", "GAS", "TVL"),
                Set.of("Social Science", "Science", "English"))
        );
    }
}
