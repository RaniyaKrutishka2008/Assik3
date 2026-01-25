import controllers.UserController;
import data.PostgreeDB;
import data.interfaces.IDB;
import repositories.UserRepository;
import repositories.interfaces.IURepository;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432";
        String user = "postgres";
        String password = "123456789";
        String dbName = "OOP_Assik3";

        IDB db = new PostgreeDB(url, user, password, dbName);
        IURepository repo = new UserRepository(db);
        UserController controller = new UserController(repo);

        MyApplication app = new MyApplication(controller);
        app.start();
    }
}
