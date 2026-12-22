
class DatabaseConnection {

    // 1. Create a static variable
    private static DatabaseConnection connection;

    // 2. Make constructor private
    private DatabaseConnection() {
        System.out.println("Object Created");
    }

    // 3. Create a static method
    public static DatabaseConnection getInstance() {

        if (connection == null) {
            connection = new DatabaseConnection();
        }

        return connection;
    }
}
