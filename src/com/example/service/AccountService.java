package com.example.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.example.util.DatabaseUtil;

//serviceクラス：ビジネスロジックを記述するクラス
//stateless(状態を持たない)設計が基本
public class AccountService {

    public boolean logincheck(int id, String pass) {
        // DBから情報を取得したい
        String sql = "SELECT * FROM usermaster WHERE \"userId\" = ? AND password = ?";

        // preparedstatementはあらかじめSQLの形を準備しておき、パラメータ部分だけを後から安全に流し込んで実行するためのクラス
        // これによりSQLインジェクションというセキュリティリスクを回避することができる
        // データベース側で「このSQLの構造はこういうものだ」と事前に解析（コンパイル）してキャッシュするため、
        // 同じSQLでパラメータの値だけを変えて何度も実行する際、処理が非常に高速になる。

        // try-with-resources文は、tryブロックを抜けるときに自動的にリソースを閉じてくれる仕組み。
        // これにより、リソースの解放忘れを防ぐことができる。
        // 解放しないとコネクションが埋まりログインできなくなる
        // ファイルを開くときに閉じ忘れると別ファイルが開けなくなる可能性がある
        // データベース接続

        try (Connection conn = DatabaseUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, pass);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("成功");
                    return true;
                } else {
                    System.out.println("失敗");
                    return false;
                }
            }
        } catch (SQLException e) {
            System.err.println("SQLエラー:" + e.getMessage());
            return false;
        }

    }

    public boolean registerCheck(int id, String pass) {
        // dbでエラーが発生した
        // 原因はpsqlのほうで大文字を小文字で解釈したため
        String sql = "INSERT INTO usermaster (\"userId\", password) VALUES(?,?)";

        try (Connection conn = DatabaseUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, pass);
            if (id > 0 && pass.length() > 0) {
                int result = pstmt.executeUpdate();
                if (result == 1) {
                    System.out.println("成功");
                    return true;
                } else {
                    System.out.println("失敗");
                    return false;
                }
            } else {
                System.out.println("IDまたはパスワードが正しくありません。");
                return false;
            }

        } catch (SQLException e) {
            System.err.println("SQLエラー:" + e.getMessage());
            return false;
        }

    }

}
