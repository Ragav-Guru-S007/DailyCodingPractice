import java.util.*;

public class Validpassword {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        int len = password.length();

        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special = false;

        for(int i=0 ; i<len;i++){
            char ch = password.charAt(i);

            if(ch >= 'A' && ch <= 'Z'){
                upper = true;
            }
            else if(ch >= 'a' && ch <= 'z'){
                lower = true;
            }
            else if(ch >= '0' && ch <= '9'){
                digit = true;
            }
            else if(ch != ' '){
                special = true;
            }

        }
        if(len >= 8 && len <= 15 && upper && lower && digit && special){
            System.out.println(password + " is a valid password");
        } 
        else{
            System.out.println(password + " not a valid password");
        }

        sc.close();
    }
    
}
