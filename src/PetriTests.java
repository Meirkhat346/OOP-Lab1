public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal cases
        Microbe a = new Microbe("A", "E.coli");
        check("short constructor", a.getEnergy() == 50 && a.getSize() == 1.0);

        a.eat(20);
        check("eat adds energy", a.getEnergy() == 70);

        Microbe b = new Microbe("B", "E.coli", 90, 1.0);
        Microbe daughter = b.divide();
        check("divide", b.getEnergy() == 45 && daughter.getEnergy() == 45
                && daughter.getName().equals("B-g2"));

        // boundary cases
        Microbe c = new Microbe("C", "E.coli", 90, 1.0);
        c.eat(Integer.MAX_VALUE);
        check("huge food gives 100", c.getEnergy() == 100);

        check("energy 80 can divide", new Microbe("D", "E.coli", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("E", "E.coli", 79, 1.0).canDivide());

        Microbe f = new Microbe("F", "E.coli", 3, 1.0);
        f.live();
        check("dies at 0 energy", f.getEnergy() == 0 && !f.isAlive());

        // invalid cases
        Microbe bad = new Microbe("  ", null, 500, -3);
        check("wrong values are replaced", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("NaN size is rejected", !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
        check("negative food is rejected", !bad.eat(-5) && bad.getEnergy() == 50);

        PetriDish dish = new PetriDish("", 0);
        check("wrong dish values", dish.getLabel().equals("dish") && dish.getCapacity() == 10
                && !dish.add(null) && dish.get(0) == null);

        // removeDead
        dish.add(a);
        dish.add(f);
        dish.add(b);
        check("removeDead keeps order", dish.removeDead() == 1
                && dish.get(0) == a && dish.get(1) == b && dish.get(2) == null);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
