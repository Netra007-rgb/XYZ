import java.time.*;
import java.util.*;

public class demo2 {
    
    static class User {
        String name;
        LocalDate dob;
        String[] hobbies;
        String[] activities;
        String password;
        
        User(String name, LocalDate dob, String[] hobbies, String[] activities, String password) {
            this.name = name;
            this.dob = dob;
            this.hobbies = hobbies;
            this.activities = activities;
            this.password = password;
        }
    }
    
    static class Activity {
        LocalDate date;
        String activityName;
        double startTime;
        double endTime;
        String category;
        
        Activity(LocalDate date, String activityName, double startTime, double endTime, String category) {
            this.date = date;
            this.activityName = activityName;
            this.startTime = startTime;
            this.endTime = endTime;
            this.category = category;
        }
    }
    
    static Map<String, User> userDatabase = new HashMap<>();
    static Map<String, Activity[]> userActivities = new HashMap<>();
    static User loggedInUser = null;
    static Scanner scanner = new Scanner(System.in);
    
    static Map<String, String> activityCategories = new HashMap<>();
    
    public static void main(String[] args) {
        initializeActivityDatabase();
        showMainMenu();
    }
    
    static void initializeActivityDatabase() {
        activityCategories.put("reading", "learning");
        activityCategories.put("coding", "productivity");
        activityCategories.put("sleeping", "waste");
        activityCategories.put("gaming", "waste");
        activityCategories.put("exercise", "productivity");
        activityCategories.put("meditation", "learning");
        activityCategories.put("working", "productivity");
        activityCategories.put("scrolling", "waste");
    }
    
    static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Personal Time Optimization System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    static void registerUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter date of birth (yyyy-MM-dd): ");
        LocalDate dob = LocalDate.parse(scanner.nextLine());
        
        System.out.print("Enter hobbies (comma-separated): ");
        String[] hobbies = scanner.nextLine().split(",");
        
        System.out.print("Enter activities (comma-separated): ");
        String[] activities = scanner.nextLine().split(",");
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Confirm password: ");
        String confirmPassword = scanner.nextLine();
        
        if (password.equals(confirmPassword)) {
            userDatabase.put(name, new User(name, dob, hobbies, activities, password));
            userActivities.put(name, new Activity[100]);
            System.out.println("Registration successful!");
        } else {
            System.out.println("Passwords don't match!");
        }
    }
    
    static void loginUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        if (userDatabase.containsKey(name) && userDatabase.get(name).password.equals(password)) {
            loggedInUser = userDatabase.get(name);
            showUserMenu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }
    
    static void showUserMenu() {
        while (loggedInUser != null) {
            System.out.println("\n===Welcome " + loggedInUser.name+" ===");
            System.out.println("=== User Menu ===");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Record Today's Track");
            System.out.println("4. View Previous Track");
            System.out.println("5. View Overall Productive Report");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    viewProfile();
                    break;
                case 2:
                    editProfile();
                    break;
                case 3:
                    recordTodayTrack();
                    break;
                case 4:
                    viewPreviousTrack();
                    break;
                case 5:
                    viewProductiveReport();
                    break;
                case 6:
                    loggedInUser = null;
                    System.out.println("Logged out successfully!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    static void viewProfile() {
        System.out.println("\n=== User Profile ===");
        System.out.println("Name: " + loggedInUser.name);
        System.out.println("DOB: " + loggedInUser.dob);
        System.out.println("Hobbies: " + loggedInUser.hobbies);
        System.out.println("Activities: " + loggedInUser.activities);
    }
    
    static void editProfile() {
        System.out.println("1. Edit Name");
        System.out.println("2. Edit DOB");
        System.out.println("3. Edit Hobbies");
        System.out.println("4. Edit Activities");
        System.out.print("Choose: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                System.out.print("New name: ");
                loggedInUser.name = scanner.nextLine();
                break;
            case 2:
                System.out.print("New DOB (yyyy-MM-dd): ");
                loggedInUser.dob = LocalDate.parse(scanner.nextLine());
                break;
            case 3:
                System.out.print("New hobbies: ");
                loggedInUser.hobbies = scanner.nextLine().split(",");
                break;
            case 4:
                System.out.print("New activities: ");
                loggedInUser.activities = scanner.nextLine().split(",");
                break;
        }
        System.out.println("Profile updated!");
    }
    
    static void recordTodayTrack() {
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        
        Activity[] todayActivities = new Activity[100];
        int activityCount = 0;
        
        while (true) {
            System.out.print("Enter activity name (or 'done' to finish): ");
            String activityName = scanner.nextLine();
            if (activityName.equalsIgnoreCase("done")) break;
            
            System.out.print("Start time (0-23): ");
            double startTime = scanner.nextDouble();
            System.out.print("End time (0-23): ");
            double endTime = scanner.nextDouble();
            scanner.nextLine();
            
            String category;
            if (activityCategories.containsKey(activityName.toLowerCase())) {
                category = activityCategories.get(activityName.toLowerCase());
            } else {
                System.out.print("New activity! Categorize (productivity/learning/waste): ");
                category = scanner.nextLine();
                activityCategories.put(activityName.toLowerCase(), category);
            }
            
            todayActivities[activityCount] = new Activity(date, activityName, startTime, endTime, category);
            activityCount++;
        }
        
        Activity[] userActArray = userActivities.get(loggedInUser.name);
        int currentCount = 0;
        for (Activity a : userActArray) {
            if (a != null) currentCount++;
        }
        for (int i = 0; i < activityCount; i++) {
            userActArray[currentCount + i] = todayActivities[i];
        }
        
        Activity[] toPass = new Activity[activityCount];
        for (int i = 0; i < activityCount; i++) {
            toPass[i] = todayActivities[i];
        }
        generateSuggestions(toPass);
    }
    
    static void generateSuggestions(Activity[] activities) {
        System.out.println("\n=== Productivity Report & Suggestions ===");
        double productiveTime = 0, wasteTime = 0, learningTime = 0;
        
        for (Activity a : activities) {
            double duration = a.endTime - a.startTime;
            switch (a.category) {
                case "productivity":
                    productiveTime += duration;
                    break;
                case "waste":
                    wasteTime += duration;
                    break;
                case "learning":
                    learningTime += duration;
                    break;
            }
        }
        
        System.out.println("Productive time: " + productiveTime + " hours");
        System.out.println("Learning time: " + learningTime + " hours");
        System.out.println("Wasted time: " + wasteTime + " hours");
        
        String[] suggestions = new String[8];
        suggestions[0] = "Try reading a book during idle time";
        suggestions[1] = "Consider learning a new skill";
        suggestions[2] = "Practice meditation for better focus";
        suggestions[3] = "Take a walk to refresh your mind";
        suggestions[4] = "Write in a journal to reflect";
        suggestions[5] = "Listen to educational podcasts";
        suggestions[6] = "Practice coding challenges";
        suggestions[7] = "Engage in creative writing";
        
        System.out.println("\nSuggestion: " + suggestions[new Random().nextInt(suggestions.length)]);
    }
    
    static void viewPreviousTrack() {
        Activity[] activities = userActivities.get(loggedInUser.name);
        System.out.println("\n=== Previous Activities ===");
        for (Activity a : activities) {
            if (a != null) System.out.println(a.date + " - " + a.activityName + " (" + a.category + ")");
        }
    }
    
    static void viewProductiveReport() {
        Activity[] activities = userActivities.get(loggedInUser.name);
        double total = 0, productive = 0;
        for (Activity a : activities) {
            if (a != null) {
                double duration = a.endTime - a.startTime;
                total += duration;
                if (a.category.equals("productivity")) productive += duration;
            }
        }
        System.out.println("\n=== Overall Report ===");
        System.out.println("Total tracked time: " + total + " hours");
        System.out.println("Productive time: " + productive + " hours");
        System.out.println("Productivity ratio: " + (total > 0 ? (productive * 100 / total) : 0) + "%");
    }
}
