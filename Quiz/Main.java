package Quiz;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        String[] questions = 
        {
            "What is the first index of a Java array?",
            "Which primitive type stores true or false?",
            "What is the result of 7 / 2 when both operands are int values?",
            "What is the result of 7 % 2?",
            "What is the result of 3 + 2 * 4?",
            "After int x = 4; x++; what is x?",
            "After int x = 4; int y = x++; what is y?",
            "After int x = 4; int y = ++x; what is y?",
            "What is the value of !(true && false)?",
            "What is the value of false || (3 > 2)?",

            // 11–20: Loops and arrays
            "How many times does this loop run? for (int i = 0; i < 5; i += 2)",
            "Starting with sum = 0, what is sum after adding 1, 2, and 3 in a loop?",
            "An outer loop runs twice and an inner loop runs three times per outer iteration. How many times does the inner loop body run?",
            "Which keyword immediately exits the current loop?",
            "Given int[] values = {3, 6, 9}; what is values[1]?",
            "In values.____, what goes in the blank to get the length of an array?",
            "Given int[] values = new int[4]; what is the initial value of values[0]?",
            "What is the last valid index of an array with three elements?",
            "Given int[] nums = {2, 4, 6}; what is the value of nums[1] after assigning nums[0] + nums[2] to it?",
            "Given int[][] grid = {{1, 2, 3}, {4, 5, 6}}; what is grid[1][0]?",

            // 21–30: 2D arrays, strings, and ArrayLists
            "Given int[][] grid = {{1, 2, 3}, {4, 5, 6}}; what is grid.length?",
            "Given int[][] grid = {{1, 2, 3}, {4, 5, 6}}; what is grid[0].length?",
            "What does \"Java\".length() return?",
            "What does \"hello\".substring(1, 4) return?",
            "What character does \"CS300\".charAt(2) return?",
            "Which String method compares text and checks capitalization? Enter the method name only.",
            "Which String method compares text while ignoring capitalization? Enter the method name only.",
            "What does \"banana\".indexOf(\"na\") return?",
            "Which ArrayList method appends an item to the end? Enter the method name only.",
            "Which ArrayList method returns the number of items? Enter the method name only.",

            // 31–40: ArrayLists, input, and classes
            "Which ArrayList method retrieves an item by index? Enter the method name only.",
            "An ArrayList contains [10, 20, 30]. After remove(0), what does get(0) return?",
            "Which ArrayList method replaces the item at an existing index? Enter the method name only.",
            "What is the result of Integer.parseInt(\"12\") + 3?",
            "Which Scanner method reads the next integer? Enter the method name only.",
            "Which Scanner method reads the rest of the current line and moves to the next line? Enter the method name only.",
            "If a class is named Cup, what must its constructor be named?",
            "In this.name = name;, which keyword refers to the current object?",
            "Which return type indicates that a method returns no value?",
            "Which keyword declares a method that belongs to the class and can be called without creating an object?",
            "Given int n = 9; what does System.out.println(n / 2.0) print?",
            "What does System.out.println((double) (9 / 2)) print?",
            "What does System.out.println((int) -3.9) print?",
            "What is the result of -7 % 3 in Java?",
            "Given int x = 8; after x += 3; and x *= 2; what is x?",
            "Given int x = 5; what does System.out.println(x-- + x) print?",
            "What does System.out.println(2 + 3 + \"4\") print?",
            "What does System.out.println(\"2\" + 3 + 4) print?",
            "Given int n = 17; what expression gives its last digit? Enter the expression without spaces.",
            "How many whole minutes are in 135 seconds? Enter an integer.",

            "Given int x = 7; if (x > 5) { x += 2; } if (x > 8) { x *= 2; } what is x?",
            "Given int x = 7; if (x > 5) { x += 2; } else if (x > 8) { x *= 2; } what is x?",
            "Given int x = 3; if (x < 0) { x = 1; } else if (x < 3) { x = 2; } else { x = 4; } what is x?",
            "What is the value of (5 >= 5) && (2 != 2)?",
            "What is the value of !(3 < 2 || 4 > 1)?",
            "Given boolean open = true; after open = !open; what is open?",
            "Given int x = 0; what does (x != 0 && 10 / x > 1) evaluate to?",
            "Given int x = 0; what does (x == 0 || 10 / x > 1) evaluate to?",
            "What relational operator means not equal to in Java?",
            "What logical operator means AND in Java?",

            "After int n = 16; while (n > 2) { n /= 2; } what is n?",
            "How many times does the body of for (int i = 4; i > 0; i -= 2) execute?",
            "Given int sum = 0; for (int i = 1; i <= 5; i++) { if (i % 2 == 0) { sum += i; } } what is sum?",
            "Given int product = 1; for (int i = 1; i <= 4; i++) { product *= i; } what is product?",
            "What is the last value printed by for (int i = 1; i <= 8; i *= 2) { System.out.println(i); }?",
            "Given int count = 0; while (count < 3) { count++; } what is count afterward?",
            "How many times does while (falseCondition) run if falseCondition is false when the loop begins?",
            "Given int count = 0; for (int i = 0; i < 5; i++) { if (i == 2) { continue; } count++; } what is count?",
            "Given int sum = 0; for (int i = 1; i <= 5; i++) { if (i == 4) { break; } sum += i; } what is sum?",
            "The outer loop uses i = 1, 2, 3. The inner loop runs i times per outer iteration. How many times does the inner body run?",

            "Given int[] a = {5, 2, 7}; int max = a[0]; after checking every element and keeping the largest, what is max?",
            "How many elements in {3, 8, 5, 10, 1} are greater than 5?",
            "Given int[] a = {1, 2, 3}; for (int i = 0; i < a.length; i++) { a[i] *= 2; } what is a[2]?",
            "Given int[] a = {1, 2, 3}; int[] b = a; b[1] = 9; what is a[1]?",
            "Given boolean[] flags = new boolean[2]; what is flags[1] before any assignments?",
            "Given String[] names = new String[3]; what is names[0] before any assignments?",
            "Given int[] a = {4, 7}; int temp = a[0]; a[0] = a[1]; a[1] = temp; what is a[1]?",
            "For int[] a = {2, 7, 4, 7}; what index is returned by a search that stops at the first 7?",
            "Given int[] a = {1, 2, 3, 4}; what is the sum of the elements at even indices?",
            "Given int[] a = {2, 4, 6}; what is the average using integer arithmetic?",

            "Given int[][] g = {{2, 4}, {6, 8}, {10, 12}}; what is the sum of column 1 using zero-based indices?",
            "Given int[][] g = {{2, 4}, {6, 8}, {10, 12}}; what is the sum of row 2 using zero-based indices?",
            "Given int[][] g = {{1, 2, 3}, {4, 5, 6}}; visiting column 0 before column 1, what is the second value visited in column-major order?",
            "Given int[][] g = {{1, 2, 3}, {4, 5, 6}}; visiting row 0 before row 1, what is the fourth value visited in row-major order?",
            "Given int[][] g = {{1}, {2, 3, 4}}; what is g[1].length?",
            "Given int[][] g = new int[2][4]; how many int values can it store?",
            "Given int[][] g = {{1, 2}, {3, 4}}; what is g[0][0] + g[1][1]?",
            "Given int[][] g = {{0, 2, 0}, {1, 0, 3}}; how many cells contain zero?",
            "Given int[][] g = {{2, 9}, {4, 7}}; what is the largest value among all cells?",
            "Given int[][] g = {{1, 2}, {3, 4}}; after g[0] = g[1]; and g[1][0] = 9; what is g[0][0]?",

            "What does \"Madison\".substring(3) return?",
            "What does \"COMPSCI\".substring(0, 4) return?",
            "What does \"java\".indexOf(\"z\") return?",
            "What does \"banana\".lastIndexOf(\"a\") return?",
            "What character does \"code\".charAt(\"code\".length() - 1) return?",
            "What does \"  Java  \".trim() return?",
            "What does \"JAVA\".toLowerCase() return?",
            "What does \"CS 300\".startsWith(\"CS\") return?",
            "What does \"cat\".equals(\"Cat\") return?",
            "Given String s = \"java\"; s.toUpperCase(); what is s afterward?",

            "A Scanner receives the line \"10 20\". After reading 10 with nextInt(), what does the next call to nextInt() return?",
            "A Scanner receives \"New York\" on one line. What does its first next() return?",
            "A Scanner receives \"New York\" on one line. What does its first nextLine() return?",
            "Which Scanner method checks whether the next token can be read as an int? Enter the method name only.",
            "Which Scanner method checks whether another line exists? Enter the method name only.",
            "A Scanner reads 42 with nextInt() from a line containing only 42. How many characters does the immediately following nextLine() return?",
            "What does Integer.parseInt(\"007\") return?",
            "What does Double.parseDouble(\"2.5\") + 1 return?",
            "What is the length of the array returned by \"red,green,blue\".split(\",\")?",
            "If String[] parts = \"CS 200,45\".split(\",\"); what is parts[0]?",

            "An ArrayList contains [A, B, C]. After list.add(1, \"X\"), what does list.get(2) return?",
            "An ArrayList contains [A, B, C]. After list.set(1, \"X\"), how many elements are in the list?",
            "An ArrayList contains [A, B, C]. What value does list.remove(1) return?",
            "An ArrayList contains [A, B, C]. What is its size after list.remove(1)?",
            "What does list.isEmpty() return right after list.clear()?",
            "An ArrayList contains [A, B, C]. What does list.contains(\"D\") return?",
            "An ArrayList contains [A, B, A]. What does list.indexOf(\"A\") return?",
            "An ArrayList contains [A, B, A]. What does list.lastIndexOf(\"A\") return?",
            "An ArrayList contains [A, B]. After list.add(\"C\"), what is the index of C?",
            "In a FIFO queue containing [A, B], C joins and then one person is called. Who is now at the front?",

            "Given static int twice(int x) { return x * 2; }, what does twice(5) + 1 return?",
            "Given static int diff(int a, int b) { return a - b; }, what does diff(3, 8) return?",
            "Given static boolean isEven(int n) { return n % 2 == 0; }, what does isEven(7) return?",
            "How many parameters does the signature double calc(int a, double b) declare?",
            "In the call area(3, 5), what is the second argument?",
            "Given static int f(int x) { return x + 2; }, what is f(f(1))?",
            "Given static int f(int x) { if (x < 0) { return 0; } return x + 1; }, what is f(-3)?",
            "Given static void change(int n) { n = 9; }, what is x after int x = 4; change(x);?",
            "Given static void change(int[] a) { a[0] = 9; }, what is x[0] after int[] x = {4}; change(x);?",
            "Which keyword sends a value back to the caller of a method?",

            "Which keyword restricts a field so code in an unrelated class cannot access it directly?",
            "Which keyword allows a member to be accessed from an unrelated class, assuming the class itself is accessible?",
            "Which keyword prevents an int variable from being reassigned after it is initialized?",
            "What is the conventional getter name for a private String field named title? Enter the method name only.",
            "What is the conventional setter name for a field named title? Enter the method name only.",
            "Given a constructor Cup(int water) { this.water = water; }, what is the water field of new Cup(8)?",
            "A Cup starts with water = 3. Calling addWater(4) adds 4 to its water field. What is the new value?",
            "Two separate Cup objects start with 3 units each. Only the first gets 4 more. How many units are in the second?",
            "Given Cup a = new Cup(3); Cup b = a; and b.addWater(4) adds 4 units, how many units does a contain?",
            "What keyword creates a new object in Java?",

            "A method starts with int count = 0; then calls count++ once. What value is printed if the method prints count on each call?",
            "A class has static int count = 0; and its constructor increments count. What is count after creating three objects?",
            "An object field starts at int count = 0. One object calls a method that increments its field twice. What is its count?",
            "An instance field of type int has no explicit initializer. What is its default value?",
            "An instance field of type boolean has no explicit initializer. What is its default value?",
            "Can two methods share a name if one takes an int and the other takes a String? Enter yes or no.",
            "Can two Java methods differ only in return type while having the same name and parameters? Enter yes or no.",
            "Can a constructor overload use the same class name with a different number of parameters? Enter yes or no.",
            "What is the largest possible result of (int) (Math.random() * 5)?",
            "What is the smallest possible result of (int) (Math.random() * 6) + 1?",

            "What is the largest possible result of (int) (Math.random() * 6) + 1?",
            "Given remaining = [2, 5, 8], what value is returned by remaining.remove(1)?",
            "Given remaining = [2, 5, 8], what does remaining.get(1) return after remaining.remove(1)?",
            "A quiz asks 12 questions and starts score at 0. Each correct answer adds 1. What is the score if 3 answers are wrong?",
            "What is the result of 17 * 100 / 20 using int arithmetic?",
            "A scoreboard checks score >= 7 before checking score >= 18 in an else-if chain. For a score of 19, what threshold matches first? Enter the number.",
            "An ArrayList contains [1, 2, 2, 3]. How many items remain after deleting every occurrence of 2?",
            "Which PrintWriter method writes a value followed by a newline? Enter the method name only.",
            "Which method should you call on a PrintWriter when you are finished writing? Enter the method name only.",
            "What does new java.io.File(\"data.txt\").exists() return if data.txt does not exist?"

        };

        String[] answers = 
        {
            "0", "boolean", "3", "1", "11", "5", "4", "5", "true", "true",
            "3", "6", "6", "break", "6", "length", "0", "2", "8", "4",
            "2", "3", "4", "ell", "3", "equals", "equalsIgnoreCase", "2", "add", "size",
            "get", "20", "set", "15", "nextInt", "nextLine", "Cup", "this", "void", "static",
            "4.5", "4.0", "-3", "-1", "22", "9", "54", "234", "n%10", "2",
            "18", "9", "4", "false", "false", "false", "false", "true", "!=", "&&",
            "2", "2", "6", "24", "8", "3", "0", "4", "6", "6",
            "7", "2", "6", "9", "false", "null", "4", "1", "6", "4",
            "24", "22", "4", "4", "3", "8", "5", "3", "9", "9",
            "ison", "COMP", "-1", "5", "e", "Java", "java", "true", "false", "java",
            "20", "New", "New York", "hasNextInt", "hasNextLine", "0", "7", "3.5", "3", "CS 200",
            "B", "3", "B", "2", "true", "false", "0", "2", "2", "B",
            "11", "-5", "false", "2", "5", "5", "0", "4", "9", "return",
            "private", "public", "final", "getTitle", "setTitle", "8", "7", "3", "7", "new",
            "1", "3", "2", "0", "false", "yes", "no", "yes", "4", "1",
            "6", "5", "8", "9", "85", "7", "2", "println", "close", "false"
        };
        ArrayList<Integer> remaining = new ArrayList<>();

        for (int i = 0; i < questions.length; i++)
        {
            remaining.add(i);
        }

        int score = 0;
        int questionsAsked = 0;

        for (int round = 1; round <= 20 && !remaining.isEmpty(); round++) {
            int randomPosition = (int) (Math.random() * remaining.size());
            int questionIndex = remaining.remove(randomPosition);

            System.out.println("\t" + round + ". " + questions[questionIndex]);

            String answer = scnr.nextLine();

            if (answer.equalsIgnoreCase(answers[questionIndex]))
            {
                System.out.println("Correct!");
                score++;
                questionsAsked++;
            }
            else 
            {
                System.out.println("Incorrect.");
                System.out.println("\tThe correct answer is " + answers[questionIndex]);
                questionsAsked++;
            }
        }

        System.out.println("Your score is " + score + " out of " + questionsAsked + ".");
        if (score >= 18)
        {
            System.out.println("Completed cs.");
        }
        else if (score >= 13)
        {
            System.out.println("Not bad.");
        }
        else if (score >= 7)
        {
            System.out.println("No hope");
        }
        else 
        {
            System.out.println("GG.");
        }

        scnr.close();
    }
}