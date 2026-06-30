package com.example.service;

public class LoginService {
    public boolean logincheck(int id, String pass) {
        if (id == 1234 && pass.equals("aaa")) {
            System.out.println("成功");
            return true;
        } else {
            System.out.println("失敗");
            return false;
        }

    }

    public class registerService {
        public boolean registerCheck(int id, String pass) {
            if (id > 0 && pass.length() > 5) {
                System.out.println("成功");
                return true;
            } else {
                System.out.println("失敗");
                return false;
            }

        }

    }

}
