package generics.pkg;


class Currency_2<T extends Number> {
    private T currency;

    public Currency_2(T currency) {
        this.currency = currency;
    }

    public T getCurrency() {
        return currency;
    }

    public void setCurrency(T currency) {
        this.currency = currency;
    }

}

public class Main_4 {
    public static void main(String[] args) {
        Currency_2<Integer> cr1 = new Currency_2(10000);
        System.out.println(cr1.getCurrency() + 5);


        Currency_2<Double> cr2 = new Currency_2<>(1234.789);
        System.out.println(cr2.getCurrency() + 100);

//        Currency_2<String> str = new Currency_2<>("test"); not allowed

    }
}
