/**
 * Represents a node within the CustomAVLTree holding score, member data, and subtree metadata.
 */
public class SortedSetNode {
    int score;
    String member;
    int height;
    int size;
    SortedSetNode left;
    SortedSetNode right;

    public SortedSetNode(int score, String member) {
        this.score = score;
        this.member = member;
        this.height = 1;
        this.size = 1;
    }
}
