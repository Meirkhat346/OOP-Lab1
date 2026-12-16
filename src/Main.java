public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Meirkhat", "E.coli", 75, 1.0));
        dish.add(new Microbe("Zhalgas", "E.coli", 60, 1.5));
        dish.add(new Microbe("Sanzhar", "Yeast", 40, 2.0));
        dish.add(new Microbe("Mels", "Yeast", 55, 0.5));
        dish.add(new Microbe("Bubik", "Amoeba", 30, 8.0));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Microbe with wrong values: " + invalid);
        dish.add(invalid);

        dish.printReport();

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("No more food!");
            }
            // food only in the first 4 ticks
            if (i <= 4) {
                dish.feedAll(10);
            }
            int born = dish.tick();
            dish.printReport();
            System.out.println("New microbes: " + born + ", dead removed: " + dish.removeDead());
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
