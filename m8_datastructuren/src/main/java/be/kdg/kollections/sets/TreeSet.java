package be.kdg.kollections.sets;

import be.kdg.kollections.lists.ArrayList;
import be.kdg.kollections.lists.List;

public class TreeSet<T extends Comparable<T>> implements Set<T> {
    private static class TreeNode<V extends Comparable<V>> {
        private V value;
        private TreeNode<V> left;
        private TreeNode<V> right;

        public TreeNode(V value) {
            this.value = value;
        }
    }

    private TreeNode<T> root;
    private int size = 0;

    @Override
    public void add(T value) {
        if (this.root == null) {
            this.root = new TreeNode<T>(value);
            size++;
        } else {
            add(root, value);
        }
    }

    private void add(TreeNode<T> parent, T value) {
        // Compare the value with the current node's value
        int comparison = value.compareTo(parent.value);

        // If the value is smaller than the current node's value, go to the left subtree
        if (comparison < 0) {
            // If the left child is null, create a new node with the given value
            if (parent.left == null) {
                parent.left = new TreeNode<>(value);
                size++;
            } else {
                // If the left child is not null, recursively call add on the left subtree
                add(parent.left, value);
            }
        } else if (comparison > 0) {
            // If the value is larger than the current node's value, go to the right subtree
            if (parent.right == null) {
                parent.right = new TreeNode<>(value);
                size++;
            } else {
                // If the right child is not null, recursively call add on the right subtree
                add(parent.right, value);
            }
        }
        // If comparison is 0, it means the value is equal to the current node's value (duplicate), so no action is taken.
    }

    @Override
    public List<T> toList() {
        List<T> list = new ArrayList<>();
        addToList(list, root);
        return list;
    }

    //inorder!
    private void addToList(List<T> list, TreeNode<T> node) {
        if (node.left!=null) {
            addToList(list, node.left);
        }
        list.add(node.value);
        if (node.right!=null) {
            addToList(list, node.right);
        }
    }


    @Override
    public boolean remove(T element) {
        if (!contains(root, element)) {
            // Element not found, nothing to remove
            return false;
        }

        // Perform the removal
        TreeNode<T> parentNode = null;
        TreeNode<T> currentNode = root;

        // Search for the node containing the element
        while (currentNode != null) {
            int comparison = element.compareTo(currentNode.value);

            if (comparison == 0) {
                // Element found, proceed with removal
                break;
            } else if (comparison < 0) {
                parentNode = currentNode;
                currentNode = currentNode.left;
            } else {
                parentNode = currentNode;
                currentNode = currentNode.right;
            }
        }

        // Case 1: Node has zero or one child
        if (currentNode.left == null || currentNode.right == null) {
            TreeNode<T> child = (currentNode.left != null) ? currentNode.left : currentNode.right;

            // If the node to remove is the root
            if (parentNode == null) {
                root = child;
            } else if (parentNode.left == currentNode) {
                parentNode.left = child;
            } else {
                parentNode.right = child;
            }
        } else {
            // Case 2: Node has two children
            // Find the in-order successor
            TreeNode<T> successorParent = currentNode;
            TreeNode<T> successor = currentNode.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            // Replace the value of the node with the in-order successor's value
            currentNode.value = successor.value;

            // Recursively remove the in-order successor
            remove(successorParent, successor);
        }
        size--;
        return true;
    }

    // Helper method to remove a node with zero or one child
    private void remove(TreeNode<T> parentNode, TreeNode<T> nodeToRemove) {
        TreeNode<T> child = (nodeToRemove.left != null) ? nodeToRemove.left : nodeToRemove.right;

        if (parentNode.left == nodeToRemove) {
            parentNode.left = child;
        } else {
            parentNode.right = child;
        }
    }

    @Override
    public boolean contains(T element) {
        return contains(root, element);
    }

    private boolean contains(TreeNode<T> node, T element) {
        if (node==null) return false;
        if (node.value.equals(element)) return true;
        return contains(node.left, element)||contains(node.right, element);
    }

    @Override
    public int size() {
        return size;
    }
}
