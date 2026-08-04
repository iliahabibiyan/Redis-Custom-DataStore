/**
 * Core storage engine providing key-value operations and managing passive key expiration logic.
 */

public class DataStore {
    private CustomHashMap mainMap;
    private CustomHashMap expireMap;

    public DataStore() {
        mainMap = new CustomHashMap();
        expireMap = new CustomHashMap();
    }

    /**
     * Lazy expiration check for a given key.
     * Removes the key if its expiration timestamp has passed.
     */
    public void checkExpiration(String key) {
        if (expireMap.containsKey(key)) {
            long expireTime = (long) expireMap.get(key);
            if (System.currentTimeMillis() >= expireTime) {
                mainMap.remove(key);
                expireMap.remove(key);
            }
        }
    }

    public void set(String key, Object value) {
        mainMap.put(key, value);
        expireMap.remove(key);
    }

    public Object getRaw(String key) {
        checkExpiration(key);
        return mainMap.get(key);
    }

    public String get(String key) {
        checkExpiration(key);
        Object value = mainMap.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof CustomList) {
            return "ERR wrong type of value for key";
        }
        return (String) value;
    }

    public void delete(String key) {
        checkExpiration(key);
        if (mainMap.containsKey(key)) {
            mainMap.remove(key);
            expireMap.remove(key);
        }
    }

    public boolean exists(String key) {
        checkExpiration(key);
        return mainMap.containsKey(key);
    }

    public void setExpire(String key, int seconds) {
        checkExpiration(key);
        if (mainMap.containsKey(key)) {
            long expireAt = System.currentTimeMillis() + (seconds * 1000L);
            expireMap.put(key, expireAt);
        }
    }

    public long getTTL(String key) {
        checkExpiration(key);
        if (!mainMap.containsKey(key)) {
            return -2;
        }
        if (!expireMap.containsKey(key)) {
            return -1;
        }
        long expireTime = (long) expireMap.get(key);
        long remaining = expireTime - System.currentTimeMillis();
        if (remaining <= 0) {
            mainMap.remove(key);
            expireMap.remove(key);
            return -2;
        }
        return (remaining + 999) / 1000;
    }
}
