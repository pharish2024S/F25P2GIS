import java.io.IOException;
import student.TestCase;

/**
 * @author {Your Name Here}
 * @version {Put Something Here}
 */
public class GISTest extends TestCase {
    private GIS it;

    /**
     * Sets up the tests that follow. In general, used for initialization
     */
    public void setUp() {
        it = new GISDB();
    }


    /**
     * Test clearing on initial
     *
     * @throws IOException
     */
    public void testRefClearInit() throws IOException {
        assertTrue(it.clear());
    }


    /**
     * Print testing for empty trees
     *
     * @throws IOException
     */
    public void testRefEmptyPrints() throws IOException {
        assertFuzzyEquals("", it.print());
        assertFuzzyEquals("", it.debug());
        assertFuzzyEquals("", it.info("CityName"));
        assertFuzzyEquals("", it.info(5, 5));
        assertFuzzyEquals("", it.delete("CityName"));
        assertFuzzyEquals("", it.delete(5, 5));
    }


    /**
     * Print bad input checks
     *
     * @throws IOException
     */
    public void testRefBadInput() throws IOException {
        assertFalse(it.insert("CityName", -1, 5));
        assertFalse(it.insert("CityName", 5, -1));
        assertFalse(it.insert("CityName", 100000, 5));
        assertFalse(it.insert("CityName", 5, 100000));
        assertFuzzyEquals("", it.search(-1, -1, -1));
    }


    // ----------------------------------------------------------
    /**
     * Tests the insert() method with both invalid and valid coordinates.
     */
    public void testInsertBounds() {
        // invalid inputs -> false
        assertFalse(it.insert("CityName", -1, 5));
        assertFalse(it.insert("CityName", 5, -1));
        assertFalse(it.insert("CityName", 100000, 5));
        assertFalse(it.insert("CityName", 5, 100000));
        // valid input -> true (we accept for milestone)
        assertTrue(it.insert("CityName", 5, 5));
    }


    // ----------------------------------------------------------
    /**
     * Tests the search() method for handling invalid radius values.
     */
    public void testSearchBadRadius() {
        assertFuzzyEquals("", it.search(-1, -1, -1));
        assertFuzzyEquals("0", it.search(10, 10, 1));
    }


    /**
     * Insert some records and check output requirements for various commands
     *
     * @throws IOException
     */
    public void testRefOutput() throws IOException {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertFalse(it.insert("X", 100, 150));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertFuzzyEquals("1 Atlanta (10, 500)\n" + "2 Baltimore (0, 300)\n"
            + "0Chicago (100, 150)\n" + "3 L (11, 500)\n" + "2 L (101, 150)\n"
            + "1 Tacoma (1000, 100)\n" + "2 Washington (5, 350)\n", it.print());
        assertFuzzyEquals("2 Baltimore (0, 300)\n" + "3 Washington (5, 350)\n"
            + "1 Atlanta (10, 500)\n" + "2 L (11, 500)\n"
            + "0Chicago (100, 150)\n" + "1 Tacoma (1000, 100)\n"
            + "2 L (101, 150)\n", it.debug());
        assertFuzzyEquals("L (101, 150)\nL (11, 500)", it.info("L"));
        assertFuzzyEquals("L", it.info(101, 150));
        assertFuzzyEquals("Tacoma (1000, 100)", it.delete("Tacoma"));
        assertFuzzyEquals("3\nChicago", it.delete(100, 150));
        assertFuzzyEquals("L (101, 150)\n" + "Atlanta (10, 500)\n"
            + "Baltimore (0, 300)\n" + "Washington (5, 350)\n"
            + "L (11, 500)\n5", it.search(0, 0, 2000));
        assertFuzzyEquals("Baltimore (0, 300)\n4", it.search(0, 300, 0));
    }


    // ----------------------------------------------------------
    /**
     * tests inserting same city twice
     */
    public void testInsertTwice() {
        assertTrue(it.insert("Los Angeles", 50, 100));
        assertFalse(it.insert("Los Angeles", 50, 100));
    }


    // ----------------------------------------------------------
    /**
     * test deleting a leaf
     */
    public void testDeleteLeaf() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertFalse(it.insert("X", 100, 150));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));

        assertFuzzyEquals("3\nl", it.delete(11, 500));
    }


    // ----------------------------------------------------------
    /**
     * tests deleting
     */
    public void testDeleteBST() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertFalse(it.insert("X", 100, 150));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));

        assertFuzzyEquals("L (101, 150)\nL (11, 500)", it.delete("L"));
    }


    // ----------------------------------------------------------
    /**
     * tests deleting root node of tree
     */
    public void testDeleteRoot() {
        it.insert("B", 10, 10);
        it.insert("A", 5, 5);
        it.insert("C", 15, 15);
        assertFuzzyEquals("B (10, 10)", it.delete("B"));
        String bstAfterDelete = it.print();
        assertFalse("BST should not contain 'B' anymore.", bstAfterDelete
            .contains("B"));
        assertTrue("The remaining nodes should be present.", bstAfterDelete
            .contains("A") && bstAfterDelete.contains("C"));
    }


    // ----------------------------------------------------------
    /**
     * tests insert when coordinates are the same
     */
    public void testInsertWithSharedCoordinates() {
        it.insert("A", 100, 150);
        it.insert("B", 100, 200);
        it.insert("C", 50, 150);
        assertEquals("B", it.info(100, 200));
        assertEquals("C", it.info(50, 150));
    }


    // ----------------------------------------------------------
    /**
     * tests clearing after inserting value
     */
    public void testClearAfterInsert() {
        it.insert("SomeCity", 1, 1);
        assertTrue(it.clear());
        assertEquals("", it.print());
        assertEquals("", it.debug());
        assertEquals("", it.delete("SomeCity"));
    }


    // ----------------------------------------------------------
    /**
     * tests if city is on the edge of the tree
     */
    public void testSearchCityOnEdgeOfRadius() {
        it.insert("Center", 10, 10);
        it.insert("EdgeCity", 10, 20);
        String result = it.search(10, 10, 10);
        assertTrue(result.contains("EdgeCity"));
        it.clear();
        it.insert("Center", 100, 100);
        it.insert("DiagonalCity", 103, 104);
        it.insert("TooFarX", 105, 100);
        it.insert("TooFarY", 100, 105);
        result = it.search(100, 100, 4);
        assertFalse(result.contains("DiagonalCity"));
        assertFalse(result.contains("TooFarX"));
        assertFalse(result.contains("TooFarY"));
    }


    /**
     * This method contains specific, complex deletion scenarios designed to
     * achieve 100% mutation coverage on the KDT's findMin method.
     */
    public void testDelete() {
        // Test case for deleting a node with only a left child
        it.clear();
        it.insert("B", 50, 50);
        it.insert("A", 25, 50);
        it.insert("A_child", 10, 50);
        it.delete(25, 50);
        String debugOutput = it.debug();
        assertFalse(debugOutput.contains("A (25, 50)"));
        assertTrue(debugOutput.contains("A_child (10, 50)"));
        // Definitive test for findMin on X-axis (targetDim = 0)
        it.clear();
        it.insert("Root", 100, 100);
        it.insert("RightChild", 150, 50);
        it.insert("GrandChild", 125, 25);
        it.insert("TrueMinX", 110, 20);
        it.insert("DecoyMinX", 130, 30);
        it.delete(100, 100);
        debugOutput = it.debug();
        String newRootLine = getRootLine(debugOutput);
        assertTrue(newRootLine.contains("TrueMinX (110, 20)"));
        // Definitive test for findMin on Y-axis (targetDim = 1)
        it.clear();
        it.insert("Root", 100, 100);
        it.insert("NodeToDelete", 150, 100);
        it.insert("LeftSub", 125, 50);
        it.insert("RightSub", 175, 150);
        it.insert("GrandChild", 160, 120);
        it.insert("TrueMinY", 155, 110);
        it.insert("DecoyMinY", 165, 130);
        it.delete(150, 100);
        debugOutput = it.debug();
        assertTrue(debugOutput.contains("TrueMinY (155, 110)"));
        assertFalse(debugOutput.contains("NodeToDelete (150, 100)"));
        assertEquals("6\nGrandChild", it.delete(160, 120));
        assertFuzzyEquals("0root 100 100\n" + "2 leftsub 125 50\n"
            + "1 trueminy 155 110\n" + "3 decoyminy 165 130\n"
            + "2 rightsub 175 150", it.debug());
    }


    /**
     * Helper method to find the root line (depth 0) from the debug output.
     *
     * @param debugOutput
     *            The string from the debug() method.
     * @return The line corresponding to the root node.
     */
    private String getRootLine(String debugOutput) {
        for (String line : debugOutput.split("\n")) {
            if (line.trim().startsWith("0")) {
                return line;
            }
        }
        return "";
    }


    // ----------------------------------------------------------
    /**
     * delete when there is not right node on tree
     */
    public void testDeleteNoRightChild() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 8, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertFalse(it.insert("X", 100, 150));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));

        assertFuzzyEquals("5\nBaltimore", it.delete(8, 300));
    }


    // ----------------------------------------------------------
    /**
     * deleting node with the smallest y value
     */
    public void testDeleteMinY() {
        assertTrue(it.insert("Chicago", 10, 10));
        assertTrue(it.insert("Atlanta", 5, 10));
        assertTrue(it.insert("Tacoma", 20, 10));
        assertTrue(it.insert("Baltimore", 5, 5));
        assertTrue(it.insert("Washington", 5, 12));
        assertTrue(it.insert("X", 10, 5));
        assertTrue(it.insert("L", 10, 20));
        assertTrue(it.insert("Y", 3, 5));
        assertTrue(it.insert("Z", 7, 5));
        assertFuzzyEquals("5\nBaltimore", it.delete(5, 5));
    }


    // ----------------------------------------------------------
    /**
     * deletes min leaf node
     */
    public void testDeleteMin() {
        assertTrue(it.insert("Chicago", 10, 10));
        assertTrue(it.insert("Atlanta", 5, 10));
        assertTrue(it.insert("Tacoma", 20, 10));
        assertTrue(it.insert("Baltimore", 5, 5));
        assertTrue(it.insert("Washington", 5, 12));
        assertTrue(it.insert("X", 3, 5));
        assertTrue(it.insert("L", 10, 20));
        assertTrue(it.insert("Y", 2, 5));
        assertTrue(it.insert("Z", 7, 5));
        assertFuzzyEquals("4\nTacoma", it.delete(20, 10));
        assertFuzzyEquals("6\nX", it.delete(3, 5));
        assertFuzzyEquals("l (10 20)", it.delete("L"));
        assertFuzzyEquals("Atlanta (5 10)", it.delete("Atlanta"));
    }


    // ----------------------------------------------------------
    /**
     * deletes min and checks to see if tree is changed accordingly
     */
    public void testDeleteMin1() {
        assertTrue(it.insert("Chicago", 10, 10));
        assertTrue(it.insert("Atlanta", 5, 10));
        assertTrue(it.insert("Tacoma", 20, 10));
        assertTrue(it.insert("Baltimore", 5, 5));
        assertTrue(it.insert("Washington", 5, 12));
        assertTrue(it.insert("X", 3, 5));
        assertTrue(it.insert("L", 10, 20));
        assertTrue(it.insert("Y", 2, 5));
        assertTrue(it.insert("Z", 7, 5));
        assertTrue(it.insert("FG", 9, 10));
        assertTrue(it.insert("F", 11, 12));
        assertTrue(it.insert("P", 9, 12));
        assertTrue(it.insert("U", 12, 12));

        assertFuzzyEquals("fg 9 10", it.delete("FG"));
        assertFuzzyEquals("3 x 3 5\n" + "4 y 2 5\n" + "2 baltimore 5 5\n"
            + "3 z 7 5\n" + "1 atlanta 5 10\n" + "2 washington 5 12\n"
            + "3 p 9 12\n" + "0chicago 10 10\n" + "1 tacoma 20 10\n"
            + "2 l 10 20\n" + "3 f 11 12\n" + "4 u 12 12", it.debug());
    }


    // ----------------------------------------------------------
    /**
     * delete when only one node exists in kd tree
     */
    public void testDeleteOneKD() {
        assertFuzzyEquals("", it.delete(0, 0));
        assertTrue(it.insert("Chicago", 10, 10));
        assertFuzzyEquals("1\n" + "chicago", it.delete(10, 10));
    }


    // ----------------------------------------------------------
    /**
     * delete when there are only two nodes in kd tree
     */
    public void testDeleteTwoKD() {
        assertTrue(it.insert("Chicago", 10, 10));
        assertTrue(it.insert("Los Angeles", 10, 20));
        assertFuzzyEquals("3\n" + "chicago", it.delete(10, 10));
    }


    // ----------------------------------------------------------
    /**
     * delete min from right sub tree
     */
    public void testDeleteMinRightSubtree() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertTrue(it.insert("Z", 1, 50));

        assertFuzzyEquals("6\n" + "washington", it.delete(5, 350));
    }


    // ----------------------------------------------------------
    /**
     * deletes and existing city by name
     */
    public void testDeleteExistingCityByName() {
        it.insert("Capital City", 250, 250);
        String result = it.delete("Capital City");
        assertFuzzyEquals("Capital City (250, 250)", result.trim());
    }


    // ----------------------------------------------------------
    /**
     * deleted a nonexistent city by name
     */
    public void testDeleteNonExistentCityByName() {
        it.clear();
        it.insert("Some Other City", 1, 1);
        String result = it.delete("Atlantis");
        assertEquals("", result);
    }


    // ----------------------------------------------------------
    /**
     * tests delete when two are equal
     */
    public void testEqualsDelete() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Chicago", 100, 500));
        assertEquals("2\n" + "Chicago", it.delete(100, 500));
        assertEquals("0Chicago (100, 150)\n" + "", it.print());
        assertEquals("0Chicago (100, 150)\n", it.debug());
        assertEquals("1\n" + "Chicago", it.delete(100, 150));
        assertEquals("", it.print());
        assertEquals("", it.debug());
    }


    // ----------------------------------------------------------
    /**
     * tests delete when 2 are equals using both names and coords
     */
    public void testEqualsDelete2() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Chicago", 10, 150));
        assertEquals("2\n" + "Chicago", it.delete(10, 150));
        assertEquals("0Chicago (100, 150)\n", it.print());
        assertEquals("0Chicago (100, 150)\n", it.debug());
        assertEquals("1\n" + "Chicago", it.delete(100, 150));
        assertEquals("", it.print());
        assertEquals("", it.debug());
        assertEquals("", it.delete("Chicago"));
        assertEquals("", it.print());
        assertEquals("", it.debug());
    }


    // ----------------------------------------------------------
    /**
     * tests delete when only two nodes in tree
     */
    public void testEqualsDelete3() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Los Angeles", 10, 150));
        assertEquals("2\n" + "Los Angeles", it.delete(10, 150));
        assertEquals("0Chicago (100, 150)\n", it.print());
        assertEquals("0Chicago (100, 150)\n", it.debug());
    }


    // ----------------------------------------------------------
    /**
     * tests delete duplicates
     */
    public void testDeleteDups() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertTrue(it.insert("Z", 1, 50));
        assertFuzzyEquals("1 atlanta 10 500\n" + "2 baltimore 0 300\n"
            + "0chicago 100 150\n" + "3 l 11 500\n" + "2 l 101 150\n"
            + "1 tacoma 1000 100\n" + "2 washington 5 350\n" + "3 z 1 50", it
                .print());
        assertFuzzyEquals("3\n" + "l", it.delete(11, 500));
        assertFuzzyEquals("1 atlanta 10 500\n" + "2 baltimore 0 300\n"
            + "0chicago 100 150\n" + "2 l 101 150\n" + "1 tacoma 1000 100\n"
            + "2 washington 5 350\n" + "3 z 1 50", it.print());
        assertFuzzyEquals("2 baltimore 0 300\n" + "4 z 1 50\n"
            + "3 washington 5 350\n" + "1 atlanta 10 500\n"
            + "0chicago 100 150\n" + "1 tacoma 1000 100\n" + "2 l 101 150", it
                .debug());
    }


    // ----------------------------------------------------------
    /**
     * tests delete duplicates 2
     */
    public void testDeleteDups2() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertTrue(it.insert("Z", 1, 50));
        assertFuzzyEquals("1 atlanta 10 500\n" + "2 baltimore 0 300\n"
            + "0chicago 100 150\n" + "3 l 11 500\n" + "2 l 101 150\n"
            + "1 tacoma 1000 100\n" + "2 washington 5 350\n" + "3 z 1 50", it
                .print());
        assertFuzzyEquals("3\n" + "l", it.delete(101, 150));
        assertFuzzyEquals("1 atlanta 10 500\n" + "2 baltimore 0 300\n"
            + "0chicago 100 150\n" + "2 l 11 500\n" + "1 tacoma 1000 100\n"
            + "2 washington 5 350\n" + "3 z 1 50", it.print());

        assertFuzzyEquals("2 baltimore 0 300\n" + "4 z 1 50\n"
            + "3 washington 5 350\n" + "1 atlanta 10 500\n" + "2 l 11 500\n"
            + "0chicago 100 150\n" + "1 tacoma 1000 100", it.debug());
    }


    // ----------------------------------------------------------
    /**
     * testing search output
     */
    public void testSearchOutput() {
        assertTrue(it.insert("Chicago", 100, 150));
        assertTrue(it.insert("Atlanta", 10, 500));
        assertTrue(it.insert("Tacoma", 1000, 100));
        assertTrue(it.insert("Baltimore", 0, 300));
        assertTrue(it.insert("Washington", 5, 350));
        assertTrue(it.insert("L", 101, 150));
        assertTrue(it.insert("L", 11, 500));
        assertTrue(it.insert("Z", 1, 50));
        assertFuzzyEquals("chicago 100 150\n" + "atlanta 10 500\n"
            + "baltimore 0 300\n" + "washington 5 350\n" + "z 1 50\n"
            + "l 11 500\n" + "tacoma 1000 100\n" + "l 101 150\n" + "8", it
                .search(0, 0, 2000));
        assertFuzzyEquals("baltimore 0 300\n" + "5", it.search(0, 300, 0));
    }


    // ----------------------------------------------------------
    /**
     * testing aright heavy tree (tree with only right nodes)
     */
    public void testRightHeavyTree() {

        assertTrue(it.insert("A", 100, 150));
        assertTrue(it.insert("B", 200, 50));
        assertTrue(it.insert("C", 200, 100));
        assertTrue(it.insert("D", 300, 100));
        assertTrue(it.insert("E", 300, 200));
        assertFuzzyEquals("0a 100 150\n" + "1 b 200 50\n" + "2 c 200 100\n"
            + "3 d 300 100\n" + "4 e 300 200", it.print());
        assertFuzzyEquals("0a 100 150\n" + "1 b 200 50\n" + "2 c 200 100\n"
            + "3 d 300 100\n" + "4 e 300 200", it.debug());

        // delete the middle node
        assertFuzzyEquals("8\n" + "c", it.delete(200, 100));
        assertFuzzyEquals("0a 100 150\n" + "1 b 200 50\n" + "2 d 300 100\n"
            + "3 e 300 200", it.debug());
        assertFuzzyEquals("0a 100 150\n" + "1 b 200 50\n" + "2 d 300 100\n"
            + "3 e 300 200", it.print());

        // insert a node in the left
        assertTrue(it.insert("A", 50, 50));
        assertFuzzyEquals("1 a 50 50\n" + "0a 100 150\n" + "1 b 200 50\n"
            + "2 d 300 100\n" + "3 e 300 200", it.debug());
        // delete the root to change the structure of the KD and BST
        assertEquals("9\n" + "A", it.delete(100, 150));
        assertFuzzyEquals("", it.delete(10, 10));
        assertFuzzyEquals("", it.delete(5000, 5000));
        assertTrue(it.insert("C", 200, 100));
        assertTrue(it.insert("C", 300, 50));
        assertFuzzyEquals("3\n" + "c", it.delete(300, 50));
        assertEquals("C (200, 100)\n", it.info("C"));
        assertFuzzyEquals("1 a 50 50\n" + "0b 200 50\n" + "1 d 300 100\n"
            + "3 c 200 100\n" + "2 e 300 200", it.debug());
        assertFuzzyEquals("0a 50 50\n" + "1 b 200 50\n" + "3 c 200 100\n"
            + "2 d 300 100\n" + "3 e 300 200", it.print());

    }


    // ----------------------------------------------------------
    /**
     * Same thing as right heavy tree but with only left nodes
     */
    public void testLeftHeavyTree() {
        it.insert("T1", 5000, 5000);
        assertFuzzyEquals("1", it.search(0, 0, 100));
        it.insert("T1", 5000, 5000);
        it.insert("T2", 4000, 4000);
        it.insert("T3", 2000, 2000);
        it.insert("T4", 1000, 1000);
        assertFuzzyEquals("4", it.search(0, 0, 100));
        it.insert("T2", 300, 300);
        it.insert("T1", 200, 200);
        it.insert("T3", 400, 400);
        it.insert("T4", 500, 500);
        assertFuzzyEquals("5 t1 200 200\n" + "4 t2 300 300\n" + "5 t3 400 400\n"
            + "6 t4 500 500\n" + "3 t4 1000 1000\n" + "2 t3 2000 2000\n"
            + "1 t2 4000 4000\n" + "0t1 5000 5000", it.debug());
        assertFuzzyEquals("6", it.search(0, 0, 100));
        assertFuzzyEquals("9\n" + "t4", it.delete(1000, 1000));
        assertFuzzyEquals("1 t1 200 200\n" + "0t1 5000 5000\n"
            + "2 t2 300 300\n" + "1 t2 4000 4000\n" + "3 t3 400 400\n"
            + "2 t3 2000 2000\n" + "3 t4 500 500", it.print());
    }

}
