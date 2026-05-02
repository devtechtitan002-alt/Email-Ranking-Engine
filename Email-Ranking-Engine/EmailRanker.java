import java.util.*;

class Email {
    double recency;
    double sender;
    double interaction;
    String name;

    Email(String name, double recency, double sender, double interaction) {
        this.name = name;
        this.recency = recency;
        this.sender = sender;
        this.interaction = interaction;
    }
}

public class EmailRanker {

    // Initial weights (can be tuned)
    static double w1 = 0.5; // recency
    static double w2 = 0.3; // sender
    static double w3 = 0.2; // interaction

    static double learningRate = 0.1;

    // Recency decay function
    static double recency(double hours) {
        return 1.0 / (1 + hours);
    }

    // Linear scoring function
    static double score(Email e) {
        return w1 * e.recency + w2 * e.sender + w3 * e.interaction;
    }

    // Ranking emails
    static void rank(List<Email> emails) {
        emails.sort((a, b) -> Double.compare(score(b), score(a)));
    }

    // Pairwise learning (user prefers B over A)
    static void updateWeights(Email A, Email B) {
        double diffRecency = B.recency - A.recency;
        double diffSender = B.sender - A.sender;
        double diffInteraction = B.interaction - A.interaction;

        w1 += learningRate * diffRecency;
        w2 += learningRate * diffSender;
        w3 += learningRate * diffInteraction;
    }

    public static void main(String[] args) {

        // Create sample emails
        Email A = new Email("Recent but low sender", recency(1), 0.2, 0.1);
        Email B = new Email("Old but important sender", recency(10), 0.9, 0.8);
        Email C = new Email("Moderate email", recency(3), 0.5, 0.5);

        List<Email> emails = new ArrayList<>(Arrays.asList(A, B, C));

        System.out.println("=== Before Learning ===");
        rank(emails);
        for (Email e : emails) {
            System.out.println(e.name + " -> " + score(e));
        }

        // Simulate user preference: B > A
        updateWeights(A, B);

        System.out.println("\n=== After Learning (User preferred B over A) ===");
        rank(emails);
        for (Email e : emails) {
            System.out.println(e.name + " -> " + score(e));
        }

        // Print updated weights
        System.out.println("\nUpdated Weights:");
        System.out.println("w1 (recency): " + w1);
        System.out.println("w2 (sender): " + w2);
        System.out.println("w3 (interaction): " + w3);
    }
}
