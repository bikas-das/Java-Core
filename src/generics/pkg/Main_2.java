package generics.pkg;

class Currency{
    Object amount;

    public Currency(Object amount) {
        this.amount = amount;
    }

    public Object getAmount() {
        return amount;
    }

    public void setAmount(Object amount) {
        this.amount = amount;
    }
}
public class Main_2 {
    public static void main(String[] args) {

        Currency cr1 = new Currency(12000);

        //compiler is not sure.. also you need to write separate class for long and double
//        System.out.println(cr1.getAmount() + 100);
    }
}
