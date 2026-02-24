public class CandyBoxTester
{
    public static void main(String[] args)
    {
        // Build sample grid from prompt
        Candy[][] grid = {
            { null, new Candy("lime"),  null },
            { null, new Candy("orange"), null },
            { null, null, new Candy("cherry") },
            { null, new Candy("lemon"), new Candy("grape") }
        };

        BoxOfCandy box = new BoxOfCandy(grid);

        System.out.println("Initial box:");
        box.printBox();

        // -----------------------------
        // TEST moveCandyToFirstRow
        // -----------------------------

        System.out.println("\nTest moveCandyToFirstRow(0) (no candy in column)");
        System.out.println("Return: " + box.moveCandyToFirstRow(0));
        box.printBox();

        System.out.println("\nTest moveCandyToFirstRow(1) (already in first row)");
        System.out.println("Return: " + box.moveCandyToFirstRow(1));
        box.printBox();

        System.out.println("\nTest moveCandyToFirstRow(2) (should move one up)");
        System.out.println("Return: " + box.moveCandyToFirstRow(2));
        box.printBox();


        // -----------------------------
        // NEW GRID FOR REMOVE TESTS
        // -----------------------------

        Candy[][] grid2 = {
            { new Candy("lime"), new Candy("lime"), null, new Candy("lemon"), null },
            { new Candy("orange"), null, null, new Candy("lime"), new Candy("lime") },
            { new Candy("cherry"), null, new Candy("lemon"), null, new Candy("orange") }
        };

        box = new BoxOfCandy(grid2);

        System.out.println("\n\nNew box for remove tests:");
        box.printBox();

        // -----------------------------
        // TEST removeNextByFlavor
        // -----------------------------

        System.out.println("\nRemove cherry (should remove bottom-left)");
        Candy removed = box.removeNextByFlavor("cherry");
        System.out.println("Removed: " + flavorOf(removed));
        box.printBox();

        System.out.println("\nRemove lime (should remove row1 col3)");
        removed = box.removeNextByFlavor("lime");
        System.out.println("Removed: " + flavorOf(removed));
        box.printBox();

        System.out.println("\nRemove grape (not present)");
        removed = box.removeNextByFlavor("grape");
        System.out.println("Removed: " + flavorOf(removed));
        box.printBox();
    }

    // helper so null prints nicely
    private static String flavorOf(Candy c)
    {
        if (c == null) return "null";
        return c.getFlavor();
    }
}
