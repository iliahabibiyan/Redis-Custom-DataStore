import java.util.Scanner;

/**
 * Entry point for the custom Key Value DataStore Command Line Interface application.
 * Parses user input commands and routes them to appropriate command handlers.
 */

public class Main {
    public static void main(String[] args) {
        DataStore dataStore = new DataStore();
        BasicCommands basicCommands = new BasicCommands(dataStore);
        ExpirationCommands expirationCommands = new ExpirationCommands(dataStore);
        ListCommands listCommands = new ListCommands(dataStore);
        SortedSetCommands sortedSetCommands = new SortedSetCommands(dataStore);
        GraphCommands graphCommands = new GraphCommands(dataStore);

        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            switch (command) {
                case "SET":
                    if (parts.length >= 3) basicCommands.handleSet(parts[1], parts[2]);
                    break;
                case "GET":
                    if (parts.length >= 2) basicCommands.handleGet(parts[1]);
                    break;
                case "DEL":
                    if (parts.length >= 2) basicCommands.handleDel(parts[1]);
                    break;
                case "EXISTS":
                    if (parts.length >= 2) basicCommands.handleExists(parts[1]);
                    break;
                case "EXPIRE":
                    if (parts.length >= 3) {
                        try {
                            expirationCommands.handleExpire(parts[1], Integer.parseInt(parts[2]));
                        } catch (NumberFormatException ignored) {}
                    }
                    break;
                case "TTL":
                    if (parts.length >= 2) expirationCommands.handleTtl(parts[1]);
                    break;

                case "LPUSH":
                    if (parts.length == 3) {
                        listCommands.lpush(parts[1], parts[2]);
                    }
                    break;
                case "RPUSH":
                    if (parts.length == 3) {
                        listCommands.rpush(parts[1], parts[2]);
                    }
                    break;

                case "LPOP":
                    if (parts.length == 2) {
                        System.out.println(listCommands.lpop(parts[1]));
                    }
                    break;
                case "RPOP":
                    if (parts.length == 2) {
                        System.out.println(listCommands.rpop(parts[1]));
                    }
                    break;

                case "LRANGE":
                    if (parts.length == 4) {
                        try {
                            int start = Integer.parseInt(parts[2]);
                            int end = Integer.parseInt(parts[3]);
                            System.out.println(listCommands.lrange(parts[1], start, end));
                        } catch (NumberFormatException ignored) {}
                    }
                    break;

                case "ZADD":
                    if (parts.length == 4) {
                        try {
                            int score = Integer.parseInt(parts[2]);
                            System.out.println(sortedSetCommands.zadd(parts[1], score, parts[3]));
                        } catch (NumberFormatException ignored) {}
                    }
                    break;
                case "ZREM":
                    if (parts.length == 3) {
                        System.out.println(sortedSetCommands.zrem(parts[1], parts[2]));
                    }
                    break;
                case "ZSCORE":
                    if (parts.length == 3) {
                        System.out.println(sortedSetCommands.zscore(parts[1], parts[2]));
                    }
                    break;
                case "ZRANK":
                    if (parts.length == 3) {
                        System.out.println(sortedSetCommands.zrank(parts[1], parts[2]));
                    }
                    break;
                case "GCREATE":
                    if (parts.length == 2) {
                        graphCommands.gcreate(parts[1]);
                    }
                    break;
                case "GADDNODE":
                    if (parts.length == 3) {
                        graphCommands.gaddnode(parts[1], parts[2]);
                    }
                    break;
                case "GADDEDGE":
                    if (parts.length == 5) {
                        graphCommands.gaddedge(parts[1], parts[2], parts[3], parts[4]);
                    }
                    break;

                case "GCONNECTED":
                    if (parts.length == 4) {
                        graphCommands.gconnected(parts[1], parts[2], parts[3]);
                    }
                    break;




                case "EXIT":
                    scanner.close();
                    return;
            }
        }
    }
}
