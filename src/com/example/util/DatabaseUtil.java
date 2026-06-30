package com.example.util;

import java.io.IOException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    private static final Properties properties = new Properties();

    // クラスの初期化時にプロパティファイルを一度だけ読み込む
    // static {}はクラスがロードされるときに一度だけ実行される
    // ドライブ上のpropertiesファイルを読み込むパイプ

    // propertiesはjava.util.Propertiesクラス。プロパティファイルを読み込む

    static {
        // FileInputStreamはファイル入力ストリーム。ファイルの読み込みを行う
        // InputStreamは抽象クラス。ファイルの読み込みを行う
        try (InputStream input = new FileInputStream("db.properties")) {
            properties.load(input);
        } catch (IOException e) {
            System.err.print("db.propertiesの読み込みに失敗しました。:" + e.getMessage());
        }
    }

    // DB接続を取得するメソッド
    // DriverManager は、Java標準のデータベース接続機能（JDBC）において、
    // 「各種データベース用のドライバー（接続仲介ソフト）を管理し、
    // 適切な接続窓口（Connection）を返すための管理クラス」です。
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.user"),
                properties.getProperty("db.pass"));
    }

}
