public class HelloApp {
    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Build names using enhanced for loop
        StringBuilder names = new StringBuilder();

        for (String name : args) {
            names.append(name).append(", ");
        }

        // Remove last comma and space
        names.setLength(names.length() - 2);

        // Print final greeting
        System.out.println("Hello, " + names + "!");
    }
}