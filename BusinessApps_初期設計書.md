# BusinessApps 初期設計書

## プロジェクト構成

``` text
BusinessApps
├── src
│   └── com
│       └── example
│           └── businessapps
│               ├── Main.java
│               ├── Application.java
│               ├── login
│               │   ├── User.java
│               │   └── LoginService.java
│               └── menu
│                   └── MenuService.java
├── out
├── .gitignore
└── README.md
```

## クラスの役割

### Main.java

-   エントリーポイント
-   Application を起動する

### Application.java

-   アプリ全体の流れを管理
-   起動 → ログイン → メニュー → 終了
-   Business Apps 起動
      ↓
ログイン画面表示
      ↓
ログイン認証
      ↓
成功？
 ├──No→もう一度入力
 └──Yes
      ↓
メニュー表示
      ↓
1. 勤怠
2. 顧客
3. 在庫
0. 終了
      ↓
選択されたアプリを起動
### User.java

-   ユーザー情報を保持
-   id
-   password
-   name

### LoginService.java

-   ログイン認証を担当

### MenuService.java

-   メニュー表示
-   各アプリへ遷移

## 処理フロー

``` text
Main.main()
    ↓
Application.start()
    ↓
LoginService.login()
    ↓
MenuService.showMenu()
    ↓
各アプリ
```

## 実装順

1.  Main.java
2.  Application.java
3.  User.java
4.  LoginService.java
5.  MenuService.java

## メモ

-   src : Javaソースコード
-   out : コンパイル後の .class
-   .gitignore : Gitで管理しないファイルを指定
-   README.md : 学習内容やコマンドを記録
