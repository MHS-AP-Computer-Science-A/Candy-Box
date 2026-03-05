public class BoxOfCandy {

    /** box contains at least one row and is initialized in the constructor. */
    private Candy[][] box;

    public BoxOfCandy(Candy[][] box) {
        this.box = box;
    }

    /**
     * Moves one piece of candy in column col, if necessary and possible, so that
     * the box element in row 0 of column col contains a piece of candy, as
     * described in
     * part (a).
     * Returns false if there is no piece of candy in column col and returns true
     * otherwise.
     * Precondition: col is a valid column index in box.
     */
    public boolean moveCandyToFirstRow(int col) {
        /* to be implemented in part (a) */

        return false; // placeholder
    }

    /**
     * Removes from box and returns a piece of candy with flavor specified by the
     * parameter, or returns null if no such piece is found, as described in part
     * (b)
     */
    public Candy removeNextByFlavor(String flavor) {
        /* to be implemented in part (b) */
    

        return null; // placeholder
    }


    // Helper method, do not alter
    public void printBox() {
        for (int r = 0; r < box.length; r++) {
            for (int c = 0; c < box[0].length; c++) {
                if (box[r][c] == null)
                    System.out.print("-\t");
                else
                    System.out.print(box[r][c].getFlavor() + "\t");
            }
            System.out.println();
        }
    }

}

