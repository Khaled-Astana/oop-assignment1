public class MovieTicket {

    private static final double DEFAULT_PRICE = 2000.0;

    private  static long baseID = 20260000;
    private final long id ;

    private String movieName;
    private int seatNumber;
    private double price;
    private boolean booked;

    public MovieTicket (String movieName , int seatNumber , double price ){
        this.id =      baseID++;
        setMovieName(movieName);
        setSeatNumber(seatNumber);
        setPrice(price);
        this.booked  = false;
    }

    public MovieTicket(String movieName, int seatNumber) {
        this(movieName, seatNumber, DEFAULT_PRICE);
    }

    public long getId(){
        return id ;
    }
//    public void setid(){
//
//    }

    public String getMovieName() {
        return movieName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

//    public void setMovieName(String movieName){
//        if (movieName==null || movieName){
//            System.out.println("Movie name empty");
//        }else{
//         this.movieName = movieName;
//        }
//    }



    public void setMovieName(String movieName) {
        if (movieName == null || movieName.isBlank()) {
            throw new IllegalArgumentException("Movie name cannot be empty");
        }
        this.movieName = movieName;
    }

    public void setSeatNumber(int seatNumber ){
        if (seatNumber <= 0){
            throw new IllegalArgumentException("Seat number must be positive");
        }
        this.seatNumber=seatNumber;
    }

    public void setPrice(double price){

        if (price<=0){
            throw new IllegalArgumentException("The price must be positive");
        }
        this.price=price;
    }


    public boolean Book() {
        if (booked) {
            return false;
        } else {
            this.booked = true;
            return true;
        }
    }

        public boolean cancel () {
            if (booked) {
                this.booked = false;
                return true;
            } else {
                return false;
            }

        }

    public void applyDiscount(double percent){
        if (percent <=0 || percent >= 100){
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }else{
            double discount = this.price * percent/100;
            double newPrice = this.price - discount;
            setPrice(newPrice);
        }
    }

    @Override
    public String toString() {
        return "Ticket #" + id
                + " | Movie: " + movieName
                + " | Seat: " + seatNumber
                + " | Price: " + price + " KZT"
                + " | Booked: " + (booked ? "Yes" : "No");
    }



}