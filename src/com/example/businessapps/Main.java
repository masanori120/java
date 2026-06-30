//初回パッケージ宣言をしていなかったためエラーが起きた
package com.example.businessapps;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BusinessApplication businessapp = new BusinessApplication();

        // 数字以外が入ってきたときの処理をしないといけない
        Scanner sc = new Scanner(System.in);
        System.out.println("初めまして。行いたい操作を選択してください。");
        System.out.println("1. ログイン");
        System.out.println("2. 新規登録");
        System.out.println("3. 終了");
        int select = sc.nextInt();
        if (select == 1 || select == 2) {
            businessapp.form(select);
        } else if (select == 3) {
            System.out.println("終了します。");
        } else {
            System.out.println("無効な選択です。1から3の数字を入力してください。");
        }
        sc.close();
    }
}
