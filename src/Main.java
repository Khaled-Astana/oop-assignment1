
public class Main {

    public static void main(String[] args) {

        System.out.println("===== Create tickets =====");
        MovieTicket t1 = new MovieTicket("Dune", 7, 2500);
        MovieTicket t2 = new MovieTicket("Avatar", 12);
        MovieTicket t3 = new MovieTicket("Joker", 3, 2200);
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);

        System.out.println();
        System.out.println("===== Getters =====");
        System.out.println("ID: " + t1.getId());
        System.out.println("Movie: " + t1.getMovieName());
        System.out.println("Seat: " + t1.getSeatNumber());
        System.out.println("Price: " + t1.getPrice());
        System.out.println("Booked: " + t1.isBooked());

        System.out.println();
        System.out.println("===== Setters =====");
        t3.setMovieName("Joker 2");
        t3.setSeatNumber(5);
        t3.setPrice(2400);
        System.out.println(t3);

        System.out.println();
        System.out.println("===== Book and cancel =====");
        System.out.println("Book t1: " + t1.Book());
        System.out.println("Book t1 again: " + t1.Book());
        System.out.println("Cancel t1: " + t1.cancel());
        System.out.println("Cancel t1 again: " + t1.cancel());
        System.out.println("Book t2: " + t2.Book());

        System.out.println();
        System.out.println("===== 5. Discount =====");
        System.out.println("t1 price before : " + t1.getPrice());
        t1.applyDiscount(20);
        System.out.println("t1 price after 20% discount : " + t1.getPrice());

        System.out.println();
        System.out.println("===== Invalid values (validation) =====");
        try {
            new MovieTicket("", 5, 2500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected : " + e.getMessage());
        }
        try {
            new MovieTicket("Barbie", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected : " + e.getMessage());
        }
        try {
            t1.setPrice(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected : " + e.getMessage());
        }
        try {
            t1.applyDiscount(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected : " + e.getMessage());
        }
        try {
            new Cinema(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("===== Empty cinema =====");
        Cinema cinema = new Cinema(3);
        System.out.println("Capacity : " + cinema.getCapacity());
        System.out.println("Is empty ? " + cinema.isEmpty());
        System.out.println("Average price (empty) : " + cinema.averagePrice());
        cinema.printAll();

        System.out.println();
        System.out.println("===== Add tickets =====");
        System.out.println("Add t1: " + cinema.add(t1));
        System.out.println("Add t2: " + cinema.add(t2));
        System.out.println("Add t3: " + cinema.add(t3));
        System.out.println("Is full ? " + cinema.isFull());
        MovieTicket t4 = new MovieTicket("Up", 20, 1500);
        System.out.println("Add t4 when full: " + cinema.add(t4));
        System.out.println("Count: " + cinema.getCount());

        System.out.println();
        System.out.println("===== All tickets =====");
        cinema.printAll();

        System.out.println();
        System.out.println("===== Average price =====");
        System.out.println("Average price : " + cinema.averagePrice());

        System.out.println();
        System.out.println("===== Search by ID =====");
        System.out.println("Find t2 : " + cinema.findByUseId(t2.getId()));
        System.out.println("Find 999 : " + cinema.findByUseId(999));

        System.out.println();
        System.out.println("===== Remove by ID =====");
        System.out.println("Remove t2 : " + cinema.removBuId(t2.getId()));
        System.out.println("Remove t2 again : " + cinema.removBuId(t2.getId()));
        System.out.println("Count: " + cinema.getCount());
        cinema.printAll();

    }
}