package lambdas.pkg;

@FunctionalInterface
interface Operation{
    int add(int a, int b);
}


public class Main_1 {
    public static void main(String[] args) {
      Operation res = (a, b) -> a + b;
      print(10, 20, res);

    }

    private  static void print(int a, int b, Operation op){
        System.out.println(op.add(a, b));
    }
}
