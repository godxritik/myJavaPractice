package OverloadedLoginSystem;

public class Test {
    public static void main(String[] args) {
        UserLogin user = new UserLogin();
        System.out.println(user.userId);

        String res = user.login(51526735,"ritikg4ur");
        System.out.println(res);

        String res2 = user.login("godxritik", "ritikg4ur");
        System.out.println(res2);

    }
}
