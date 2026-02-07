public class Ticket {
    private final Movie movie;
    private final Seat seat;

    public Ticket(Movie movie, Seat seat) {
        this.movie = movie;
        this.seat = seat;
    }

    public Movie getMovie() { return movie; }
    public Seat getSeat() { return seat; }

    public int getPrice() { return seat.getPriceOfSeat(); }

    @Override
    public String toString() {
        return movie.getName() + " | " + movie.getDay() + " " + movie.getTime() + "m | Seat: " + seat;
    }
}
