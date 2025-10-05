import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


        Customer customer1 = new Customer("Sara","Aman","sara@gmail.com","Rehovot",CustomerType.VIP,10);
        Customer customer2 = new Customer("Rachel","Bekaya","rachel@gmail.com","Rehovot",CustomerType.REGULAR,null);




        try {
            VipTicket vipTicket = new VipTicket("Simba","8/10/2025",1,58,customer1,60);
//            System.out.println(vipTicket.getPrice());
        } catch (Exception e) {
//          System.out.println(e.getMessage());
        }

        RegularTicket regularticket1 = new RegularTicket("Titanic","10/10/2025",2,78,customer2,30);
        RegularTicket regularticket2 = new RegularTicket("Titanic","10/10/2025",3,78,customer2,40);

        VipTicket vipTicket1 = new VipTicket("Sindarella","25/10/2025",4,58,customer1,50);
        VipTicket vipTicket2 = new VipTicket("Simba","8/10/2025",5,68,customer1,60);


//        System.out.println(regularticket1.getPrice());


        ArrayList<Ticket> showTicket1= new ArrayList<>();

        showTicket1.add(regularticket1);
        showTicket1.add(regularticket2);
        showTicket1.add(vipTicket1);

//
//        ArrayList<Ticket> showTicket2= new ArrayList<>();
//        showTicket2.add(vipTicket1);
//        showTicket2.add(vipTicket2);


        Show show1 = new Show("Habima","12/11/2025",showTicket1);
//        Show show2 = new Show("Habima","12/11/2025",showTicket2);

//        for (Ticket ticket : showTicket1){
//            System.out.println(ticket.getRowNumber());
//        }
//        show1.calculateShowRevenue();
//        System.out.println(show1);

//        show1.addTickets(vipTicket2);

        System.out.println();

//        for (Ticket ticket : showTicket1){
//            System.out.println(ticket.getRowNumber());
//        }

//        show1.removeTickets(vipTicket2);

        System.out.println();
//
//        for (Ticket ticket : showTicket1){
//            System.out.println(ticket.getRowNumber());
//        }
//
        show1.addTickets(vipTicket2);
//        show1.calculateShowRevenue();

//        System.out.println(show1);
        FoodVoucher<String> foodVoucher = new FoodVoucher<>("Pizza");

        customer2.takeFoodVoucher(foodVoucher);
        customer2.eat();





    }
}