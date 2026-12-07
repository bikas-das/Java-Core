package generics.pkg;

public class Main_5 {
    public static void main(String[] args) {

        System.out.println(getData(100));
        getData2("good morning...");
        getData2("bikash", "from surat");
    }

    private static <T> T getData(T value) {
        return value;
    }

    private static <T> void getData2(T value) {
        System.out.println(value);
    }

    private static <T, U> void getData2(T value1, U value2) {
        System.out.println(value1 + " :  " + value2);
    }
}
