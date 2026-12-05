# EduPath: A College Course Discovery and Recommendation System for Senior High School Students

## 1. Project Title

**EduPath: A College Course Discovery and Recommendation System for
Senior High School Students**

## 2. Project Description

EduPath is a Java Swing desktop application developed for the OOP101
project of Team NextPath, Section IT-2113. It helps Senior High School
(SHS) students explore college programs and identify programs that may
match their interests, skills, favorite subjects, SHS strand, and
academic grades.

The system uses a predefined college-program catalog and rule-based
matching. It calculates compatibility scores and displays up to three
recommended college programs to help students explore possible options.
These recommendations are intended as guidance and do not guarantee
admission or academic success.

## 3. Problem Being Addressed

Many Senior High School students have difficulty deciding what college
course to take. Some are unsure which program is suitable for their
interests, skills, favorite subjects, SHS strand, and academic
performance. They may also have limited knowledge about the different
college programs available and the subjects or skills related to each
program.

EduPath addresses this problem by allowing students to enter information
about themselves and receive suggested college programs based on their
profiles. Through the recommendations, compatibility scores, program
descriptions, and comparison feature, students can explore possible
choices and use the information as a guide when making a more informed
decision about their college course.

## 4. Project Objectives

The project aims to:

1.  Gather student information, including SHS strand, academic grades,
    interests, skills, and favorite subjects.
2.  Present available college programs with descriptions and related
    information.
3.  Analyze student information using predefined rule-based
    recommendations.
4.  Compute compatibility scores between a student's profile and
    available programs.
5.  Display recommended college programs based on the student's
    information.
6.  Allow students to compare and save preferred college programs.
7.  Provide a user-friendly desktop interface for exploring possible
    college programs.

## 5. Target Users

-   **Senior High School Students** --- enter profile information,
    select interests and skills, and review recommended college
    programs.
-   **Students Planning to Enter College** --- explore program
    descriptions, compare programs, save programs of interest, and use
    the course exploration quiz.

## 6. Main Features

-   **Student Profile** --- collects the student's name, SHS strand,
    interests, skills, favorite subjects, and academic grades.
-   **Saved Student Profiles** --- supports multiple profiles during the
    current application session, including searching, editing, deleting,
    and duplicate-name handling. Names are normalized for duplicate
    checking, so capitalization and extra spaces do not create separate
    profiles.
-   **Interest and Skills Selection** --- lets students select
    interests, skills, and favorite subjects used by the recommendation
    process.
-   **Academic Grade Input** --- accepts academic grades used in
    compatibility scoring.
-   **College Program Explorer** --- displays the predefined
    college-program catalog and allows users to explore program
    information and details.
-   **Top 3 Course Recommendations** --- evaluates the student's profile
    against the available programs and displays up to three
    highest-ranked recommendations.
-   **Compatibility Score** --- displays a percentage and score
    breakdown for each recommended program.
-   **Recommended Program Comparison** --- the Results window includes a
    **Compare Recommended Programs** action. It opens the comparison
    window with the programs returned by the recommendation results,
    allowing the student to compare the recommended options side by
    side. At least two programs are required for comparison.
-   **Saved Programs** --- lets students save preferred college
    programs, view saved entries, and remove selected entries. This is
    separate from Saved Student Profiles.
-   **Course Exploration Quiz** --- provides program-related
    multiple-choice questions, answer feedback, scoring, and an option
    to retake the quiz.

**Navigation note:** The homepage does not have a separate **Compare
Programs** button. Comparison is accessed from the recommendation
results through **Compare Recommended Programs**.

## 7. Technologies Used

-   Java
-   Java Swing for the desktop graphical user interface
-   Java Collections Framework, including `ArrayList`, `List`, `Set`,
    and `Map`
-   Object-Oriented Programming principles
-   Visual Studio Code or another Java-compatible IDE
-   Git and GitHub for source-code version control

The current implementation does not require an external database or
third-party Java libraries.

## 8. Team Members and Roles

**Team Name:** NextPath\
**Team Number:** 3\
**Section:** IT-2113

  Team Member                 Assigned Role
  --------------------------- --------------------------------------
  Andallon, Rain Jaspher C.   Project Leader / Documentation
  Jornales, Fernan Jr. R.     Lead Programmer / Documentation
  Noche, Jeofee Cris          System / Design Lead / Documentation

## 9. OOP Concepts Demonstrated

-   **Classes and Objects** --- classes such as `Student`,
    `CollegeProgram`, `QuizQuestion`, and the dialog classes organize
    application data and behavior.
-   **Encapsulation** --- model classes use private fields and public
    getters or controlled methods to access and update data.
-   **Inheritance** --- `Student` extends the abstract `User` class.
    `CourseRecommender` also extends the abstract `Recommendation`
    class.
-   **Abstraction** --- `User` and `Recommendation` define abstract
    structures for common user information and recommendation behavior.
-   **Polymorphism / Method Overriding** --- `CourseRecommender`
    overrides `generateRecommendations()` from `Recommendation`.
-   **Methods** --- methods perform tasks such as updating profiles,
    displaying program details, calculating recommendations, and
    managing saved programs.
-   **Exception Handling and Input Validation** --- validation and
    exception handling are used where applicable to handle invalid or
    missing input.
-   **ArrayList and Data Handling** --- Java collections manage
    profiles, program data, saved programs, and recommendation results.

## 10. Instructions for Running the Program

### Requirements

-   JDK 17 or newer is recommended.
-   Keep the Java source files and `edupath-background.jpg` together in
    the `edupath` folder.
-   No external Java libraries or database are required.

Open a terminal in the directory that contains the `edupath` folder.

### Windows PowerShell

``` powershell
javac -d out (Get-ChildItem -Path edupath -Filter *.java -Recurse | ForEach-Object { $_.FullName })
java -cp out edupath.Main
```

### Command Prompt, macOS, or Linux

``` bash
javac -d out edupath/*.java
java -cp out edupath.Main
```

Keep `edupath/edupath-background.jpg` in the `edupath` folder because
the dashboard loads this image using a relative path.

## 11. Sample Screenshots

Add genuine screenshots captured from the running application before
submitting the repository. Suggested screenshots:

1.  Main dashboard and student profile form.
2.  Interest and skills selection.
3.  Top 3 recommendation results with compatibility scores.
4.  Recommended Program Comparison window showing at least two selected
    recommendations.
5.  College Program Explorer and program details.
6.  Saved Programs window.
7.  Saved Student Profiles window.
8.  Course Exploration Quiz and its result screen.

Do not use mockups as evidence of working functionality.

## 12. Known Limitations

-   Student profiles and saved programs are stored in memory during the
    current application session. They are not retained after the
    application closes.
-   Recommendations use predefined rules and a limited, predefined
    college-program catalog. The system does not use machine learning or
    artificial intelligence.
-   Compatibility scores are guidance only and do not guarantee
    admission, academic success, or suitability for every individual.
-   Program descriptions, related subjects, skills, core learnings, and
    possible career paths are informational entries in the catalog.
    Students should verify details with their chosen college.
-   The application does not process college applications or enrollment.
-   The application does not provide real-time admission requirements,
    tuition fees, or available slots.
-   The application is a desktop application and does not include an
    online database or mobile version.
-   The application does not replace advice from school guidance
    counselors or official college representatives.

## 13. Future Improvements

Possible future improvements include:

-   Add file-based or database-backed storage for student profiles and
    saved programs.
-   Allow authorized users to maintain and update the college-program
    catalog.
-   Add verified institution-specific curriculum and admission
    references.
-   Add export or print options for recommendation and comparison
    results.
-   Expand automated and manual testing across operating systems and
    screen sizes.

These are possible future improvements, not features claimed to be part
of the current implementation.

## 14. Project Contributors

**GitHub Repository:** https://github.com/25-03043-create/Edupath

Each team member is expected to contribute to the project repository.
Contributions should be reflected through individual GitHub activity,
including:

-   Commit history and meaningful commit messages.
-   Contributions to project files.
-   Pull requests, when applicable.
-   Changes and updates made to the project.
-   Repository activity.

For accurate contribution records, each team member should commit their
own work using their own GitHub account and meaningful commit messages.
The repository's actual commit history should be used when reviewing
individual contributions.
