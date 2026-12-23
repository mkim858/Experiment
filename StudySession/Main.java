package StudySession;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        ArrayList<StudySession> sessions = new ArrayList<>();

        while (true) {
            System.out.println("1. Add the duration of studying: ");
            System.out.println("2. Show all study records: ");
            System.out.println("3. Show total time by course: ");
            System.out.println("4. End");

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
            else
            {
                System.out.println("Invalid option.");
            }
        }
        scnr.close();
    }
}
