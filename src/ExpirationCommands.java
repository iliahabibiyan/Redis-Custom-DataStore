/**
 * Command handler for managing key expiration settings and checking time-to-live (TTL).
 */

class ExpirationCommands {
    private DataStore dataStore;

    public ExpirationCommands(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public void handleExpire(String key, int seconds) {
        dataStore.setExpire(key, seconds);
    }

    public void handleTtl(String key) {
        long ttl = dataStore.getTTL(key);
        System.out.println(ttl);
    }
}
