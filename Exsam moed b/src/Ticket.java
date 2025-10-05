import java.time.LocalDate;

    abstract public class Ticket implements CalculatePrice{
    public static Integer counter = 0;
    private Integer id;
    private String showName;
    private String showDate;
    private Integer rowNumber;
    private Integer sitNumber;
    private Customer ticketCustomer;
    private Integer price;

    public Ticket(String showName, String showDate, Integer rowNumber, Integer sitNumber, Customer ticketCustomer, Integer price) {
        this.id = ++counter;
        this.showName = showName;
        this.showDate = showDate;
        this.rowNumber = rowNumber;
        this.sitNumber = sitNumber;
        this.ticketCustomer = ticketCustomer;
        this.price = price;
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

    public Integer getRowNumber() {
        return this.rowNumber;
    }

    public Integer getSitNumber() {
        return this.sitNumber;
    }

    public Customer getTicketCustomer() {
        return this.ticketCustomer;
    }

    public Integer getPrice() {
        return this.price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
