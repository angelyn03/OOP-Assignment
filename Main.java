package pkg2023assm;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserRegistration userRegistration = new UserRegistration();
        VendorRegistration vendorRegistration = new VendorRegistration();
        List<Seminar> seminars = new ArrayList<>();
        VendorSeminarRegistration seminarRegistration = new VendorSeminarRegistration();
      
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("         Welcome to Seminar \n --------------------------------");
            System.out.print("1. User   2. Vendor\nPlease select your identity: ");
            int identity = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (identity) {
                case 1 ->{
                    processUserMenu(userRegistration, seminars, seminarRegistration, scanner);}

                case 2 ->{
                    processVendorMenu(vendorRegistration, scanner);}
                default ->{
                    System.out.println("Invalid identity. Try again.");}}  } }

    private static void processUserMenu(UserRegistration userRegistration, List<Seminar> seminars, VendorSeminarRegistration seminarRegistration, Scanner scanner) {
        while (true) {
            System.out.println("\n1. User Register");
            System.out.println("2. User Login");
            System.out.println("3. Forget Password");
            System.out.println("4. Back to Identity Selection");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1->{
                    registerPage(userRegistration, scanner);}
                case 2 ->{
                    loginPage(userRegistration,seminars, seminarRegistration, scanner);}
                case 3 ->{
                    forgetPassword(userRegistration, scanner);}
                case 4 ->{
                    return; }// Go back to the identity selection
                default ->{
                    System.out.println("Invalid choice. Try again.");}
 }   } }
    private static void processVendorMenu(VendorRegistration vendorRegistration, Scanner scanner) {
        while (true) {
            System.out.println("\n1. Vendor Register");
            System.out.println("2. Vendor Login");
            System.out.println("3. Forget Password");
            System.out.println("4. Back to Identity Selection");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1->{
                    registerPage(vendorRegistration, scanner);}
                case 2 ->{
                    loginPage(vendorRegistration, scanner);}
                case 3 ->{
                    forgetPassword(vendorRegistration, scanner);}
                case 4 ->{
                    return; }// Go back to the identity selection
                default ->{
                    System.out.println("Invalid choice. Try again.");
            
              
            } }}}
    private static void registerPage(UserRegistration userRegistration, Scanner scanner) {
         System.out.print("\033[H\033[2J");  
        System.out.flush();  

        System.out.println(     " Register Account");
        System.out.println("----------------------------------");
        System.out.print("Enter userId: ");
        String userId = scanner.nextLine();
        System.out.print("Enter  username: ");
        String userName = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter  password: ");
        String password = scanner.nextLine();

        if (userRegistration.registerUser(userName, email, userId, password)) {
            System.out.println(" Registration successful.");
        } else {
            System.out.println("This ID or Email already registered. Please go to login.");
        }
    }
    private static void registerPage(VendorRegistration vendorRegistration, Scanner scanner) {
         System.out.print("\033[H\033[2J");  
        System.out.flush();  

        System.out.println(     " Register Account");
        System.out.println("----------------------------------");
        System.out.print("Enter  userId: ");
        String userId = scanner.nextLine();
        System.out.print("Enter  username: ");
        String vendorName = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter  password: ");
        String password = scanner.nextLine();

        if (vendorRegistration.registerVendor(vendorName, email, userId, password)) {
            System.out.println(" Registration successful.");
        } else {
            System.out.println("This ID or Email already registered. Please go to login.");
        }
    }
    private static void loginPage(UserRegistration userRegistration, List<Seminar> seminars, VendorSeminarRegistration seminarRegistration, Scanner scanner) {
        SeminarBooking seminarBooking =new SeminarBooking();
        System.out.println("\n******************************");
        System.out.println( " Login Account");
        System.out.println("******************************");
        System.out.println();
        System.out.print("Enter  ID: ");
        String loginUserId = scanner.nextLine();
        System.out.print("Enter  password: ");
        String loginUserPassword = scanner.nextLine();

        if (userRegistration.authenticateUser(loginUserId, loginUserPassword)) {
            System.out.println(" Login successful.");
//            System.out.print("\033[H\033[2J");  
//            System.out.flush();
            SeminarOption(seminars,seminarRegistration, seminarBooking,scanner);
        } else {
            System.out.println("Login failed. Invalid ID or password.");
        }
//        try {
//    if (System.getProperty("os.name").contains("Windows")) {
//        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
//    } else {
//        new ProcessBuilder("clear").inheritIO().start().waitFor();
//    }
//} catch (Exception e) {
//    e.printStackTrace();
//}
    }
    private static void loginPage(VendorRegistration vendorRegistration, Scanner scanner) {
        VendorSeminarRegistration seminarRegistration =new VendorSeminarRegistration();
        System.out.println("\n******************************");
        System.out.println( " Login Account");
        System.out.println("******************************");
        System.out.println();
        System.out.print("Enter ID: ");
        String loginVendorId = scanner.nextLine();
        System.out.print("Enter  password: ");
        String loginVendorPassword = scanner.nextLine();

        if (vendorRegistration.authenticateVendor(loginVendorId, loginVendorPassword)) {
            System.out.println( " Login successful.");
            SeminarRegistration(seminarRegistration,scanner,loginVendorId);
        } else {
            System.out.println("Login failed. Invalid  ID or password.");
        }
    }
    private static void forgetPassword(UserRegistration userRegistration, Scanner scanner) {
        System.out.println("\n******************************");
        System.out.println("Forget Password Page");
        System.out.println("******************************");
        System.out.print("Enter  ID: ");
        String forgetUserId = scanner.nextLine();
        System.out.print("Please enter email to verify: ");
        String verifyEmail = scanner.nextLine();

        User user = userRegistration.findUserById(verifyEmail, forgetUserId);
        if (user != null) {
            System.out.println("Your password is: " + user.getPassword());
        } else {
            System.out.println( " ID or Email is not correct. Please check and try again.");
        }}
    private static void forgetPassword(VendorRegistration vendorRegistration, Scanner scanner) {
        System.out.println("\n******************************");
        System.out.println("Forget Password Page");
        System.out.println("******************************");
        System.out.print("Enter  ID: ");
        String forgetVendorId = scanner.nextLine();
        System.out.print("Please enter email to verify: ");
        String verifyEmail = scanner.nextLine();

        Vendor vendor = vendorRegistration.findVendorById(verifyEmail, forgetVendorId);
        if (vendor!= null) {
            System.out.println("Your password is: " + vendor.getPassword());
        } else {
            System.out.println( " ID or Email is not correct. Please check and try again.");
        }}
    private static void SeminarRegistration(VendorSeminarRegistration seminarRegistration,Scanner scanner,String VendorId){
     while (true) {
            System.out.println("\nVendor Seminar Registration Menu:");
            System.out.println("1. Register Seminar");
            System.out.println("2. View registered seminars ");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1->{
                    System.out.println("\n******************************");
                    System.out.println("Register a New Seminar");
                    System.out.println("******************************");
                    System.out.println();
                    System.out.println("Please enter the vendor ID");
                    VendorId=scanner.nextLine();
                    System.out.println("Please select the category:\n1.Health&Wellness 2.Leadership 3.Personal Development");
                    int category=scanner.nextInt();  scanner.nextLine();
                    System.out.print("Please Enter Seminar Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Please Enter Seminar Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    System.out.print("Please Enter Seminar Time (HH:MM AM/PM)");
                    String time=scanner.nextLine();
                    seminarRegistration.saveSeminarInfo(category,title,date,time,VendorId);
                    System.out.println("Seminar already registered. Will jump to menu,please select '2' and view the information.\n Once the Seminar location is confirmed, the vendor will be contacted" );}
                
                    case 2 ->{
                         System.out.print("Enter your Vendor ID: ");
                        VendorId = scanner.nextLine();
                        System.out.println(seminarRegistration.toString(VendorId));
                        
                }
                    case 3 ->{
                     return; 
                    }
                   
                    
                }}}

    public static void SeminarOption(List<Seminar> seminars, VendorSeminarRegistration seminarRegistration, SeminarBooking seminarBooking,Scanner scanner){
        while(true){
            System.out.println("\n\n********************");
            System.out.printf("%12s", "Menu");
            System.out.println("\n********************");
            System.out.println("1. View Seminar List");
            System.out.println("2. Booking Seminar");
            System.out.println("3. Exit");
            System.out.print("Enter your selection -> ");
            int selection = scanner.nextInt();
            scanner.nextLine();

            switch(selection){
                case 1 -> {
                    ShowSeminar(seminars, seminarRegistration);
                }
                case 2 -> {
                    Booking(seminarBooking,scanner);
                }
                case 3 -> {
                    return;
                }
                default -> {
                    System.err.println("Invalid input. Please try again.");

                }
            }
        }
    }
    
//    public static void ShowSeminar(){
//        VendorSeminarRegistration registration = new VendorSeminarRegistration();
//        List<Seminar> allSeminars = registration.getAllSeminars();
//        ShowSeminar showSeminars = new ShowSeminar();
//        showSeminars.displaySeminars(allSeminars);
//        
//    }
    
    public static void ShowSeminar(List<Seminar> seminars, VendorSeminarRegistration seminarRegistration) {
        System.out.println("\n----------------------------------------      SEMINAR LIST       -----------------------------------------");
        System.out.printf("%-4s %-25s %-22s %-10s %-10s %-15s %-9s\n", "No.", "Title", "Category", "Date", "Time", "Fees(RM)", "Available Seat");

        int number = 0;
        for (Seminar seminar : seminars) {
            ++number;
            double seminarFee = seminarRegistration.getSeminarFee(seminar.getCategory());
            System.out.printf("%-5d %-25s %-22s %-10s %-10s RM%-11.2f %-9d\n", number, seminar.getTitle(), seminarRegistration.getCategoryName(seminar.getCategory()), seminar.getDate(), seminar.getTime(), seminarFee, seminar.getAvailableSeats());
        }
    }
    
    public static void Booking(SeminarBooking seminarBooking,Scanner scanner){
        System.out.println("\n---------- Seminar Booking ----------");
        System.out.print("Enter seminar title to book: ");
        String titleInput = scanner.nextLine();

        System.out.print("Enter the number of seats to book: ");
        int numSeats = scanner.nextInt();
        scanner.nextLine();

        //SeminarBooking.bookSeminar(titleInput, numSeats);
        String bookingResult = SeminarBooking.bookSeminar(titleInput, numSeats);
        System.out.println(bookingResult);
    }
}






