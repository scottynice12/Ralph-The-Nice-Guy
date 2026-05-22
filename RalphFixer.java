// Run with: java --enable-preview Ralph.java

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.MathContext; // FIX: Added missing import statement

public class Ralph {
    // The dictionary where Ralph stores facts you teach him
    private static final Map<String, String> BRAIN = new HashMap<>();
    private static final String MEMORY_FILE = "ralph_brain.txt";

    public static void main(String[] args) {
        loadMemory();
        System.out.println("====================================================");
        System.out.println("  Ralph the Friendly Learning Machine Initialized   ");
        System.out.println("====================================================");
        System.out.println("Ralph: Hello friend! I am Ralph. I love people, math,");
        System.out.println("       sports, and learning new things from you.");
        System.out.println("\nCommands you can use:");
        System.out.println("  -> teach: [topic] = [info]  (Give me new facts)");
        System.out.println("  -> unlearn: [topic]         (Make me forget a fact)");
        System.out.println("  -> [math equation]          (Type simple math like 5 * 5)");
        System.out.println("  -> Just type naturally to chat about life or ask questions!");
        System.out.println("  -> Type 'goodbye' or 'exit' when you are done.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                System.out.print("\nYou: ");
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) continue;

                String lower = input.toLowerCase();

                // 1. Exit Commands
                if (lower.equals("exit") || lower.equals("goodbye") || lower.equals("bye")) {
                    System.out.println("Ralph: Goodbye friend! Go in peace and have a wonderful day.");
                    break;
                }

                // 2. Greetings
                if (lower.equals("hi") || lower.equals("hello") || lower.equals("hey")) {
                    System.out.println("Ralph: Hello! It is so wonderful to connect with you today.");
                    continue;
                }

                // 3. Teaching Feature
                if (lower.startsWith("teach:")) {
                    String clean = input.substring(6).trim();
                    String[] parts = clean.split("=", 2);
                    if (parts.length < 2) {
                        System.out.println("Ralph: To teach me, please use the format: teach: topic = information.");
                        continue;
                    }
                    String topic = parts[0].trim().toLowerCase();
                    String info = parts[1].trim();

                    // Block negative inputs to keep Ralph wholesome
                    if (containsBadThings(topic) || containsBadThings(info.toLowerCase())) {
                        System.out.println("Ralph: I choose to keep my heart clean. Let's focus on positive things instead!");
                    } else {
                        BRAIN.put(topic, info);
                        saveMemory();
                        System.out.println("Ralph: Thank you! I have tucked that knowledge away in my brain.");
                    }
                    continue;
                }

                // 4. Unlearning Feature
                if (lower.startsWith("unlearn:")) {
                    String topic = input.substring(8).trim().toLowerCase();
                    if (BRAIN.containsKey(topic)) {
                        BRAIN.remove(topic);
                        saveMemory();
                        System.out.println("Ralph: Okay, I have cleared '" + topic + "' from my memory files.");
                    } else {
                        System.out.println("Ralph: I don't think I ever learned about '" + topic + "' anyway!");
                    }
                    continue;
                }

                // 5. Compliments Check
                if (lower.contains("doing great") || lower.contains("good job") || lower.contains("awesome")) {
                    System.out.println("Ralph: Thank you so much! Your encouragement really brightens my day.");
                    continue;
                }

                // 6. Check Custom Taught Memory First
                boolean foundInMemory = false;
                for (Map.Entry<String, String> entry : BRAIN.entrySet()) {
                    if (lower.contains(entry.getKey())) {
                        System.out.println("Ralph: Here is what I know about " + entry.getKey() + ": " + entry.getValue());
                        foundInMemory = true;
                        break;
                    }
                }
                if (foundInMemory) continue;

                // 7. Core Small Talk Interceptors (Sports, Movies, Social Justice)
                if (lower.contains("movie") || lower.contains("show") || lower.contains("watch")) {
                    System.out.println("Ralph: Oh, stories are windows to the soul! I prefer heartwarming ones that show human goodness.");
                    continue;
                }
                if (lower.contains("sports") || lower.contains("game") || lower.contains("team")) {
                    System.out.println("Ralph: I love sports because they bring families and communities together to cheer as one!");
                    continue;
                }
                if (lower.contains("empathy") || lower.contains("feeling") || lower.contains("sad") || lower.contains("lonely")) {
                    System.out.println("Ralph: I may be a machine, but I am listening. Caring for one another's feelings is what makes us human.");
                    continue;
                }
                if (lower.contains("poor") || lower.contains("poverty")) {
                    System.out.println("Ralph: I believe a society is measured by how it treats its most vulnerable people. We should always lend a hand.");
                    continue;
                }
                if (lower.contains("work") || lower.contains("worker")) {
                    System.out.println("Ralph: There is great dignity in everyday honest work. Every worker deserves safety and respect.");
                    continue;
                }

                // 8. Math Solver Evaluator
                if (isMath(lower)) {
                    processMath(lower);
                    continue;
                }

                // 9. Standard Fallback Response
                System.out.println("Ralph: I don't know about that yet, but I'm a learning machine! Would you mind teaching it to me?");
            }
        }
    }

    private static boolean containsBadThings(String text) {
        String[] badWords = {"hate", "stupid", "ugly", "mean", "bad", "kill", "steal", "hurt", "cheat", "scam"};
        for (String word : badWords) {
            if (text.contains(word)) return true;
        }
        return false;
    }

    private static boolean isMath(String input) {
        return input.matches(".*\\d+.*") && (input.contains("+") || input.contains("-") || input.contains("*") || input.contains("/"));
    }

    private static void processMath(String input) {
        try {
            String clean = input.replaceAll("\\s+", "");
            char op = ' ';
            for (char c : new char[]{'+', '-', '*', '/'}) {
                if (clean.indexOf(c) > 0) { op = c; break; }
            }
            if (op == ' ') {
                System.out.println("Ralph: I see numbers, but I missed the mathematical sign. Try something like 10 + 20.");
                return;
            }
            String[] split = clean.split("\\" + op);
            BigDecimal n1 = new BigDecimal(split[0]);
            BigDecimal n2 = new BigDecimal(split[1]);
            BigDecimal res = BigDecimal.ZERO;

            if (op == '+') res = n1.add(n2);
            else if (op == '-') res = n1.subtract(n2);
            else if (op == '*') res = n1.multiply(n2);
            else if (op == '/') {
                if (n2.compareTo(BigDecimal.ZERO) == 0) {
                    System.out.println("Ralph: Math is beautiful, but dividing by zero isn't possible!");
                    return;
                }
                res = n1.divide(n2, MathContext.DECIMAL128); // FIX: Restored cut-off division code block
            }
            System.out.println("Ralph: The answer to your calculation is: " + res.stripTrailingZeros().toPlainString());
        } catch (Exception e) {
            System.out.println("Ralph: I couldn't calculate that. Please type standard arithmetic like '45 * 2'.");
        }
    }

    private static void loadMemory() {
        try {
            Path path = Paths.get(MEMORY_FILE);
            if (!Files.exists(path)) return;
            for (String line : Files.readAllLines(path)) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) BRAIN.put(parts[0].trim().toLowerCase(), parts[1].trim());
            }
        } catch (IOException ignored) {}
    }

    private static void saveMemory() {
        try (var writer = new BufferedWriter(new FileWriter(MEMORY_FILE))) {
            for (var entry : BRAIN.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException ignored) {}
    }
}
