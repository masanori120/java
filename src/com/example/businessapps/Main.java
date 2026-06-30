//初回パッケージ宣言をしていなかったためエラーが起きた
package com.example.businessapps;

import java.util.Scanner;
import com.example.businessapps.login.User;

public class Main {
    public static void main(String[] args) {
        BusinessApplication businessapp = new BusinessApplication();

        Scanner sc = new Scanner(System.in);
        System.out.println("初めまして。行いたい操作を選択してください。");
        System.out.println("1. ログイン");
        System.out.println("2. 新規登録");
        System.out.println("3. 終了");
        int select = sc.nextInt();

        switch (select) {
            case 1:
                businessapp.login();
                break;
            case 2:
                // 新規登録処理を呼び出す
                businessapp.registerCheck();
                break;
            case 3:
                System.out.println("終了します。");
                break;
            default:
                System.out.println("無効な選択です。1から3の数字を入力してください。");
                break;
        }
        sc.close();
    }
}
