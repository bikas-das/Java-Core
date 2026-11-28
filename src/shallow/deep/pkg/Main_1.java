package shallow.deep.pkg;

public class Main_1 {

    public static void main(String[] args) {
        String original = "java";
        String copied = new String(original);
        System.out.println("o/p -->1 " + (original == copied));
        System.out.println("o/p -->2 " + (original.equals(copied)));

        original = original + "-8";
        System.out.println("o/p --> 3 " + original);
        System.out.println("o/p --> 4 " + copied);

        String name = "das";
        System.out.println("o/p --> 5 " + name);
        System.out.println("o/p --> 6 " + name.toUpperCase());

        System.out.println("---------------------");

        StringBuilder sbOriginal = new StringBuilder("india");
        StringBuilder sbRef = sbOriginal;

        StringBuilder sbDeepCopy = new StringBuilder(sbOriginal);

        sbOriginal.append(" my country");

        System.out.println("sbOriginal: " + sbOriginal);
        System.out.println("sbRef: " + sbRef);
        System.out.println("sbDeepCopy: " + sbDeepCopy);

    }

}
