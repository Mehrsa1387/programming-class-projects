import java.util.ArrayList;
import java.util.List;

public class User {
    private Seat seat;
    private String name;
    private String chosenMovie;
    private int balance;
    private final List<Ticket> tickets = new ArrayList<>();

    public User(String name, Seat seat, String chosenMovie, int balance) {
        this.name = name;
        this.seat = seat;
        this.chosenMovie = chosenMovie;
        this.balance = balance;
    }

    public Seat setSeat(Seat seat) { return this.seat = seat; }
    public Seat getSeat() { return this.seat; }
    public String setChosenMovie(String chosenMovie) { return this.chosenMovie = chosenMovie; }
    public String getName(){ return this.name; }
    public int getBalance() { return balance; }
    public int setBalance(int balance) { return this.balance = balance; }

    public List<Ticket> getTickets() { return tickets; }
    public void addTicket(Ticket t) { tickets.add(t); }
    public Ticket removeTicket(int index) { return tickets.remove(index); }
    public boolean hasTickets() { return !tickets.isEmpty(); }
}
