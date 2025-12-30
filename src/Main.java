import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        JobDAO jobDAO = new JobDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Job");
            System.out.println("2. View Jobs");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Company Name: ");
                    String company = sc.nextLine();

                    System.out.print("Job Role: ");
                    String role = sc.nextLine();

                    System.out.print("Location: ");
                    String location = sc.nextLine();

                    jobDAO.addJob(company, role, location);
                    break;

                case 2:
                    jobDAO.viewJobs();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
