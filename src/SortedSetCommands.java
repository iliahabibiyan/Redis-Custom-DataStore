/**
 * Command handler for Sorted Set operations (ZADD, ZREM, ZSCORE, ZRANK).
 */
public class SortedSetCommands {
    private DataStore dataStore;

    public SortedSetCommands(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public String zadd(String key, int score, String member) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            CustomSortedSet sortedSet = new CustomSortedSet();
            int res = sortedSet.add(score, member);
            dataStore.set(key, sortedSet);
            return String.valueOf(res);
        }
        if (!(obj instanceof CustomSortedSet)) {
            return "ERR wrong type of value for key";
        }
        CustomSortedSet sortedSet = (CustomSortedSet) obj;
        int res = sortedSet.add(score, member);
        return String.valueOf(res);
    }

    public String zrem(String key, String member) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "0";
        }
        if (!(obj instanceof CustomSortedSet)) {
            return "ERR wrong type of value for key";
        }
        CustomSortedSet sortedSet = (CustomSortedSet) obj;
        int res = sortedSet.remove(member);
        return String.valueOf(res);
    }

    public String zscore(String key, String member) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "NULL";
        }
        if (!(obj instanceof CustomSortedSet)) {
            return "ERR wrong type of value for key";
        }
        CustomSortedSet sortedSet = (CustomSortedSet) obj;
        return sortedSet.getScore(member);
    }
    public String zrank(String key, String member) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "NULL";
        }
        if (!(obj instanceof CustomSortedSet)) {
            return "ERR wrong type of value for key";
        }
        CustomSortedSet sortedSet = (CustomSortedSet) obj;
        return sortedSet.getRank(member);
    }

}
