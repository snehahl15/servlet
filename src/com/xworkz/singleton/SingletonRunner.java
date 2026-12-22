
public class SingletonRunner {

    public static void main(String[] args) {

        DatabaseConnection obj1 =
                DatabaseConnection.getInstance();

        DatabaseConnection obj2 =
                DatabaseConnection.getInstance();

        DatabaseConnection obj3 =
                DatabaseConnection.getInstance();

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);

        System.out.println(obj1 == obj2);
        System.out.println(obj2 == obj3);
    }
}
