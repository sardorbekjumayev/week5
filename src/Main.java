//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Problem 1: Aviation Management (Composition)");
        Flight f = new Flight("HY204", "Tashkent", "17A", "G5");
        System.out.println(f);


        System.out.println("\nProblem 2: Smart Home Hub (Generics & Aggregation)");
        SmartDevice lamp = new SmartDevice("Xiaomi", true);
        Hub<SmartDevice> hub = new Hub<>();
        hub.storeDevice(lamp);
        hub.statusReport();


        System.out.println("\nProblem 3: University Library (Association)");
        Professor prof = new Professor("Dr. Karimov");
        Book book = new Book("Object-Oriented Design", "Martin Fowler");

        LibrarySystem ls = new LibrarySystem();
        ls.checkout(prof, book);

    }
}