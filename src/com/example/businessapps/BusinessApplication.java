package com.example.businessapps;

import java.util.Scanner;
import com.example.service.LoginService;

public class BusinessApplication {

    public void form(int inputid) {
        Scanner scan = new Scanner(System.in);
        System.out.println("IDを入力してください：");
        int id = Integer.parseInt(scan.next());
        System.out.println("パスワードを入力してください：");
        String pass = scan.next();

        LoginService service = new LoginService();
        service.logincheck(id, pass);

        scan.close();
    }
}
