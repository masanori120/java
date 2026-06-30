package com.example.businessapps;

import java.util.Scanner;
import com.example.service.AccountService;

public class BusinessApplication {
    // 使う頻度が高ければクラスのフィールドでインスタンス化を行う
    // インスタンス化を行うのに時間がかかるものなどはこの手法がいい
    // 今回のケースではログインのほかに登録なども行うためフィールドでのインスタンス化を行う
    AccountService service = new AccountService();

    // メソッド内にインスタンス化を行うとメソッドが呼ばれるたびにインスタンスが作成される
    // メリットはスレッドセーフである点とメモリ効率がいい
    public void form(int select) {
        Scanner scan = new Scanner(System.in);
        System.out.println("IDを入力してください：");
        int id = Integer.parseInt(scan.next());
        System.out.println("パスワードを入力してください：");
        String pass = scan.next();

        if (select == 1) {
            service.logincheck(id, pass);
        } else if (select == 2) {
            service.registerCheck(id, pass);
        }

        scan.close();
    }
}
