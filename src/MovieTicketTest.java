public class MovieTicketTest {

    public static void main(String[] args) {

        System.out.println("#===== Normal cases =====#");

        // The price from the constructor is saved
        MovieTicket t1 = new MovieTicket("Dune", 7, 2500);
        check("Price is saved ", t1.getPrice() == 2500);

        // The second constructor uses the default price
        MovieTicket t2 = new MovieTicket("Avatar", 5);
        check("default price is 2000", t2.getPrice() == 2000);

        // Booking a free ticket works
        MovieTicket t3 = new MovieTicket("Joker", 3, 2200);
        check("book() returns true ", t3.Book());
        check("ticket is booked after book() ", t3.isBooked());

        // A 20% discount gives the correct price
        MovieTicket t4 = new MovieTicket("Barbie", 10, 2500);
        t4.applyDiscount(20);
        check("20% discount : 2500 -> 2000", t4.getPrice() == 2000);

        // Each new ticket gets the next ID
        MovieTicket a = new MovieTicket("Up ", 1, 1000);
        MovieTicket b = new MovieTicket("Up ", 2, 1000);
        check("IDs are unique and increase by 1  ", b.getId() == a.getId() + 1);

        System.out.println();
        System.out.println("#===== Boundary cases =====#");

        // Seat 1 is the smallest valid seat
        MovieTicket t6 = new MovieTicket("Dune ", 1, 2500);
        check("Seat 1 is accepted ", t6.getSeatNumber() == 1);

        // A ticket cannot be booked twice
        MovieTicket t7 = new MovieTicket("Dune ", 8, 2500);
        t7.Book();
        check("Booking twice returns false " , t7.Book() == false);

        // Cancelling a ticket that is not booked
        MovieTicket t8 = new MovieTicket("Dune" , 9, 2500);
        check("Cancel when not booked returns false " , t8.cancel() == false);

        System.out.println();
        System.out.println("#===== Invalid cases =====#");

        // Empty movie name is rejected
        try {
            new MovieTicket("", 7, 2500);
            check("Empty name is rejected ", false);
        } catch (IllegalArgumentException e) {
            check("Empty name is rejected ", true);
        }

        // Seat 0 is rejected
        try {
            new MovieTicket("Dune ", 0, 2500);
            check("Seat 0 is rejected ", false);
        } catch (IllegalArgumentException e) {
            check("Seat 0 is rejected ", true);
        }

        // Negative price is rejected
        try {
            t1.setPrice(-100);
            check("Negative price is rejected ", false);
        } catch (IllegalArgumentException e) {
            check("Negative price is rejected ", true);
        }

        // A 100% discount is rejected
        try {
            t1.applyDiscount(100);
            check("100 % discount is rejected ", false);
        } catch (IllegalArgumentException e) {
            check("100 % discount is rejected " , true);
        }
    }

    static void check(String name, boolean Okay) {
        if (Okay) {
            System.out.println("PASS : " + name);
        } else {
            System.out.println("FAIL : " + name);
        }
    }
}