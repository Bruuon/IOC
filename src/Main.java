public class Main {
    public static void main(String[] args) throws Exception {
        MyApplicationContext context = new MyApplicationContext(UserDao.class, UserService.class);

        UserService userService = context.getBean(UserService.class);
        userService.createUser("张三");   // 完全没有自己 new 过 UserDao!
    }
}