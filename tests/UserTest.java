import DeckBuilder.Helpers.UserSystemHelper;
import DeckBuilder.Singletons.SessionManager;

public class UserTest {

    public UserTest()
    {

    }

    public void doAllTests()
    {
        testUserCreation();
        testUserLogin();
        deleteTestUserStore();
    }

    public void testUserCreation()
    {
        SessionManager.singleton.registerUser("Anders","AndersPassword");
    }
    public void testUserLogin()
    {
        SessionManager.singleton.logIn("Anders","AndersPassword");
        assert SessionManager.singleton.getUser() != null;
        assert SessionManager.singleton.getUser().getUsername().equals("Anders");
    }
    public void deleteTestUserStore()
    {
        UserSystemHelper.createBackupAndRecreateStore("test");
    }
}
