public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal cases
        Microbe a = new Microbe("A", "E.coli");
        check("short constructor gives energy 50 and size 1.0",
                a.getEnergy() == 50 && a.getSize() == 1.0);

        a.eat(20);
        check("eat adds energy", a.getEnergy() == 70);

        a.live();
        check("live takes metabolism from energy", a.getEnergy() == 67);

        Microbe zhalgas = new Microbe("Zhalgas", "E.coli", 90, 1.0);
        Microbe daughter = zhalgas.divide();
        check("divide gives half energy to both",
                zhalgas.getEnergy() == 45 && daughter.getEnergy() == 45);
        check("daughter has name Zhalgas-g2 and generation 2",
                daughter.getName().equals("Zhalgas-g2") && daughter.getGeneration() == 2);

        // boundary cases
        Microbe b = new Microbe("B", "E.coli", 90, 1.0);
        b.eat(Integer.MAX_VALUE);
        check("huge food does not overflow, energy is 100", b.getEnergy() == 100);

        check("energy 80 can divide", new Microbe("C", "E.coli", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("D", "E.coli", 79, 1.0).canDivide());

        Microbe e = new Microbe("E", "E.coli", 3, 1.0);
        e.live();
        check("microbe dies when energy becomes 0", e.getEnergy() == 0 && !e.isAlive());

        check("size 0.5 and 10.0 are accepted",
                a.setSize(0.5) && a.setSize(10.0));

        PetriDish full = new PetriDish("Full", 1);
        Microbe parent = new Microbe("F", "E.coli", 100, 1.0);
        full.add(parent);
        int born = full.tick();
        check("full dish loses daughter but parent gives energy",
                born == 0 && full.getCount() == 1 && parent.getEnergy() == 48);

        // invalid cases
        Microbe bad = new Microbe("  ", null, 500, -3);
        check("invalid constructor values are replaced",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("NaN size is rejected",
                !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
        check("blank name is rejected",
                !bad.setName("   ") && bad.getName().equals("microbe"));
        check("negative food is rejected",
                !bad.eat(-5) && bad.getEnergy() == 50);
        check("dead microbe cannot eat", !e.eat(10) && e.getEnergy() == 0);

        PetriDish wrong = new PetriDish("", 0);
        check("wrong label and capacity are replaced",
                wrong.getLabel().equals("dish") && wrong.getCapacity() == 10);
        check("null is not added and wrong index gives null",
                !wrong.add(null) && wrong.get(-1) == null && wrong.get(0) == null);
        check("empty dish has average 0.0 and no strongest",
                wrong.averageEnergy() == 0.0 && wrong.strongest() == null);

        // removeDead keeps the order and leaves no gaps
        PetriDish dish = new PetriDish("Test", 5);
        Microbe first = new Microbe("first", "E.coli", 50, 1.0);
        Microbe second = new Microbe("second", "E.coli", 0, 1.0);
        Microbe third = new Microbe("third", "E.coli", 50, 1.0);
        dish.add(first);
        dish.add(second);
        dish.add(third);
        dish.tick();
        check("removeDead removes one and keeps order",
                dish.removeDead() == 1 && dish.getCount() == 2
                        && dish.get(0) == first && dish.get(1) == third && dish.get(2) == null);
        check("strongest takes the first one on a tie", dish.strongest() == first);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
