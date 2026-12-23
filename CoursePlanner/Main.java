import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<>();
        int totalCredits = 0;

        System.out.println("Enter maximum credits per semester: ");
        int maxCredits = scnr.nextInt();

        scnr.nextLine(); 

        while (totalCredits < maxCredits) {

            System.out.println("Enter a course name or 'done' : ");
            String name = scnr.nextLine();

            if (name.equalsIgnoreCase("done"))
            {
                break;
            }


        
            System.out.println("Enter the credits of course: ");
            int credits = scnr.nextInt();

            scnr.nextLine(); 

            if (credits <= 0)
            {
                System.out.println("Enter a positive number of credits.");
            }
            else if (totalCredits + credits > maxCredits)
            {
                System.out.println("Out of credits");
            }
            else 
            {
                Course cs = new Course(name , credits);
                courses.add(cs);
                totalCredits += credits;
                System.out.println("Remaining credits are " + (maxCredits - totalCredits));
            }

        }

        for (int i = 0; i < courses.size(); i++)
        {
            Course course = courses.get(i);
            System.out.println(course.getName() + " - " + course.getCredits() + " credits");
        }


        System.out.println("Total credits: " + totalCredits);
        scnr.close();
    }
}