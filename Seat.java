public class Seat {
    private boolean Taken;
    private int priceOfSeat;

    public Seat(boolean taken,  int priceOfSeat) {
        this.Taken = taken;
        this.priceOfSeat = priceOfSeat;
    }

    public boolean isTaken(){
        return Taken;
    }

    public boolean seatTaken(boolean taken){
        return this.Taken = taken;
    }

    public int getPriceOfSeat(){return this.priceOfSeat;}
    @Override
    public String toString() {
        return Taken ? "Taken" : "Free";
    }
}
