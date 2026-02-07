
public class Movie {
    private String name;
    private String day;
    private int time;
    private Seat[] seats;



    public Movie(String name, int time, String day, Seat[] seats) {
        this.name = name;
        this.day = day;
        this.time = time;
        this.seats = seats;

    }
    public String getName() {
        return name;
    }
    public String getDay(){
        return day;
    }
    public int getTime(){
        return time;
    }
    public Seat[] getSeats(){return seats;}

    public boolean allSeatsTaken() {
        for (Seat seat : seats) {
            if (!seat.isTaken()) {
                return false;
            }
        }
        return true;
    }

}
