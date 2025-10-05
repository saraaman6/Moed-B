import java.time.LocalDate;

public class RegularTicket extends Ticket{
    public RegularTicket(String showName, String showDate, Integer rowNumber, Integer sitNumber, Customer ticketCustomer, Integer price) {
        super(showName, showDate, rowNumber, sitNumber, ticketCustomer, price);
        super.setPrice(calculateTicketPrice()) ;
    }

    @Override
    public Integer calculateTicketPrice() {
        int sum = 0;

        if(super.getTicketCustomer() != null){

            if (super.getTicketCustomer().getCustomerType().equals(CustomerType.REGULAR)){
               sum+= super.getPrice();
            }
        }

        return sum;
    }
}
