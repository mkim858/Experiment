package OfficeHoursQueue;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        ArrayList<String> waiting = new ArrayList<>();
        int count = 0;

        while (true) {
            System.out.println("1. Add a student");
            System.out.println("2. Call the next student");
            System.out.println("3. Show the waiting list");
            System.out.println("4. Exit");
            System.out.println("5. Reset");
            
            System.out.print("Choose an option: ");
            int option = scnr.nextInt();
            scnr.nextLine();

            if (option == 1)
            {
                System.out.println("Enter the student's name: ");
                String name = scnr.nextLine();
                waiting.add(name);
                System.out.println("Students waiting: " + waiting.size());
            }

            else if (option == 2)
            {
                if (waiting.isEmpty())
                {
                    System.out.println("There are no students waiting.");
                }
                else
                {
                    String next = waiting.remove(0);
                    System.out.println("Now helping: " + next);
                    count++;
                    System.out.println("Total number of students for today: " + count);
                }
                System.out.println("Total number of students for today: " + count);
            }

            else if (option == 3)
            {
                if (waiting.isEmpty())
                {
                    System.out.println("There are no students waiting.");
                }
                else
                {
                    for (int i = 0; i < waiting.size(); i++)
                    {
                        String name = waiting.get(i);
                        System.out.println(name);
                    }
                }
            }

            else if (option == 4)
            {
                break;
            }

            else if (option == 5) 
            {
                System.out.print("Delete the list? (yes/no): ");
                 String answer = scnr.nextLine();

                if (answer.equalsIgnoreCase("yes")) {
                    waiting.clear();
                    System.out.println("Waiting list cleared.");
                } 
                else 
                {
                    System.out.println("Reset canceled.");
                    count = 0;
                }
            }

            else 
            {
                System.out.println("Invalid option.");
            }
        }
        scnr.close();
    }
}