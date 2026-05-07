import java.util.Scanner;
import java.util.Random;

public class RuleBasedChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] unknownReplies = {
            "Sorry, I didn't understand that.",
            "Can you say that differently?",
            "Hmm... I am still learning.",
            "Please ask something else."
        };

        System.out.println("=================================");
        System.out.println("      AI RULE-BASED CHATBOT");
        System.out.println("=================================");
        System.out.println("Bot: Hello! Type 'exit' to stop.");
        System.out.println();

        while (true) {

            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            // Exit
            if (input.equals("exit")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            // Greetings
            else if (input.contains("hello") ||
                     input.contains("hi") ||
                     input.contains("hey")) {

                System.out.println("\nBot: Hello! How can I help you?");
            }

            // Name
            else if (input.contains("your name")) {

                System.out.println("\nBot: My name is RuleBot.");
            }

            // Health
            else if (input.contains("how are you")) {

                System.out.println("\nBot: I am fine and ready to chat!");
            }

            // Time
            else if (input.contains("time")) {

                System.out.println("\nBot: Sorry, I cannot access real-time clock.");
            }

            // College
            else if (input.contains("college")) {

                System.out.println("\nBot: College life is fun and full of learning!");
            }

            // AI
            else if (input.contains("ai")) {

                System.out.println("\nBot: Artificial Intelligence enables machines to learn.");
            }

            // Java
            else if (input.contains("java")) {

                System.out.println("\nBot: Java is a powerful programming language.");
            }

            // Internship
            else if (input.contains("internship")) {

                System.out.println("\nBot: Internships give real-world experience.");
            }

            // Bye
            else if (input.contains("bye")) {

                System.out.println("\nBot: Bye! See you again.");
                break;
            }

            // Default response
            else {

                int index = random.nextInt(unknownReplies.length);
                System.out.println("\nBot: " + unknownReplies[index]);
            }
        }

        sc.close();
    }
}