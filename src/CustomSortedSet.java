/**
 * Custom SortedSet implementation backed by a Hash Map (O(1) lookups)
 * and an AVL Tree (O(log N) ordered traversal and ranking).
 */
public class CustomSortedSet {
    private CustomHashMap memberToScoreMap;
    private CustomAVLTree avlTree;

    public CustomSortedSet() {
        this.memberToScoreMap = new CustomHashMap();
        this.avlTree = new CustomAVLTree();
    }

    public int add(int score, String member) {
        String existingScoreStr = (String) memberToScoreMap.get(member);
        if (existingScoreStr != null) {
            int oldScore = Integer.parseInt(existingScoreStr);
            if (oldScore == score) {
                return 0;
            }
            avlTree.delete(oldScore, member);
            avlTree.insert(score, member);
            memberToScoreMap.put(member, String.valueOf(score));
            return 0;
        } else {
            avlTree.insert(score, member);
            memberToScoreMap.put(member, String.valueOf(score));
            return 1;
        }
    }

    public int remove(String member) {
        String existingScoreStr = (String) memberToScoreMap.get(member);
        if (existingScoreStr == null) {
            return 0;
        }
        int score = Integer.parseInt(existingScoreStr);
        avlTree.delete(score, member);
        memberToScoreMap.remove(member);
        return 1;
    }

    public String getScore(String member) {
        String scoreStr = (String) memberToScoreMap.get(member);
        if (scoreStr == null) {
            return "NULL";
        }
        return scoreStr;
    }
    public String getRank(String member) {
        String scoreStr = (String) memberToScoreMap.get(member);
        if (scoreStr == null) {
            return "NULL";
        }
        int score = Integer.parseInt(scoreStr);
        int rank = avlTree.findRank(score, member);
        return String.valueOf(rank);
    }

}
