public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Nurasyl", "E.coli", 96, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 60, 0.5));
        dish.add(new Microbe("Yeast", "Yeast", 75, 2.0));
        dish.add(new Microbe("Mold", "Fungi", 12, 3.0));
        dish.add(new Microbe("Quick", "Yeast", 83, 1.0));

        for (int i = 0; i < 8; i++) {
            if (i < 3) dish.feedAll(12);
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
