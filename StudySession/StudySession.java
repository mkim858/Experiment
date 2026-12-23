package StudySession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.File;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scnr = new Scanner(System.in);
        ArrayList<StudySession> sessions = new ArrayList<>();
        File savedFile = new File("study-sessions.txt");

        if (savedFile.exists()) 
        {
            Scanner fileScanner = new Scanner(savedFile);

            while (fileScanner.hasNextLine()) 
            {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\|");

                String name = parts[0];
                int minutes = Integer.parseInt(parts[1]);

                StudySession session = new StudySession(name, minutes);
                sessions.add(session);
            }

            fileScanner.close();
        }

        while (true) {
            System.out.println("1. Add the duration of studying: ");
            System.out.println("2. Show all study records: ");
            System.out.println("3. Show total time by course: ");
            System.out.println("4. End");
            System.out.println("5. Reset all study records");

            System.out.print("Choose an option: ");
            int option = scnr.nextInt();
            scnr.nextLine();

            if (option == 1) 
            {

                System.out.print("Enter the course name: ");
                String name = scnr.nextLine();

                System.out.print("Enter the study time in minutes: ");
                int time = scnr.nextInt();
                scnr.nextLine();

                if (time <= 0) 
                    {
                    System.out.println("Enter a positive number of minutes.");
                    }
                else 
                    {
                    StudySession session = new StudySession(name, time);
                    sessions.add(session);
                    }
            }

            else if (option == 2)
            {
                for (int i = 0; i < sessions.size(); i++)
                {
                    StudySession session = sessions.get(i);
                    System.out.println(session.getName() + " - " + session.getMinutes() + " minutes.");
                }
            }

            else if (option == 3)
            {
                System.out.println("Enter the subject: ");
                String subject = scnr.nextLine();
                int total = 0;

                for (int i = 0; i < sessions.size(); i++)
                {
                    StudySession session = sessions.get(i);
                    if (session.getName().equalsIgnoreCase(subject))
                    {
                        total += session.getMinutes();
                    }
                }
                System.out.println(subject + " - " + total + " minutes.");
            }

            else if (option == 4)
            {
                break;
            }
            else if (option == 5) 
            {
                System.out.print("Delete all study records? (yes/no): ");
                 String answer = scnr.nextLine();

                if (answer.equalsIgnoreCase("yes")) {
                    sessions.clear();
                    System.out.println("All study records cleared.");
                } 
                else 
                {
                    System.out.println("Reset canceled.");
                }
            }
            else
            {
                System.out.println("Invalid option.");
            }
        }
        PrintWriter writer = new PrintWriter("study-sessions.txt");


        for (int i = 0; i < sessions.size(); i++)
                {
                    StudySession session = sessions.get(i);
                    writer.println(session.getName() + "|" + session.getMinutes());
                }

        writer.close();
        scnr.close();
    }
}
