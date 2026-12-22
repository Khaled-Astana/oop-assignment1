public class Cinema {


    private MovieTicket[] tickets;
    private int count;

    public Cinema(int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException("Capacity must be positive");
        }else {
            this.tickets = new MovieTicket[capacity];
        }
    }


    public int getCount() {
        return count;
    }
    public int getCapacity(){
        return tickets.length;
    }
    public boolean isFull(){
        if (count == tickets.length){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean isEmpty() {
        if (count == 0){
            return  true;
        }else{
            return false;
        }
    }
    public boolean add(MovieTicket ticket){

        if (ticket == null){
            throw new IllegalArgumentException("Ticket can not be null");
        }
        if (isFull()){
            return false;
        }
        tickets[count]=ticket;
        count++;
        return true;

    }

    public void printAll(){
        if (isEmpty()){
            System.out.println("Cinema is empty");
            return;
        }
        for (int i = 0 ; count>i  ; i++){
            System.out.println(tickets[i]);
        }
    }

    public MovieTicket findByUseId(long id){

        if (isEmpty()){
            System.out.println("Cinema is empty");
            return null;
        }

        for (int i = 0 ; count>i  ; i++){
            if (id == tickets[i].getId()){
                return tickets[i];
            }
        }
        return null;
    }
}
