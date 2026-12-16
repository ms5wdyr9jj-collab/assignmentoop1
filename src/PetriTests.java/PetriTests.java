public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("A", "E.coli", 50, 1.0);
        check("normal constructor", m.getEnergy() == 50 && m.getSize() == 1.0);
        check("default constructor values", new Microbe("B", "Yeast").getEnergy() == 50);
        check("eat increases energy", m.eat(10) && m.getEnergy() == 60);
        check("metabolism rounds up", new Microbe("C", "X", 50, 1.5).metabolism() == 5);
        check("zero energy is valid at creation", new Microbe("Z", "X", 0, 1).isAlive());
        check("energy upper bound", new Microbe("X", "X", 100, 1).getEnergy() == 100);
        check("invalid energy defaults", new Microbe("X", "X", 101, 1).getEnergy() == 50);
        check("invalid size defaults", new Microbe("X", "X", 40, 11).getSize() == 1.0);
        check("blank name defaults", new Microbe("  ", "X").getName().equals("microbe"));
        check("invalid name setter", !m.setName(" ") && m.getName().equals("A"));
        Microbe parent = new Microbe("P", "X", 80, 1);
        Microbe child = parent.divide();
        check("division splits energy", child != null && parent.getEnergy() == 40 && child.getEnergy() == 40);
        PetriDish dish = new PetriDish("D", 1);
        check("dish rejects overflow add", dish.add(m) && !dish.add(parent));
        check("out of range get returns null", dish.get(1) == null);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
