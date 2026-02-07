import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        User Mort = new User("Mort", null, null, 1000000);
        Scanner input = new Scanner(System.in);

        System.out.println("Hi There " + Mort.getName() + "! Welcome to M&M Cinema (Maksym and Mehrsa :D)");
//       COMMENT: Fjern comment hvis brugeren skulle kunne selv justere Start beløbet.
//        System.out.println("Before we start, please enter the amount of money you want to put in your balance.");
//        while (true) {
//            try {
//                int balance = input.nextInt();
//                if (balance < 115) {
//                    System.out.println("We're sorry. All tickets for full movies in M&M Cinema are 115 kr. Please enter at least 115 kr.");
//                    continue;
//                }
//                Mort.setBalance(balance);
//                System.out.println("Great! Your balance is now " + Mort.getBalance() + "kr. Let's see what movies are available today!");
//                break;
//            } catch (InputMismatchException e) {
//                System.out.println("Invalid input... Please enter a WHOLE NUMBER (e.g., 115).");
//                input.nextLine();
//            }
//        }

        // Movies & seats DB
        Seat[] seats1 = Seatassigner.createSeats(10);
        Seat[] seats2 = Seatassigner.createSeats(10);
        Seat[] seats3 = Seatassigner.createSeats(10);
        Movie Mov1 = new Movie("Mean Girls", 120, "Monday", seats1);
        Movie Mov2 = new Movie("Brooklyn99", 120, "Monday", seats2);
        Movie Mov3 = new Movie("Minecraft Movie", 120, "Monday", seats3);
        Movie[] movies = { Mov1, Mov2, Mov3 };

        // first ticket
        // note til Christian: denne metode er defineret længere ned
        buyTicket(Mort, input, movies);

        // MENU: buy more / return / quit
        while (true) {
            System.out.println("What would you like to do next?");
            System.out.println("[b] Buy another ticket   [r] Return a ticket   [q] Quit");
            String choice = input.next().trim().toLowerCase();

            switch (choice) {
                case "b":
                    buyTicket(Mort, input, movies);
                    break;
                case "r":
                    returnTickets(Mort, input);
                    break;
                case "q":
                    System.out.println("Okay! Enjoy your movie(s)! Byeeeeee!");
                    return;
                default:
                    System.out.println("muhahhaha! Invalid option. Please type b, r, or q.");
            }
        }
    }


    private static void buyTicket(User Mort, Scanner input, Movie[] movies) {
        System.out.println("Featured Movies:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i].getName());
        }

        // Choose movie
        int movieChoice = 0;
        boolean condition = true;
        while (condition) {
            try {
                System.out.println("Choose a movie (1-" + movies.length + "): ");
                movieChoice = input.nextInt();

                if (movieChoice >= 1 && movieChoice <= movies.length) {
                    Movie selectedMovie = movies[movieChoice - 1];
                    if (selectedMovie.allSeatsTaken()) {
                        System.out.println("There are no seats in this movie!");
                        continue;
                    }
                    condition = false;
                } else {
                    System.out.println("Invalid choice... Please enter a number between 1 and " + movies.length + ".");
                }
            } catch (Exception e) {
                System.out.println("Invalid input... Please enter a NUMBER between 1 and " + movies.length + ".");
                input.nextLine();
            }
        }

        Movie selectedMovie = movies[movieChoice - 1];
        Mort.setChosenMovie(selectedMovie.getName());

        // Show seats
        System.out.println("You chose " + selectedMovie.getName() + ".");
        System.out.println("This movie is " + selectedMovie.getTime() + " minutes.");
        System.out.println("It will be played on " + selectedMovie.getDay() + ".");
        System.out.println("Available Seats for this movie (All seats cost 115 kr.):");
        Seat[] seats = selectedMovie.getSeats();
        for (int i = 0; i < seats.length; i++) {
            System.out.println("Seat " + (i + 1) + ": " + seats[i]);
        }

        // Seat reservation loop :d
        int seatChoice = 0;
        boolean condition2 = true;
        System.out.println("Enter the seat number you want: ");
        while (condition2) {
            try {
                seatChoice = input.nextInt() - 1; // user enters 1 based
            } catch (Exception e) {
                System.out.println("Invalid input... Please enter a NUMBER between 1 and " + seats.length + ".");
                input.nextLine();
                continue;
            }

            if (seatChoice < 0 || seatChoice >= seats.length) {
                System.out.println("Invalid seat number. Try again.");
                continue;
            }
            if (seats[seatChoice].isTaken()) {
                System.out.println("Oops sorry! :( That seat is already taken. Pick another one.");
                continue;
            }

            // Confirming
            System.out.println("You chose Seat " + (seatChoice + 1) + ". Confirm? (y/n)");
            while (true) {
                try {
                    String confirm = input.next().trim().toLowerCase();
                    if (confirm.equals("y")) {
                        seats[seatChoice].seatTaken(true);
                        Mort.setSeat(seats[seatChoice]);
                        Ticket t = new Ticket(selectedMovie, seats[seatChoice]);
                        Mort.addTicket(t);
                        System.out.println("Seat " + (seatChoice + 1) + " reserved successfully for " + selectedMovie.getName() + ". This seat is now taken! :)");
                        Mort.setBalance(Mort.getBalance() - seats[seatChoice].getPriceOfSeat());
                        System.out.println("Your balance is now " + Mort.getBalance() + "kr.");
                        condition2 = false;
                        break;
                    } else if (confirm.equals("n")) {
                        System.out.println("Okay, choose your seat again.");
                        break;
                    } else {
                        throw new IllegalArgumentException("Invalid input... Please enter 'y' or 'n'.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    input.nextLine();
                }
            }
        }
    }

    private static void returnTickets(User Mort, Scanner input) {
        if (!Mort.hasTickets()) {
            System.out.println("You have no tickets to return.");
            return;
        }
        //Return Process
        while (true) {
            System.out.println("You currently have these tickets:");
            for (int i = 0; i < Mort.getTickets().size(); i++) {
                System.out.println((i + 1) + ". " + Mort.getTickets().get(i));
            }

            System.out.println("Would you like to return one? (y/n)");
            String ret = input.next().trim().toLowerCase();
            if (ret.equals("n")) {
                System.out.println("Ticket(s) kept.");
                return; // back to menu
            } else if (!ret.equals("y")) {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
                continue;
            }

            System.out.println("Enter the number of the ticket to return:");
            String idxStr = input.next().trim();
            int number;
            try {
                number = Integer.parseInt(idxStr) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (number < 0 || number >= Mort.getTickets().size()) {
                System.out.println("That ticket number doesn’t exist.");
                continue;
            }

            Ticket toReturn = Mort.getTickets().get(number);
            System.out.println("Confirm return of: " + toReturn + " (y/n)");
            String confirm2 = input.next().trim().toLowerCase();
            if (!confirm2.equals("y")) {
                System.out.println("Ticket not returned.");
                continue;
            }

            //refund
            toReturn.getSeat().seatTaken(false);
            Mort.setBalance(Mort.getBalance() + toReturn.getPrice());
            Mort.removeTicket(number);
            if (Mort.getSeat() == toReturn.getSeat()) {
                Mort.setSeat(null);
            }
            System.out.println("Ticket returned. Your balance is now " + Mort.getBalance() + " kr.");

            if (!Mort.hasTickets()) {
                System.out.println("You have no more tickets.");
                return;
            }
        }
    }
}
