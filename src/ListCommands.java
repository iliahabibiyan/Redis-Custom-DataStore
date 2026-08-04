/**
 * Command handler for managing List structures (LPUSH, RPUSH, LPOP, RPOP, LRANGE).
 */
public class ListCommands {
    private DataStore dataStore;

    public ListCommands(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public String lpush(String key, String value) {
        Object obj = dataStore.getRaw(key);
        CustomList list;
        if (obj == null) {
            list = new CustomList();
            dataStore.set(key, list);
        } else if (obj instanceof CustomList) {
            list = (CustomList) obj;
        } else {
            return "ERR wrong type of value for key";
        }
        int size = list.addFirst(value);
        return String.valueOf(size);
    }

    public String rpush(String key, String value) {
        Object obj = dataStore.getRaw(key);
        CustomList list;
        if (obj == null) {
            list = new CustomList();
            dataStore.set(key, list);
        } else if (obj instanceof CustomList) {
            list = (CustomList) obj;
        } else {
            return "ERR wrong type of value for key";
        }
        int size = list.addLast(value);
        return String.valueOf(size);
    }

    public String lpop(String key) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "NULL";
        }
        if (!(obj instanceof CustomList)) {
            return "ERR wrong type of value for key";
        }
        CustomList list = (CustomList) obj;
        String val = list.removeFirst();
        if (val == null) {
            return "NULL";
        }
        if (list.size == 0) {
            dataStore.delete(key);
        }
        return val;
    }

    public String rpop(String key) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "NULL";
        }
        if (!(obj instanceof CustomList)) {
            return "ERR wrong type of value for key";
        }
        CustomList list = (CustomList) obj;
        String val = list.removeLast();
        if (val == null) {
            return "NULL";
        }
        if (list.size == 0) {
            dataStore.delete(key);
        }
        return val;
    }
    public String lrange(String key, int start, int end) {
        Object obj = dataStore.getRaw(key);
        if (obj == null) {
            return "empty list or set";
        }
        if (!(obj instanceof CustomList)) {
            return "ERR wrong type of value for key";
        }
        CustomList list = (CustomList) obj;
        String result = list.getRange(start, end);
        if (result.isEmpty()) {
            return "empty list or set";
        }
        return result;
    }

}
