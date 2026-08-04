/**
 * Command handler for basic Key-Value operations (SET, GET, DEL, EXISTS).
 */

class BasicCommands {
    private DataStore dataStore;

    public BasicCommands(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public void handleSet(String key, String value) {
        dataStore.set(key, value);
    }

    public void handleGet(String key) {
        String value = dataStore.get(key);
        if (value == null) {
            System.out.println("Null");
        } else {
            System.out.println(value);
        }
    }

    public void handleDel(String key) {
        dataStore.delete(key);
    }

    public void handleExists(String key) {
        boolean exists = dataStore.exists(key);
        System.out.println(exists ? "1" : "0");
    }
}
