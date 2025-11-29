// Binary Search Tree implementation
// -------------------------------------------------------------------------
/**
 * Primary BST builder, where BST is made and traversed
 * 
 * @param <E>
 *            Comparable interface
 * 
 * @author groot
 * @version Oct 7, 2025
 */
public class BST<E extends Comparable<E>> {
    private BSTNode<E> root; // Root of the BST

    private static class BSTNode<E> {
        E value;
        BSTNode<E> left;
        BSTNode<E> right;

        BSTNode(E value) {
            this.value = value;
        }


        public void setValue(E value) {
            this.value = value;
        }


        public void setLeft(BSTNode<E> left) {
            this.left = left;
        }


        public void setRight(BSTNode<E> right) {
            this.right = right;
        }

    }

    // ----------------------------------------------------------
    /**
     * sets root of BST as null
     */
    // constructor
    BST() {
        root = null;
    }


    // ----------------------------------------------------------
    /**
     * reinitializes root as null
     */
    // Reinitialize tree
    public void clear() {
        root = null;
    }


    // ----------------------------------------------------------
    /**
     * inserts a value into the tree
     * 
     * @param e
     *            What's being inserted
     */
    // Insert a record into the tree.
    // Records can be anything, but they must be Comparable
    // e: The record to insert.
    public void insert(E e) {
        root = inserthelp(root, e);
    }


    private E findExact(BSTNode<E> rt, E key) {
        if (rt == null)
            return null;

        if (rt.value.compareTo(key) > 0) {
            return findExact(rt.left, key);
        }
        else if (rt.value.compareTo(key) == 0) {
            if (rt.value.equals(key)) {
                return rt.value;
            }
            else {
                return findExact(rt.left, key);
            }
        }
        else
            return findExact(rt.right, key);
    }


    private BSTNode<E> removeExact(BSTNode<E> rt, E e) {
        if (rt == null)
            return null;
        if (rt.value.compareTo(e) > 0) {
            rt.setLeft(removeExact(rt.left, e));
        }
        else if (rt.value.compareTo(e) < 0) {
            rt.setRight(removeExact(rt.right, e));
        }
        else {

            if (rt.value.equals(e)) {
                if (rt.left == null) {
                    return rt.right;
                }
                else if (rt.right == null) {
                    return rt.left;
                }
                else {
                    // TWO children
                    BSTNode<E> temp = getmax(rt.left);
                    rt.setValue(temp.value);
                    rt.setLeft(deletemax(rt.left));
                }
            }
            else {
                // keep finding it
                rt.setLeft(removeExact(rt.left, e));
            }
        }
        return rt;
    }


    // ----------------------------------------------------------
    /**
     * Removes record from the tree
     * 
     * @param key
     *            The key value of record to remove
     * @param exact
     *            the exact node needed to be removed (if two nodes haves the
     *            same name
     * @return Returns the record removed
     */
    public E remove(E key, boolean exact) {
        if (exact) {
            E temp = findExact(root, key); // First find it
            if (temp != null) {
                root = removeExact(root, key); // Now remove it
            }
            return temp;
        }
        E temp = findhelp(root, key); // First find it
        if (temp != null) {
            root = removehelp(root, key); // Now remove it
        }
        return temp;
    }


    // ----------------------------------------------------------
    /**
     * Return the record with key value k, null if none exists
     * 
     * @param key
     *            The kay value ot find
     * @return the record with key value k, null if none exists
     */
    // Return the record with key value k, null if none exists
    // key: The key value to find
    public E find(E key) {
        return findhelp(root, key);
    }


    private E findhelp(BSTNode<E> rt, E key) {
        if (rt == null)
            return null;
        if (rt.value.compareTo(key) > 0) {
            return findhelp(rt.left, key);
        }
        else if (rt.value.compareTo(key) == 0) {
            return rt.value;
        }
        else
            return findhelp(rt.right, key);
    }


    private BSTNode<E> inserthelp(BSTNode<E> rt, E e) {
        if (rt == null)
            return new BSTNode<>(e);
        if (rt.value.compareTo(e) >= 0) {
            rt.setLeft(inserthelp(rt.left, e));
        }
        else {
            rt.setRight(inserthelp(rt.right, e));
        }
        return rt;
    }


    private BSTNode<E> removehelp(BSTNode<E> rt, E e) {
        if (rt == null)
            return null;
        if (rt.value.compareTo(e) > 0) {
            // if the root value is greater than the searched node's value
            // then recursively go to the left until you find the node
            rt.setLeft(removehelp(rt.left, e));
        }
        else if (rt.value.compareTo(e) < 0) {
            // if the root value is lesser than the searched node's value
            // then recursively go to the right until you find the node
            rt.setRight(removehelp(rt.right, e));
        }
        else {
            // found it - meaning you are in the node to be deleted/removed
            // now you should update the children of this node to its parent

            // if the node doesn't have any left nodes, it means its the leaf
            // node
            // return the node's right tree

            if (rt.left == null) {
                return rt.right;
            }
            else if (rt.right == null) {
                return rt.left;
            }
            else {
                // TWO children
                BSTNode<E> temp = getmax(rt.left);
                rt.setValue(temp.value);
                rt.setLeft(deletemax(rt.left));
            }
        }
        return rt;
    }


    // ----------------------------------------------------------
    /**
     * prints the depth of BST
     * 
     * @return depth of BST
     */
    public String printWithDepth() {
        StringBuilder sb = new StringBuilder();
        printhelp(root, 0, sb);
        return sb.toString();
    }


    private void printhelp(BSTNode<E> rt, int depth, StringBuilder sb) {
        if (rt == null) {
            return;
        }
        printhelp(rt.left, depth + 1, sb);
        printVisit(rt.value, depth, sb);
        printhelp(rt.right, depth + 1, sb);
    }


    private void printVisit(E value, int depth, StringBuilder sb) {
        sb.append(depth).append(depth == 0 ? "" : " ").append(value.toString())
            .append("\n");

    }


    // Get the maximum valued element in a subtree
    private BSTNode<E> getmax(BSTNode<E> rt) {
        if (rt.right == null)
            return rt;
        return getmax(rt.right);
    }


    // Delete the maximum valued element in a subtree
    private BSTNode<E> deletemax(BSTNode<E> rt) {
        if (rt.right == null)
            return rt.left;
        rt.setRight(deletemax(rt.right));
        return rt;
    }


    // ----------------------------------------------------------
    /**
     * find all matches of same value
     * 
     * @param e
     *            value being looked for
     * @return number of matches
     */
    // find all matches of same value
    public String findAllMatches(E e) {

        StringBuilder sb = new StringBuilder();
        if (root != null) {
            findDuplicates(root, e, sb);
        }
        return sb.toString().trim();

    }


    private void findDuplicates(BSTNode<E> rt, E key, StringBuilder sb) {
        if (rt == null) {
            return;
        }
        if (rt.value.compareTo(key) <= 0) {
            findDuplicates(rt.right, key, sb);
        }

        if (rt.value.compareTo(key) == 0) {
            sb.append(rt.value.toString()).append("\n");
        }

        if (rt.value.compareTo(key) >= 0) {
            findDuplicates(rt.left, key, sb);
        }

    }

}
