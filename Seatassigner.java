
import java.util.Random;

public class Seatassigner {


    public static Seat[] createSeats(int numberOfSeats) {
        Seat[] seats = new Seat[numberOfSeats];
        Random random = new Random();

        for (int i = 0; i < numberOfSeats; i++) {
            boolean isTaken = random.nextBoolean(); // randomly true or false
            seats[i] = new Seat(isTaken,115);
        }

        return seats;
    }
}



