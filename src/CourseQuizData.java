package edupath;

import java.util.List;
import java.util.Map;

/** Beginner-friendly question bank keyed by the course codes in ProgramRepository. */
public final class CourseQuizData {
    private static final Map<String, List<QuizQuestion>> QUESTIONS = Map.of(
        "BSIT", List.of(
            q("What is the main purpose of an operating system?", "Manage computer hardware and software resources", "Create graphic designs", "Replace the computer's processor", "Provide internet service by itself", 0, "An operating system manages hardware, memory, files, and running applications."),
            q("Which language is commonly used to add interactivity to web pages?", "SQL", "JavaScript", "HTML only", "Assembly", 1, "JavaScript is widely used to make web pages interactive."),
            q("What does a computer network allow devices to do?", "Share data and resources", "Increase screen size", "Avoid using an operating system", "Turn all files into programs", 0, "Networks connect devices so they can communicate and share resources."),
            q("Which tool is used to retrieve data from a relational database?", "CSS", "SQL", "PNG", "HTTP", 1, "SQL is used to query and manage data in relational databases."),
            q("A user cannot connect to the internet. What is a sensible first troubleshooting step?", "Delete every file", "Check the network connection and settings", "Replace the monitor", "Reinstall every application", 1, "Basic troubleshooting starts by checking connections, Wi-Fi, and network settings.")
        ),
        "BSCS", List.of(
            q("What is an algorithm?", "A step-by-step method for solving a problem", "A computer monitor", "A type of network cable", "A database table", 0, "An algorithm is a finite sequence of steps designed to solve a problem."),
            q("Which data structure follows First In, First Out (FIFO)?", "Stack", "Queue", "Tree", "Graph", 1, "A queue processes the earliest item added before later items."),
            q("What is a variable in programming?", "A named storage location for a value", "A physical computer part", "A type of printer", "A network address", 0, "Variables hold values that a program can use and change."),
            q("What does debugging mean?", "Finding and fixing errors in a program", "Designing a computer desk", "Deleting source code", "Connecting to Wi-Fi", 0, "Debugging is the process of locating, understanding, and correcting program errors."),
            q("Which concept describes a function calling itself?", "Iteration", "Recursion", "Compilation", "Encryption", 1, "Recursion occurs when a function calls itself to solve smaller parts of a problem.")
        ),
        "BSIS", List.of(
            q("What is the main focus of Information Systems?", "Using information and technology to support organizations", "Repairing only computer hardware", "Studying only computer games", "Manufacturing network cables", 0, "Information Systems combines people, processes, data, and technology in organizations."),
            q("What is a business process?", "A series of activities that accomplish a business task", "A computer's power supply", "A programming language", "A type of monitor", 0, "Business processes are organized activities that produce a service or outcome."),
            q("Why do organizations use databases?", "To store and organize information", "To increase internet speed automatically", "To replace all employees", "To design logos", 0, "Databases store structured information so it can be managed and retrieved."),
            q("What does a systems analyst commonly do?", "Study needs and recommend system solutions", "Teach physical education only", "Prepare meals for customers", "Manufacture processors", 0, "Systems analysts examine business needs and help design suitable information systems."),
            q("Which quality is especially useful when gathering user requirements?", "Active listening", "Avoiding questions", "Guessing user needs", "Ignoring feedback", 0, "Listening and asking clear questions help analysts understand what users need.")
        ),
        "BSA", List.of(
            q("What is the basic accounting equation?", "Assets = Liabilities + Owner's Equity", "Assets = Revenue - Expenses", "Profit = Assets + Cash", "Liabilities = Revenue + Expenses", 0, "The accounting equation states that assets equal liabilities plus owner's equity."),
            q("Which document summarizes a business's assets, liabilities, and equity at a point in time?", "Balance Sheet", "Sales Receipt", "Meeting Agenda", "Purchase Order only", 0, "A balance sheet reports financial position on a specific date."),
            q("What is an audit?", "An examination of financial information and records", "A marketing campaign", "A computer upgrade", "A customer survey only", 0, "An audit evaluates records and whether financial information is fairly presented."),
            q("If expenses are greater than revenue, what is the result?", "Net loss", "Net income", "An asset", "A liability disappears", 0, "When expenses exceed revenue for a period, the business reports a net loss."),
            q("Why is accuracy important in accounting?", "Financial decisions rely on dependable records", "It makes documents longer", "It removes the need for evidence", "It guarantees higher sales", 0, "Accurate records help owners, managers, and other users make informed decisions.")
        ),
        "BSPsych", List.of(
            q("What does psychology study?", "Behavior and mental processes", "Weather patterns", "Planet movement", "Building design", 0, "Psychology is the scientific study of behavior and mental processes."),
            q("What is active listening?", "Giving attention and showing understanding while someone speaks", "Interrupting frequently", "Changing the subject", "Making assumptions without listening", 0, "Active listening involves attention, clarification, and responding thoughtfully."),
            q("What is a hypothesis in research?", "A testable proposed explanation", "A final proven fact", "A list of references", "A researcher's personal preference", 0, "A hypothesis is a proposed explanation that can be examined through research."),
            q("Why is informed consent important in psychological research?", "Participants understand the study and agree voluntarily", "It guarantees a particular result", "It hides the study from participants", "It removes privacy protections", 0, "Informed consent respects participants' autonomy and explains relevant study information."),
            q("Which method can help researchers collect information from many participants?", "Survey", "Guessing", "Changing the results", "Ignoring responses", 0, "Surveys collect participants' responses using a consistent set of questions.")
        ),
        "BSEd", List.of(
            q("What is a lesson objective?", "A clear statement of what learners should achieve", "A classroom decoration", "A list of teacher hobbies", "A student's attendance record", 0, "Learning objectives describe the knowledge or skills students are expected to demonstrate."),
            q("What is formative assessment mainly used for?", "Checking learning progress during instruction", "Giving only a final grade", "Replacing lesson plans", "Selecting classroom furniture", 0, "Formative assessment provides feedback that can guide teaching and learning while a lesson is ongoing."),
            q("What does inclusive education aim to do?", "Support participation and learning for all students", "Teach only one type of learner", "Avoid classroom adjustments", "Remove group activities", 0, "Inclusive education works to reduce barriers and support diverse learners."),
            q("Which is an example of positive classroom management?", "Set clear expectations and apply them consistently", "Change rules without explanation", "Ignore all student questions", "Use confusing instructions", 0, "Clear, fair expectations help create a supportive learning environment."),
            q("Why should teachers check students' understanding during a lesson?", "To identify what needs clarification or further practice", "To finish class earlier every time", "To avoid preparing lessons", "To rank students publicly", 0, "Checking understanding helps teachers adjust explanations and activities to learner needs.")
        ),
        "BSHM", List.of(
            q("What is hospitality primarily about?", "Welcoming and serving guests", "Repairing computer networks", "Preparing tax returns", "Conducting laboratory experiments", 0, "Hospitality focuses on guest experiences and services such as lodging and food."),
            q("What is a front office's common responsibility in a hotel?", "Guest check-in and check-out", "Maintaining the hotel's accounting software only", "Cooking every menu item", "Repairing elevators", 0, "The front office commonly handles reservations, arrivals, departures, and guest inquiries."),
            q("Why are food safety practices important?", "They help prevent food contamination and illness", "They make food cook instantly", "They remove the need for cleaning", "They guarantee every guest likes the menu", 0, "Safe handling, storage, and preparation reduce food safety risks."),
            q("A guest reports a problem. What is a good first response?", "Listen politely and clarify the concern", "Argue with the guest", "Ignore the complaint", "Blame another employee immediately", 0, "Listening calmly helps staff understand the issue before finding a suitable solution."),
            q("What is an event plan used for?", "Organizing schedules, resources, and activities for an event", "Recording student grades", "Configuring a router", "Preparing financial audits", 0, "Event planning coordinates details such as venue, program, suppliers, and timing.")
        ),
        "BSCrim", List.of(
            q("What is the main purpose of the criminal justice system?", "Uphold the law, protect the public, and administer justice", "Promote private business sales", "Design computer applications", "Manage hotel reservations", 0, "The criminal justice system includes institutions that enforce laws and administer justice."),
            q("What is the purpose of preserving evidence?", "To maintain its reliability for investigation and legal proceedings", "To make evidence look more interesting", "To change the original facts", "To avoid documenting where it came from", 0, "Proper preservation helps protect evidence integrity and its usefulness."),
            q("What does the presumption of innocence mean?", "A person is considered innocent unless proven guilty under the law", "Every suspect is automatically guilty", "Evidence is never required", "Only witnesses decide guilt", 0, "The presumption of innocence is a fundamental principle of fair legal proceedings."),
            q("Why is a chain of custody documented?", "To record who handled evidence and when", "To list police vacation schedules", "To replace evidence labels", "To determine a suspect's hobbies", 0, "A chain of custody tracks evidence handling to help establish its integrity."),
            q("Which quality is important in a fair investigation?", "Objectivity", "Bias", "Assumption", "Favoritism", 0, "Objectivity means considering facts impartially rather than allowing personal bias to guide conclusions.")
        )
    );

    private CourseQuizData() { }

    public static List<QuizQuestion> getQuestions(String courseCode) {
        List<QuizQuestion> questions = QUESTIONS.get(courseCode);
        if (questions == null) {
            throw new IllegalArgumentException("No course quiz is available for: " + courseCode);
        }
        return questions;
    }

    private static QuizQuestion q(String question, String a, String b, String c, String d,
                                  int correct, String explanation) {
        return new QuizQuestion(question, new String[]{a, b, c, d}, correct, explanation);
    }
}
