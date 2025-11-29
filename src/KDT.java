// -------------------------------------------------------------------------
/**
 * KD Tree class
 * where kd tree is made and traversed
 * 
 * @author groot
 * @version Oct 13, 2025
 */
public class KDT {
    private KDNode root;
    /**
     * number of visited nodes (counter)
     */
    int nodesVisited; // Counter for visited nodes

    private static class KDNode {
        City city;
        KDNode left;
        KDNode right;

        KDNode(City city) {
            this.city = city;
        }
    }

    // ----------------------------------------------------------
    /**
     * Create a new KDT object.
     */
    public KDT() {
        this.root = null;
        this.nodesVisited = 0;
    }


    // Public method to insert a new city
    // ----------------------------------------------------------
    /**
     * Inserts a city object into the kd tree
     * 
     * @param city
     *            city object being inserted
     * @return true if inserted properly, false otherwise
     */
    public boolean insert(City city) {
        // Check for duplicates before insertion
        if (contains(city)) {
            return false; // City already exists, do not insert
        }
        root = insert(root, city, 0);
        return root != null;
    }


    // Recursive helper method for insertion
    private KDNode insert(KDNode node, City city, int depth) {
        if (node == null) {
            return new KDNode(city);
        }
        int axis = depth % 2; // 0 for x-axis, 1 for y-axis
        if (axis == 0) { // Split by x-coordinate
            if (city.getX() < node.city.getX()) {
                node.left = insert(node.left, city, depth + 1);
            }
            else {
                node.right = insert(node.right, city, depth + 1);
            }
        }
        else { // Split by y-coordinate
            if (city.getY() < node.city.getY()) {
                node.left = insert(node.left, city, depth + 1);
            }
            else {
                node.right = insert(node.right, city, depth + 1);
            }
        }
        return node;
    }


    // Add a 'contains' method to check for existence
    private boolean contains(City city) {
        NodeInfo nodeInfo = new NodeInfo();
        return search(root, city, 0, nodeInfo);
    }


    // ----------------------------------------------------------
    /**
     * finds a node in the KDT via x and y coords
     * 
     * @param x
     *            x-coord
     * @param y
     *            y-coord
     * @return name of city if found. empty string other wise
     */
    public String find(int x, int y) {
        NodeInfo nodeInfo = new NodeInfo();
        City city = new City(x, y);
        boolean found = search(root, city, 0, nodeInfo);
        if (found) {
            return nodeInfo.getName();
        }
        return "";
    }


    // ----------------------------------------------------------
    /**
     * traverses tree using in-order traversal
     * 
     * @return sb.toString().trim();
     */
    public String inorderTraversal() {
        StringBuilder sb = new StringBuilder();
        traverseRecursive(root, 0, sb);
        return sb.toString();
    }


    private void traverseRecursive(KDNode node, int depth, StringBuilder sb) {
        if (node == null) {
            return;
        }
        traverseRecursive(node.left, depth + 1, sb);
        sb.append(depth);
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        sb.append(node.city.toString()).append("\n");
        traverseRecursive(node.right, depth + 1, sb);
    }


    private boolean search(
        KDNode node,
        City city,
        int depth,
        NodeInfo nodeInfo) {
        if (node == null) {
            return false;
        }
        if (node.city.getX() == city.getX() && node.city.getY() == city
            .getY()) {
            nodeInfo.setName(node.city.getName());
            return true;
        }
        int axis = depth % 2;
        if (axis == 0) {
            if (city.getX() < node.city.getX()) {
                return search(node.left, city, depth + 1, nodeInfo);
            }
            return search(node.right, city, depth + 1, nodeInfo);
        }
        if (city.getY() < node.city.getY()) {
            return search(node.left, city, depth + 1, nodeInfo);
        }
        return search(node.right, city, depth + 1, nodeInfo);
    }


    // ----------------------------------------------------------
    /**
     * deletes a city from KDT
     * 
     * @param x
     *            x-coord
     * @param y
     *            y-coord
     * @return if city is deleted successfully
     */
    public NodeInfo deleteCity(int x, int y) {
        City city = new City(x, y);
        return delete(city);
    }


    private NodeInfo delete(City cityToDelete) {
        int depth = 0;
        NodeInfo nodeInfo = new NodeInfo();
        boolean found = search(root, cityToDelete, 0, nodeInfo);
        if (found) {
            nodesVisited = 0;
            root = deleteRecursive(root, cityToDelete, depth);
            nodeInfo.setNodesVisited(nodesVisited);
        }
        return nodeInfo;
    }


    private KDNode deleteRecursive(KDNode node, City cityToDelete, int depth) {
        if (node == null) {
            return null;
        }
        int axis = depth % 2;
        nodesVisited++;
        // Check if current node is the one to delete
        if (node.city.compareXY(cityToDelete)) { // equals based on coordinates
            // Case 1: Leaf node
            if (node.left == null && node.right == null) {
                return null;
            }
            // Case 2: Node has a right child
            if (node.right != null) {
                KDNode minNode = findMin(node.right, axis, depth + 1);
                node.city = minNode.city;
                node.right = deleteRecursive(node.right, minNode.city, depth
                    + 1);
            }
            // Case 3: Node has a left child but no right child
            else {
                node.city = findMin(node.left, axis, depth + 1).city;
                node.right = deleteRecursive(node.left, node.city, depth + 1);
                node.left = null; // Clear old left reference
            }
            return node;
        }
        if (axis == 0) { // Split by x-coordinate
            if (cityToDelete.getX() < node.city.getX()) {
                node.left = deleteRecursive(node.left, cityToDelete, depth + 1);
            }
            else {
                node.right = deleteRecursive(node.right, cityToDelete, depth
                    + 1);
            }
        }
        else { // Split by y-coordinate
            if (cityToDelete.getY() < node.city.getY()) {
                node.left = deleteRecursive(node.left, cityToDelete, depth + 1);
            }
            else {
                node.right = deleteRecursive(node.right, cityToDelete, depth
                    + 1);
            }
        }
        return node;
    }


// Helper to find the minimum node in a subtree along a specific dimension
    private KDNode findMin(KDNode node, int targetDim, int currentDim) {
        if (node == null) {
            return null;
        }
        nodesVisited++;
        int axis = currentDim % 2;
        if (axis == targetDim) {
            if (node.left == null) {
                return node;
            }
            return findMin(node.left, targetDim, currentDim + 1);
        }
        // When not on the target dimension, we need to check both subtrees
        KDNode minLeft = findMin(node.left, targetDim, currentDim + 1);
        KDNode minRight = findMin(node.right, targetDim, currentDim + 1);
        KDNode minOverall = node;
        if (minLeft != null && (axis == 0
            ? minLeft.city.getX() < minOverall.city.getX()
            : minLeft.city.getY() < minOverall.city.getY())) {
            minOverall = minLeft;
        }
        if (minRight != null && (axis == 0
            ? minRight.city.getX() < minOverall.city.getX()
            : minRight.city.getY() < minOverall.city.getY())) {
            minOverall = minRight;
        }
        return minOverall;
    }


    // ----------------------------------------------------------
    /**
     * searches a region specified by raidus
     * 
     * @param x
     *            x-coord
     * @param y
     *            y-coord
     * @param radius
     *            radius being searched
     * @return what has been searched and found in the region
     */
    public String regionSearch(int x, int y, int radius) {
        if (root == null) {
            return "0";
        }
        nodesVisited = 0;
        long radiusSquared = (long)radius * radius;
        StringBuilder sb = new StringBuilder();
        regionSearchHelper(root, x, y, radiusSquared, 0, sb);
        sb.append(nodesVisited);
        return sb.toString().trim();
    }


    private void regionSearchHelper(
        KDNode node,
        int x,
        int y,
        long radiusSquared,
        int depth,
        StringBuilder sb) {
        if (node == null) {
            return;
        }
        nodesVisited++;
        long dx = node.city.getX() - x;
        long dy = node.city.getY() - y;
        if ((dx * dx + dy * dy) <= radiusSquared) {
            sb.append(node.city.toString()).append("\n");
        }
        int axis = depth % 2;
        KDNode closerBranch;
        KDNode fartherBranch;
        long distToPlane;
        if (axis == 0) {
            distToPlane = x - node.city.getX();
            if (distToPlane < 0) {
                closerBranch = node.left;
                fartherBranch = node.right;
            }
            else {
                closerBranch = node.right;
                fartherBranch = node.left;
            }
        }
        else {
            distToPlane = y - node.city.getY();
            if (distToPlane < 0) {
                closerBranch = node.left;
                fartherBranch = node.right;
            }
            else {
                closerBranch = node.right;
                fartherBranch = node.left;
            }
        }
        regionSearchHelper(closerBranch, x, y, radiusSquared, depth + 1, sb);
        if (distToPlane * distToPlane <= radiusSquared) {
            regionSearchHelper(fartherBranch, x, y, radiusSquared, depth + 1,
                sb);
        }
    }
}
