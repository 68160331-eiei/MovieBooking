    import java.util.HashMap;
    import java.util.Map;
    import java.util.Scanner;

    public class MovieBookingSystem {

        // Method to display the seating chart and handle seat selection & tiered pricing calculation
        public static boolean selectSeats(Scanner scanner, Movie selectedMovie) {
            char[][] seats = selectedMovie.getSeats();
            char[] rowLabels = {'A', 'B', 'C', 'D', 'E'};

            // Pricing configuration
            final double NORMAL_PRICE = 160.0; // Rows A, B, C
            final double VIP_PRICE = 250.0;    // Rows D, E (VIP Zone)

            // Track booking details
            int bookedSeatCount = 0;
            double totalPrice = 0.0;

            while (true) {
                System.out.println("\n========================================");
                System.out.println("          🎬 SEATING CHART 🎬           ");
                System.out.println("========================================");
                System.out.println("Movie: " + selectedMovie.getTitle());
                System.out.println("Pricing:");
                System.out.println("- Rows A-C (Normal): " + NORMAL_PRICE + " Baht / Seat");
                System.out.println("- Rows D-E (VIP):    " + VIP_PRICE + " Baht / Seat");
                System.out.println("Legend: [O] Available  [X] Booked\n");

                // Print column headers
                System.out.print("    ");
                for (int col = 1; col <= 5; col++) {
                    System.out.print(col + " ");
                }
                System.out.println();

                // Print rows
                for (int i = 0; i < seats.length; i++) {
                    System.out.print(" " + rowLabels[i] + "  ");
                    for (int j = 0; j < seats[i].length; j++) {
                        System.out.print(seats[i][j] + " ");
                    }
                    System.out.println();
                }
                System.out.println("----------------------------------------");

                // Prompt user for seat selection
                System.out.print("Enter row to book (A-E) or type 'Q' to finish: ");
                String rowInput = scanner.next().trim().toUpperCase();

                if (rowInput.equals("Q")) {
                    break;
                }

                if (rowInput.length() != 1) {
                    System.out.println("❌ Invalid input. Please try again.");
                    continue;
                }

                char rowChar = rowInput.charAt(0);
                int rowIndex = -1;

                // Map row character to array index (0-4)
                for (int i = 0; i < rowLabels.length; i++) {
                    if (rowLabels[i] == rowChar) {
                        rowIndex = i;
                        break;
                    }
                }

                if (rowIndex == -1) {
                    System.out.println("❌ Invalid row. Please try again.");
                    continue;
                }

                System.out.print("Enter column number (1-5): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("❌ Invalid input. Please try again.");
                    scanner.next(); // Clear invalid input
                    continue;
                }

                int colNumber = scanner.nextInt();
                int colIndex = colNumber - 1;

                if (colIndex < 0 || colIndex >= 5) {
                    System.out.println("❌ Invalid column. Please try again.");
                    continue;
                }

                // Check if the seat is already booked ('X')
                if (seats[rowIndex][colIndex] == 'X') {
                    System.out.println("\n----------------------------------------");
                    System.out.println("⚠️ WARNING: Seat " + rowChar + colNumber + " is ALREADY booked!");
                    System.out.println("❌ Please try again with a different seat.");
                    System.out.println("----------------------------------------");
                } else {
                    // Book the seat by changing 'O' to 'X'
                    seats[rowIndex][colIndex] = 'X';
                    bookedSeatCount++;

                    // Determine price based on row (Rows D and E are VIP index 3 and 4)
                    double seatPrice = (rowIndex >= 3) ? VIP_PRICE : NORMAL_PRICE;
                    totalPrice += seatPrice;

                    System.out.println("\n========================================");
                    System.out.println("✅ Successfully booked seat: " + rowChar + colNumber);
                    System.out.println("Price: " + seatPrice + " Baht");
                    System.out.println("========================================");

                    // Ask if the user wants to book another seat
                    System.out.print("Would you like to book another seat? (y/n): ");
                    String continueChoice = scanner.next().trim().toLowerCase();
                    if (!continueChoice.equals("y")) {
                        break;
                    }
                }
            }

            // Display booking summary and total price if any seats were booked
            if (bookedSeatCount > 0) {
                System.out.println("\n========================================");
                System.out.println("          🧾 BOOKING SUMMARY 🧾         ");
                System.out.println("========================================");
                System.out.println("Movie: " + selectedMovie.getTitle());
                System.out.println("Total Seats Booked: " + bookedSeatCount);
                System.out.println("----------------------------------------");
                System.out.println("TOTAL AMOUNT TO PAY: " + totalPrice + " Baht");
                System.out.println("========================================");
                System.out.println("Thank you for booking with us!");
            } else {
                System.out.println("\nNo seats were booked. Booking session ended.");
            }

            return true;
        }

        public static void main(String[] args) {
            // Initialize movie database using HashMap
            Map<Integer, Movie> movieDatabase = new HashMap<>();
            movieDatabase.put(1, new Movie("Avengers: Endgame", "Action / Sci-Fi", "3h 1m"));
            movieDatabase.put(2, new Movie("Interstellar", "Adventure / Sci-Fi", "2h 49m"));
            movieDatabase.put(3, new Movie("Spirited Away", "Animation / Fantasy", "2h 5m"));
            movieDatabase.put(4, new Movie("The Dark Knight", "Action / Crime", "2h 32m"));

            Scanner scanner = new Scanner(System.in);
            Movie selectedMovie = null;

            // Loop until the user inputs a valid movie choice
            while (selectedMovie == null) {
                System.out.println("========================================");
                System.out.println("     🎬 Welcome to Movie Booking System 🎬     ");
                System.out.println("========================================");
                System.out.println("Please select a movie you would like to watch:\n");

                for (Map.Entry<Integer, Movie> entry : movieDatabase.entrySet()) {
                    Movie movie = entry.getValue();
                    System.out.println("[" + entry.getKey() + "] " + movie.getTitle());
                    System.out.println("    Genre: " + movie.getGenre() + " | Duration: " + movie.getDuration());
                    System.out.println("----------------------------------------");
                }

                System.out.print("\nEnter the movie number (1-4): ");

                if (scanner.hasNextInt()) {
                    int userChoice = scanner.nextInt();

                    if (movieDatabase.containsKey(userChoice)) {
                        selectedMovie = movieDatabase.get(userChoice);
                        System.out.println("\n========================================");
                        System.out.println("✅ You have selected: " + selectedMovie.getTitle());
                        System.out.println("========================================");
                    } else {
                        System.out.println("\n❌ Invalid movie choice. Please try again.\n");
                    }
                } else {
                    System.out.println("\n❌ Error: Please enter numbers only. Please try again.\n");
                    scanner.next(); // Clear invalid input
                }
            }

            // Proceed to seat selection and price calculation system
            selectSeats(scanner, selectedMovie);

            scanner.close();
        }
    }