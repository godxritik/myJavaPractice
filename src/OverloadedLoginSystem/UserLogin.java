package OverloadedLoginSystem;

public class UserLogin {
     public final long userId= 51526735L;
     public final String userName = "godxritik";
     public final String password = "ritikg4ur";

     public String login(String userName, String password){
         if (this.userName.equals(userName)){
             if (this.password.equals(password)){
                 return "Login Successfully";
             }
             return "incorrect password try again!!";
         }

         return "invalid userName or Password";
     }

    public String login(long userId, String password){
        if (this.userId == userId){
            if (this.password.equals(password)){
                return "Login Successfully";
            }
            return "incorrect password try again!!";
        }

        return "invalid userId or Password";
    }

}
