import java.util.*;

public class MovieTicketBookingSystem {

   
    static HashMap<String, String> users = new HashMap<>();
    static HashMap<String, boolean[]> seatMap = new HashMap<>();

  
    static Stack<Integer> undoStack = new Stack<>();
    static Queue<String> bookingQueue = new LinkedList<>();

   
    static ArrayList<String> movies = new ArrayList<>();
    static ArrayList<Integer> prices = new ArrayList<>();
    static ArrayList<String> bookingHistory = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initializeMovies();
        initializeSeats();

        while (true) {
            System.out.println("\n1. Signup\n2. Login\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) signup();
            else if (choice == 2) login();
            else break;
        }
    }

    //INITIALIZE
    static void initializeMovies() {
        movies.add("Paradise");
        movies.add("Peddi");
        movies.add("Dhurandhar 2");
        movies.add("Decoit");

        prices.add(350);
        prices.add(250);
        prices.add(280);
        prices.add(300);
    }

    static void initializeSeats() {
        for (String movie : movies) {
            seatMap.put(movie, new boolean[10]);         }
    }

    //SIGNUP
    static void signup() {
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        users.put(user, pass); 
        System.out.println("Signup Successful!");
    }

    //LOGIN
    static void login() {
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (users.containsKey(user) && users.get(user).equals(pass)) {
            System.out.println("Login Successful!");
            userMenu(user);
        } else {
            System.out.println("Invalid Credentials!");
        }
    }

    //USER MENU
    static void userMenu(String user) {

        while (true) {
            System.out.println("\n1. View Movies");
            System.out.println("2. Sort Movies by Price");
            System.out.println("3. Search Movie");
            System.out.println("4. Book Seat");
            System.out.println("5. Undo Last Booking");
            System.out.println("6. View Booking History");
            System.out.println("7. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: displayMovies(); break;
                case 2: sortMovies(); break;
                case 3: searchMovie(); break;
                case 4: bookSeat(user); break;
                case 5: undoBooking(); break;
                case 6: viewHistory(); break;
                case 7: return;
            }
        }
    }

    //SORT
    static void sortMovies() {
        List<String> tempMovies = new ArrayList<>(movies);
        List<Integer> tempPrices = new ArrayList<>(prices);

        List<Integer> sortedPrices = new ArrayList<>(tempPrices);
        Collections.sort(sortedPrices);  

        System.out.println("Movies Sorted by Price:");
        for (Integer price : sortedPrices) {
            int index = tempPrices.indexOf(price);
            System.out.println(tempMovies.get(index) + " - ₹" + price);
        }
    }

    //BINARY SEARCH
    static void searchMovie() {
        List<String> sortedMovies = new ArrayList<>(movies);
        Collections.sort(sortedMovies);  // Required before binary search

        System.out.print("Enter movie name: ");
        String name = sc.nextLine();

        int index = Collections.binarySearch(sortedMovies, name);

        if (index >= 0)
            System.out.println("Movie Found: " + sortedMovies.get(index));
        else
            System.out.println("Movie Not Found");
    }

    //BOOK SEAT
    static void bookSeat(String user) {

        displayMovies();

        System.out.print("Enter Movie Name: ");
        String movie = sc.nextLine();

        if (!seatMap.containsKey(movie)) {
            System.out.println("Invalid Movie!");
            return;
        }

        boolean[] seats = seatMap.get(movie);

        System.out.print("Available Seats: ");
        for (int i = 0; i < seats.length; i++) {
            if (!seats[i]) System.out.print(i + " ");
        }

        System.out.print("\nEnter Seat Number: ");
        int seatNo = sc.nextInt();

        if (!seats[seatNo]) {

            bookingQueue.add(user);  
            seats[seatNo] = true;    
            undoStack.push(seatNo);   

            bookingHistory.add("User: " + user +
                    " | Movie: " + movie +
                    " | Seat: " + seatNo);  

            System.out.println("Seat Booked Successfully!");

        } else {
            System.out.println("Seat Already Booked!");
        }
    }

    //UNDO
    static void undoBooking() {

        if (!undoStack.isEmpty()) {
            int seatNo = undoStack.pop();
            System.out.println("Last seat booking undone: Seat " + seatNo);
        } else {
            System.out.println("No booking to undo!");
        }
    }

    //DISPLAY
    static void displayMovies() {
        for (int i = 0; i < movies.size(); i++) {
            System.out.println(movies.get(i) + " - ₹" + prices.get(i));
        }
    }

    static void viewHistory() {
        if (bookingHistory.isEmpty()) {
            System.out.println("No Bookings Yet!");
        } else {
            for (String record : bookingHistory)
                System.out.println(record);
        }
    }
}