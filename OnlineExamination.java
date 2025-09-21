import java.util.*;

class Question {
    String question;
    String[] options;
    int correctOption;

    public Question(String question, String[] options, int correctOption) {
        this.question = question;
        this.options = options;
        this.correctOption = correctOption;
    }
}

public class OnlineExamination {
    private static final String USERNAME = "user123";
    private static final String PASSWORD = "1234";

    private static ArrayList<Question> questions = new ArrayList<>();
    private static int score = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Login
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        if (!uname.equals(USERNAME) || !pwd.equals(PASSWORD)) {
            System.out.println("Invalid Login! Exiting...");
            sc.close();
            return;
        }

        // Load Questions
        loadQuestions();

        int choice;
        do {
            System.out.println("\n===== Online Examination =====");
            System.out.println("1. Start Exam");
            System.out.println("2. View Score");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    startExam(sc);
                    break;
                case 2:
                    System.out.println("Your Current Score: " + score);
                    break;
                case 3:
                    System.out.println("Logged out successfully!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }

    // Load sample questions
    public static void loadQuestions() {
        questions.add(new Question("Which of these is not a Java feature?",
                new String[]{"1. Object-Oriented", "2. Portable", "3. Use of Pointers", "4. Dynamic"}, 3));
        questions.add(new Question("Which company developed Java?",
                new String[]{"1. Microsoft", "2. Sun Microsystems", "3. Apple", "4. IBM"}, 2));
        questions.add(new Question("What is the extension of Java source files?",
                new String[]{"1. .js", "2. .txt", "3. .class", "4. .java"}, 4));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"1. implements", "2. inherits", "3. extends", "4. super"}, 3));
        questions.add(new Question("Which of these is used for memory management in Java?",
                new String[]{"1. Garbage Collector", "2. Destructor", "3. Allocator", "4. free()"}, 1));
    }

    // Start Exam
    public static void startExam(Scanner sc) {
        System.out.println("\nExam Started! You have 30 seconds to answer all questions.");

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            public void run() {
                System.out.println("\nTime's up! Auto-submitting exam...");
                showResult();
                System.exit(0);
            }
        };

        timer.schedule(task, 30000); // 30 seconds timer

        for (Question q : questions) {
            System.out.println("\n" + q.question);
            for (String option : q.options) {
                System.out.println(option);
            }
            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt();
            if (ans == q.correctOption) {
                score += 10; // each correct answer = 10 marks
            }
        }

        timer.cancel(); // cancel timer if finished early
        System.out.println("\nExam Completed Successfully!");
        showResult();
    }

    // Show Result
    public static void showResult() {
        System.out.println("\nFinal Score: " + score + " out of " + (questions.size() * 10));
        if (score >= 30) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}
