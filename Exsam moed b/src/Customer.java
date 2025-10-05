public class Customer {
    private static Integer counter = 0;
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String deliveryAdress;
    private CustomerType customerType;
    private Integer discount;
    private FoodVoucher foodVoucher;

    public Customer(String firstName, String lastName, String email, String deliveryAdress, CustomerType customerType, Integer discount) {
        this.id = ++counter;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.deliveryAdress = deliveryAdress;
        this.customerType = customerType;
        this.discount = discount;
        this.foodVoucher = foodVoucher;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getDeliveryAdress() {
        return deliveryAdress;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public Integer getDiscount() {
        return discount;
    }

    public FoodVoucher getVoucher() {
        return this.foodVoucher;
    }

   public void takeFoodVoucher(FoodVoucher foodVoucher){
      this.foodVoucher = foodVoucher;
   }


    public void eat(){
        if(this.foodVoucher != null){
            System.out.println("Here is your food, enjoy!");
        }
       return;
    }
}
