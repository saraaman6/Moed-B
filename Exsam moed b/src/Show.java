import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Show {
    private static Integer counter = 0;
    private Integer id;
    private String showName;
    private String showDate;
    private ArrayList<Ticket> showTicket;

    public Show(String showName, String showDate, ArrayList<Ticket> showTicket) {
        this.id = ++counter;
        this.showName = showName;
        this.showDate = showDate;
        this.showTicket = showTicket;



    }

    public Integer getId() {
        return this.id;
    }

    public String getShowName() {
        return this.showName;
    }

    public String getShowDate() {
        return this.showDate;
    }

    public ArrayList<Ticket> getShowTicket() {
        return this.showTicket;
    }

    public void addTickets(Ticket newTicket){
            if(newTicket == null){
             return;
            }
            for (Ticket currentTicket : this.showTicket){
                if (currentTicket.getId().equals(newTicket.getId())){
                    System.out.println("this ticket with id: " +newTicket.getId()+" is Already Exist!");
                    return;
                }
            }
          this.showTicket.add(newTicket);

        }

    public void removeTickets(Ticket newTicket){
        if(newTicket == null){
            return;
        }
        this.showTicket.remove(newTicket);
    }

    public void calculateShowRevenue(){
        int sum = 0;
        for (Ticket ticket : this.showTicket) {
            if (ticket != null) {
                sum += ticket.getPrice();
            }
        }
        System.out.println("The revenue of all the Ticket price is: " +sum);

    }

}



