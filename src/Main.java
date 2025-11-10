//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FlexArray<String> fruits = new FlexArray<>();

        fruits.add("Strawberry");
        fruits.add("Gooseberry");
        fruits.add("Watermelon");
        fruits.add("Pineapple");
        fruits.add("Banana");
        fruits.add("Orange");

        System.out.println("Fruits: " + fruits);
        fruits.remove(3);
        fruits.set(2, "Lime");

        System.out.println("Fruits: " + fruits);
    }
}