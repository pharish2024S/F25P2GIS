// -------------------------------------------------------------------------
/**
 * Node infor class for BST
 * 
 * @author Pranav Harish
 * @version Oct 7, 2025
 */
public class NodeInfo {
    private String name;
    private int nodesVisited;

    // ----------------------------------------------------------
    /**
     * returns name of node
     * 
     * @return name
     */
    public String getName() {
        return name;
    }


    // ----------------------------------------------------------
    /**
     * keeps trakc of nodes visited and return it
     * 
     * @return node visited
     */
    public int getNodesVisited() {
        return nodesVisited;
    }


    // ----------------------------------------------------------
    /**
     * sets node name
     * 
     * @param name
     *            name of node
     */
    public void setName(String name) {
        this.name = name;
    }


    // ----------------------------------------------------------
    /**
     * sets nodeVisited variable to param given
     * 
     * @param nodesVisited
     *            sets nodes visited
     */
    public void setNodesVisited(int nodesVisited) {
        this.nodesVisited = nodesVisited;
    }

}
