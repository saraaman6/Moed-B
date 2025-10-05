public class FoodVoucher <T>{

    T food;


    public FoodVoucher ( T food) {
        this.food = food;
    }

    public T getFood() {
        return this.food;
    }

    public void setFood(T food) {
        this.food = food;
    }
}
