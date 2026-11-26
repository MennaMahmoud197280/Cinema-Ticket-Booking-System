import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Number of Row :");
        int row = input.nextInt();
        input.nextLine();
        System.out.print("Enter The Number of Columns : :");
        int columns = input.nextInt();
        input.nextLine();
        char[][] seats = new char[row][columns];
//        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
        System.out.print("Enter The Number of Movies : ");
        int numberOfMovies = input.nextInt();
        input.nextLine();
        String[] moviesNames = new String[numberOfMovies];

        for (int i = 0; i < numberOfMovies; i++) {
            System.out.print("Enter Movie Name : ");
            moviesNames[i] = input.nextLine();
        }

//        in the beginning all seats are avaliable --> o
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
        int option;
        do{
        option =showMenu(input);
        switch (option) {
            case 1:
                displayAll(seats);
                break;
            case 2:
                System.out.print("Enter Number of seat : ");
                int numberOfSeat = input.nextInt();
                input.nextLine();
                bookSeat(seats, numberOfSeat);
                theOccupancy(seats);
                break;
            case 3:
                System.out.print("To Cancel your booked , please enter your number of seat : ");
                int numberOfBooked = input.nextInt();
                input.nextLine();
                cancelBooking(seats, numberOfBooked);
                break;
            case 4:
                showAllMovies(moviesNames);
                break;
            case 5:
                showNumberOfAvailableAndBookedSeats(seats);
                break;
            case 0:
                System.out.println("Bye!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }while (option != 0);


    }
//    to show menu
    public static  int showMenu(Scanner input){
        System.out.println("--Cinema Booking System--");
        System.out.println("1. Display Seats\n2. Book Seat\n3. Cancel Booking\n4. Show All Movies\n5. Show Available and Booked Seats\n0. Exit");
        System.out.print("Enter your choice : ");

        return input.nextInt();
    }

//    Display all.
    public static void displayAll(char[][] seats){
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

//    Book a seat after validating row and seat numbers.
    public static void bookSeat(char[][] seats,int seatNumber){
        int column=seatNumber%10;
        int row=seatNumber/10;
        if(row>=1&&row<=seats.length){
            row=row-1;
        }else{
            System.out.println("Invalid Seat.");
            return;
        }if(column>=1&&column<=seats[row].length){
            column=column-1;
        }
        else{
            System.out.println("Invalid Seat.");
            return;
        }

        if(seats[row][column]=='O'){
            seats[row][column]='X';
            System.out.println("Booked Seat");
        }else{
            System.out.println("Sorry Seat is not available.");
        }

    }

//    Cancel an existing booking.

    public static void cancelBooking(char[][] seats,int seatNumber){
        int column=seatNumber%10;
        int row=seatNumber/10;
        if(row>=1&&row<=seats.length){
            row=row-1;
        }else{
            System.out.println("Invalid Seat.");
            return;
        }if(column>=1&&column<=seats[row].length){
            column=column-1;
        }
        else{
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row][column]=='X'){
            seats[row][column]='O';
            System.out.println("your booked is canceled.");
        } else if (seats[row][column]=='O') {
            System.out.println("this seat is already not booked.");


        }

    }

//    Show all movies.

    public static void showAllMovies(String []movieNames){
        System.out.println("All Movies :");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println("+"+movieNames[i]);
        }

    }

//    Display booked seats, available seats.

    public static void showNumberOfAvailableAndBookedSeats(char[][]seats){
        int countOfAvailableSeats = 0;
        int countOfBookedSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if(seats[i][j]=='O'){
                    countOfAvailableSeats++;
                } else if (seats[i][j]=='X'){
                    countOfBookedSeats++;
                }
            }
        }
        System.out.println("Number of Available Seats : " + countOfAvailableSeats);
        System.out.println("Number of Booked Seats : " + countOfBookedSeats);
    }

//    Display 'Almost Full' when occupancy exceeds 80%.

    public static void theOccupancy(char[][] seats){
        int totalSeats=0;
        int bookedSeats=0;
        double occupancy=0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                totalSeats++;
                if(seats[i][j]=='X'){
                    bookedSeats++;
                }

            }
        }
        occupancy = (double) bookedSeats / totalSeats * 100;
        if(occupancy>80){
            System.out.println("Almost Full");
        }
    }
}


