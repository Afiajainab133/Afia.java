public class FoodDriver {
    public static void main(String[] args) {

        Food[] foods = new Food[3];

        foods[0] = new Food("Burger", 150);
        foods[1] = new Food("Pizza", 300);
        foods[2] = new Food("Tea", 15);

        System.out.println("Food List with Price:");

        for (Food f : foods) {
            System.out.println("Food: " + f.getName() + " | Price: " + f.getPrice() + " BDT");
        }
    }
}