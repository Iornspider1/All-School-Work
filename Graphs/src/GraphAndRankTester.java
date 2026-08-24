/*
 * GraphAndRankTester.java - CS 314 Assignment 10
 *
 * By signing my name below, I affirm that this assignment is my own work. I
 * have neither given nor received unauthorized assistance on this assignment.
 *
 * Name 1: Erik Buls
 * Email address 1: esb2445@my.utexas.edu
 * UTEID 1: esb2445
 */

/*
 * Question.
 *
 * 1. The assignment presents three ways to rank teams using graphs.
 * The results, especially for the last two methods are reasonable.
 * However if all results from all college football teams are included
 * some unexpected results occur.
 *
 * Explain the unexpected results. You may
 * have to do some research on the various college football divisions to
 * make an informed answer. (What are the divisions within college
 * football? Who do teams play? How would this affect the
 * structure of the graph?)
 *
 * Because this file isn't separated by divisions, the algorithm treats
 * each college as if they are in the same division. Because of this,
 * a dominant record in a lower division is the same as one in a higher
 * division. Also, lower division teams go against their own division, which
 * makes a dense bubble where wins can circulate quickly as opposed to upper
 * division where teams play a more fragmented schedule across conferences.
 *
 * 2. Suggest another way/method of ranking teams using the results from the graph.
 * Thoroughly explain your method. The method can build on one of the three existing
 * algorithms.
 *
 * One way to rank the teams is to give them an "inflation boost" based on their
 *  division. Instead of just picking a random number, the boost would be calculated
 * using the actual results from "bridge games" where teams from different divisions
 * play each other. This creates a set number for each division that is higher than
 * the ones below it, making sure that a win in a higher division always counts for
 * more.
 *
 */

public class GraphAndRankTester {

    /**
     * Runs tests on Graph classes and FootballRanker class.
     * Experiments involve results from college football
     * teams. Central nodes in the graph are compared to
     * human rankings of the teams.
     *
     * @param args None expected.
     */
    public static void main(String[] args) {
        System.out.println("Graph #1 Tests:");

        String[][] g1Edges = {
                {"A", "B", "1"},
                {"B", "C", "1"},
                {"A", "C", "2"}};
        Graph g1 = getGraph(g1Edges, false);

        g1.dijkstra("A");

        double actualBCost = g1.getWeightedCostFromStart("B");
        double expectedBCost = 1.0;
        if (actualBCost == expectedBCost) {
            System.out.println("Passed dijkstra test 1 graph 1.");
        } else {
            System.out.println("Failed dijkstra test 1 graph 1. Expected: "
                    + expectedBCost + " actual " + actualBCost);
        }

        double actualCCost = g1.getWeightedCostFromStart("C");
        double expectedCCost = 2.0;
        if (actualCCost == expectedCCost) {
            System.out.println("Passed dijkstra test 2 graph 1.");
        } else {
            System.out.println("Failed dijkstra test 2 graph 1. Expected: "
                    + expectedCCost + " actual " + actualCCost);
        }

        String[] expectedUnweighted = {
                "Name: A                    cost per path: 1.0000, num paths: 2",
                "Name: B                    cost per path: 1.0000, num paths: 2",
                "Name: C                    cost per path: 1.0000, num paths: 2"};
        doAllPathsTests("Graph 1", g1, false, 1, 1.0, expectedUnweighted);

        String[] expectedWeighted = {
                "Name: B                    cost per path: 1.0000, num paths: 2",
                "Name: A                    cost per path: 1.5000, num paths: 2",
                "Name: C                    cost per path: 1.5000, num paths: 2"};
        doAllPathsTests("Graph 1", g1, true, 1, 2.0, expectedWeighted);

        String[][] g2Edges = {
                {"A", "B", "8"},
                {"B", "C", "4"},
                {"A", "C", "3"}};

        Graph g2 = getGraph(g2Edges, false);

        expectedUnweighted = new String[]{
                "Name: A                    cost per path: 1.0000, num paths: 2",
                "Name: B                    cost per path: 1.0000, num paths: 2",
                "Name: C                    cost per path: 1.0000, num paths: 2"};
        doAllPathsTests("Graph 2", g2, false, 1, 1.0, expectedUnweighted);
        expectedWeighted = new String[]{
                "Name: C                    cost per path: 3.5000, num paths: 2",
                "Name: A                    cost per path: 5.0000, num paths: 2",
                "Name: B                    cost per path: 5.5000, num paths: 2"};
        doAllPathsTests("Graph 2", g2, true, 2, 7.0, expectedWeighted);

    }

    // return a Graph based on the given edges
    private static Graph getGraph(String[][] edges, boolean directed) {
        Graph result = new Graph();
        for (String[] edge : edges) {
            result.addEdge(edge[0], edge[1], Double.parseDouble(edge[2]));
            // If edges are for an undirected graph add edge in other direction too.
            if (!directed) {
                result.addEdge(edge[1], edge[0], Double.parseDouble(edge[2]));
            }
        }
        return result;
    }

    // Tests the all paths method. Run each set of tests twice to ensure the Graph
    // is correctly reseting each time
    private static void doAllPathsTests(String graphNumber, Graph g, boolean weighted,
                                        int expectedDiameter, double expectedCostOfLongestShortestPath,
                                        String[] expectedPaths) {

        System.out.println("\nTESTING ALL PATHS INFO ON " + graphNumber + ". ");
        for (int i = 0; i < 2; i++) {
            System.out.println("Test run = " + (i + 1));
            System.out.println("Find all paths weighted = " + weighted);
            g.findAllPaths(weighted);
            int actualDiameter = g.getDiameter();
            double actualCostOfLongestShortesPath = g.costOfLongestShortestPath();
            if (actualDiameter == expectedDiameter) {
                System.out.println("Passed diameter test.");
            } else {
                System.out.println("FAILED diameter test. "
                        + "Expected = " + expectedDiameter +
                        " Actual = " + actualDiameter);
            }
            if (actualCostOfLongestShortesPath == expectedCostOfLongestShortestPath) {
                System.out.println("Passed cost of longest shortest path. test.");
            } else {
                System.out.println("FAILED cost of longest shortest path. "
                        + "Expected = " + expectedCostOfLongestShortestPath +
                        " Actual = " + actualCostOfLongestShortesPath);
            }
            testAllPathsInfo(g, expectedPaths);
            System.out.println();
        }

    }

    // Compare results of all paths info on Graph to expected results.
    private static void testAllPathsInfo(Graph g, String[] expectedPaths) {
        int index = 0;

        for (AllPathsInfo api : g.getAllPaths()) {
            if (expectedPaths[index].equals(api.toString())) {
                System.out.println(expectedPaths[index] + " is correct!!");
            } else {
                System.out.println("ERROR IN ALL PATHS INFO: ");
                System.out.println("index: " + index);
                System.out.println("EXPECTED: " + expectedPaths[index]);
                System.out.println("ACTUAL: " + api.toString());
                System.out.println();
            }
            index++;
        }
        System.out.println();
    }
}