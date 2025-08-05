import java.util.Scanner;

public class userinfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your roll number: ");
        String rollNo = input.nextLine();

        System.out.print("Enter your course: ");
        String course = input.nextLine();

        System.out.print("Enter your last semester percentage: ");
        double percentage = input.nextDouble();
        input.nextLine(); // consume newline

        System.out.print("Enter your mobile number: ");
        String mobile = input.nextLine();

        System.out.print("Enter your PAN number: ");
        String pan = input.nextLine();

        System.out.print("Enter your Aadhar number: ");
        String aadhar = input.nextLine();

        System.out.print("Enter your address: ");
        String address = input.nextLine();

        System.out.print("Enter your email: ");
        String email = input.nextLine();

        System.out.print("Enter your city: ");
        String city = input.nextLine();

        // Displaying user information
        System.out.println("\n===== User Information =====");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Last Semester %: " + percentage);
        System.out.println("Mobile No: " + mobile);
        System.out.println("PAN No: " + pan);
        System.out.println("Aadhar No: " + aadhar);
        System.out.println("Address: " + address);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);
    }
}
