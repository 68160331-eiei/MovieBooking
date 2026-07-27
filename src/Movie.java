public class Movie {
    private String title;
    private String genre;
    private String duration;
    private char[][] seats; // Seating chart specific to each movie

    public Movie(String title, String genre, String duration) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;

        // Initialize a 5x5 seating grid ('A' to 'E' rows, columns 1 to 5)
        this.seats = new char[][] {
                {'O', 'O', 'O', 'O', 'O'},
                {'O', 'O', 'O', 'O', 'O'},
                {'O', 'O', 'O', 'O', 'O'},
                {'O', 'O', 'O', 'O', 'O'},
                {'O', 'O', 'O', 'O', 'O'}
        };

        // Set seat A1 as already booked ('X') for all movies
        this.seats[0][0] = 'X';
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getDuration() {
        return duration;
    }

    public char[][] getSeats() {
        return seats;
    }
}