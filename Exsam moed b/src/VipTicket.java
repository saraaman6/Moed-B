import java.time.LocalDate;

public class VipTicket extends Ticket{
    public VipTicket(String showName, String showDate, Integer rowNumber, Integer sitNumber, Customer ticketCustomer, Integer price) {
        super(showName, showDate, rowNumber, sitNumber, ticketCustomer, price);
        super.setPrice(calculateTicketPrice()) ;
    }

    @Override
    public Integer calculateTicketPrice() {
        int sum = 0;

        if(super.getTicketCustomer() != null){

            if (!super.getTicketCustomer().getCustomerType().equals(CustomerType.VIP)){
                throw new RuntimeException("is not a VIP Customer !");
            }

               sum += super.getPrice();
               sum -= super.getTicketCustomer().getDiscount();

        }if (sum < 0){
            sum = 0;
        }

        return sum ;
    }
}
