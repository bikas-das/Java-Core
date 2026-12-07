package generics.pkg;

class Currency_1<T> {
   private T currency;

    public Currency_1(T currency) {
        this.currency = currency;
    }

    public T getCurrency() {
        return currency;
    }

    public void setCurrency(T currency) {
        this.currency = currency;
    }
}
public class Main_3 {
    public static void main(String[] args) {

        Currency_1<Integer> cr1 = new Currency_1(10000);
        System.out.println(cr1.getCurrency() + 5);

//        System.out.println(cr1.getCurrency().substring()); error

        Currency_1<Double> cr2 = new Currency_1<>(1234.789);
        System.out.println(cr2.getCurrency() + 100);

        Currency_1<String> cr3 = new Currency_1("$100");
        System.out.println(cr3.getCurrency());
        System.out.println(cr3.getCurrency().substring(1,4));
    }

}
