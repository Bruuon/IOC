@MyComponent
public class UserService {
    @MyAutowired
    private UserDao userDao;

    public void createUser(String name) {
        userDao.save(name);
    }
}
