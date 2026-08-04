/**
 * Self-balancing AVL Tree implementation optimized for ordered operations and rank lookups.
 */
public class CustomAVLTree {
    private SortedSetNode root;

    private int height(SortedSetNode n) {
        return n == null ? 0 : n.height;
    }

    private int size(SortedSetNode n) {
        return n == null ? 0 : n.size;
    }

    private void updateSizeAndHeight(SortedSetNode n) {
        if (n != null) {
            n.height = Math.max(height(n.left), height(n.right)) + 1;
            n.size = size(n.left) + size(n.right) + 1;
        }
    }

    private int getBalance(SortedSetNode n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private SortedSetNode rightRotate(SortedSetNode y) {
        SortedSetNode x = y.left;
        SortedSetNode T2 = x.right;
        x.right = y;
        y.left = T2;
        updateSizeAndHeight(y);
        updateSizeAndHeight(x);
        return x;
    }

    private SortedSetNode leftRotate(SortedSetNode x) {
        SortedSetNode y = x.right;
        SortedSetNode T2 = y.left;
        y.left = x;
        x.right = T2;
        updateSizeAndHeight(x);
        updateSizeAndHeight(y);
        return y;
    }

    private int compare(int score1, String m1, int score2, String m2) {
        if (score1 != score2) {
            return Integer.compare(score1, score2);
        }
        return m1.compareTo(m2);
    }

    public void insert(int score, String member) {
        root = insert(root, score, member);
    }

    private SortedSetNode insert(SortedSetNode node, int score, String member) {
        if (node == null) {
            return new SortedSetNode(score, member);
        }
        int cmp = compare(score, member, node.score, node.member);
        if (cmp < 0) {
            node.left = insert(node.left, score, member);
        } else if (cmp > 0) {
            node.right = insert(node.right, score, member);
        } else {
            return node;
        }

        updateSizeAndHeight(node);
        int balance = getBalance(node);

        if (balance > 1 && compare(score, member, node.left.score, node.left.member) < 0) {
            return rightRotate(node);
        }
        if (balance < -1 && compare(score, member, node.right.score, node.right.member) > 0) {
            return leftRotate(node);
        }
        if (balance > 1 && compare(score, member, node.left.score, node.left.member) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && compare(score, member, node.right.score, node.right.member) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public void delete(int score, String member) {
        root = delete(root, score, member);
    }

    private SortedSetNode delete(SortedSetNode root, int score, String member) {
        if (root == null) {
            return root;
        }
        int cmp = compare(score, member, root.score, root.member);
        if (cmp < 0) {
            root.left = delete(root.left, score, member);
        } else if (cmp > 0) {
            root.right = delete(root.right, score, member);
        } else {
            if ((root.left == null) || (root.right == null)) {
                SortedSetNode temp = null;
                if (temp == root.left) {
                    temp = root.right;
                } else {
                    temp = root.left;
                }
                if (temp == null) {
                    temp = root;
                    root = null;
                } else {
                    root = temp;
                }
            } else {
                SortedSetNode temp = minValueNode(root.right);
                root.score = temp.score;
                root.member = temp.member;
                root.right = delete(root.right, temp.score, temp.member);
            }
        }
        if (root == null) {
            return root;
        }

        updateSizeAndHeight(root);
        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }
        return root;
    }

    private SortedSetNode minValueNode(SortedSetNode node) {
        SortedSetNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public int findRank(int score, String member) {
        return findRank(root, score, member);
    }

    private int findRank(SortedSetNode node, int score, String member) {
        if (node == null) {
            return -1;
        }
        int cmp = compare(score, member, node.score, node.member);
        if (cmp == 0) {
            return size(node.left);
        } else if (cmp < 0) {
            return findRank(node.left, score, member);
        } else {
            int rightRank = findRank(node.right, score, member);
            if (rightRank == -1) {
                return -1;
            }
            return size(node.left) + 1 + rightRank;
        }
    }
}
