public class Main {
    public static void main(String[] args) {



       try {
           MovieTicket t1 = new MovieTicket(null , 0);
       }catch(IllegalArgumentException e){
           System.out.println(e.getMessage());
       }
        Cinema c = new Cinema(100);

//        System.out.println(c.isEmpty());

    }
}